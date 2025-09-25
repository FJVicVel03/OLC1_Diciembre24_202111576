package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.LinkedList;

public class Remove extends Instruccion {
    private String idLista;
    private Instruccion indice;

    public Remove(String idLista, Instruccion indice, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.idLista = idLista;
        this.indice = indice;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        Simbolo lista = tabla.get(idLista);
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
        Object valorRemovido = valores.remove(idx);
        lista.setValor(valores);
        tabla.setVariable(lista);
        return valorRemovido;
    }

    @Override
    public String generarAST(Arbol arbol, String str) {
        // NATIVAS ::= ID:a PUNTO REMOVE PAR1 EXPRESION:b PAR2 FINCADENA
        String nodoRemove = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoPunto = "n" + arbol.getContador();
        String nodoRemoveLabel = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoRemove + "[label=\"REMOVE\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idLista + "\"];\n";
        resultado += nodoPunto + "[label=\".\"];\n";
        resultado += nodoRemoveLabel + "[label=\"remove\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoRemove + ";\n";
        resultado += nodoRemove + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoRemove + "->" + nodoPunto + ";\n";
        resultado += nodoRemove + "->" + nodoRemoveLabel + ";\n";
        resultado += nodoRemove + "->" + nodoPar1 + ";\n";
        resultado += nodoRemove + "->" + nodoExpresion + ";\n";
        resultado += nodoRemove + "->" + nodoPar2 + ";\n";
        resultado += nodoRemove + "->" + nodoPuntoComa + ";\n";

        resultado += this.indice.generarAST(arbol, nodoExpresion);

        return resultado;
    }
}