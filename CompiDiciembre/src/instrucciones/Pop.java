package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.LinkedList;

public class Pop extends Instruccion {
    private String idLista;

    public Pop(String idLista, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.idLista = idLista;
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
        LinkedList<Object> valores = (LinkedList<Object>) lista.getValor();
        if (valores.isEmpty()) {
            return new Errores("SEMANTICO", "La lista está vacía", linea, col);
        }
        Object valorRemovido = valores.removeLast();
        lista.setValor(valores);
        tabla.setVariable(lista);
        return valorRemovido;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // NATIVAS ::= ID:a PUNTO POP PAR1 PAR2 FINCADENA
        String nodoPop = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoPunto = "n" + arbol.getContador();
        String nodoPopLabel = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoPop + "[label=\"POP\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idLista + "\"];\n";
        resultado += nodoPunto + "[label=\".\"];\n";
        resultado += nodoPopLabel + "[label=\"pop\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoPop + ";\n";
        resultado += nodoPop + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoPop + "->" + nodoPunto + ";\n";
        resultado += nodoPop + "->" + nodoPopLabel + ";\n";
        resultado += nodoPop + "->" + nodoPar1 + ";\n";
        resultado += nodoPop + "->" + nodoPar2 + ";\n";
        resultado += nodoPop + "->" + nodoPuntoComa + ";\n";

        return resultado;
    }
}