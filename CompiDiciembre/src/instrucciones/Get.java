package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.LinkedList;

public class Get extends Instruccion {
    private String idLista;
    private Instruccion indice;

    public Get(String idLista, Instruccion indice, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.idLista = idLista;
        this.indice = indice;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        Simbolo lista = tabla.get(idLista);
        System.out.println("Lista: " + lista.getValor());
        if (lista == null) {
            return new Errores("SEMANTICO", "Lista no existente: " + idLista, linea, col);
        }
        if (!(lista.getValor() instanceof LinkedList)) {
            return new Errores("SEMANTICO", "El símbolo no es una lista: " + idLista, linea, col);
        }
        Object valorIndice = indice.interpretar(arbol, tabla);
        if (valorIndice instanceof Errores) {
            return valorIndice;
        }
        if (!(valorIndice instanceof Integer)) {
            return new Errores("SEMANTICO", "El índice debe ser un entero", linea, col);
        }
        int idx = (Integer) valorIndice;
        LinkedList<Object> valores = (LinkedList<Object>) lista.getValor();
        if (idx < 0 || idx >= valores.size()) {
            return new Errores("SEMANTICO", "Índice fuera de rango", linea, col);
        }
        System.out.println("Valor: " + valores.get(idx));
        return valores.get(idx);
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // EXPRESION ::= ID:a PUNTO GET PAR1 EXPRESION:b PAR2 {: RESULT = new Get(a, b, aleft, aright); :}
        String nodoGet = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoPunto = "n" + arbol.getContador();
        String nodoGetLabel = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoGet + "[label=\"GET\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idLista + "\"];\n";
        resultado += nodoPunto + "[label=\".\"];\n";
        resultado += nodoGetLabel + "[label=\"get\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";

        resultado += str + "->" + nodoGet + ";\n";
        resultado += nodoGet + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoGet + "->" + nodoPunto + ";\n";
        resultado += nodoGet + "->" + nodoGetLabel + ";\n";
        resultado += nodoGet + "->" + nodoPar1 + ";\n";
        resultado += nodoGet + "->" + nodoExpresion + ";\n";
        resultado += nodoGet + "->" + nodoPar2 + ";\n";

        resultado += this.indice.generarAST(arbol, nodoExpresion);

        return resultado;
    }
}