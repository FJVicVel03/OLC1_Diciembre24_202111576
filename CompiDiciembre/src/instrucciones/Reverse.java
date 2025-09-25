package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.Collections;
import java.util.LinkedList;

public class Reverse extends Instruccion {
    private String idLista;

    public Reverse(String idLista, int linea, int columna) {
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
        Collections.reverse(valores);
        lista.setValor(valores);
        tabla.setVariable(lista);
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // NATIVAS ::= ID:a PUNTO REVERSE PAR1 PAR2 FINCADENA
        String nodoReverse = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoPunto = "n" + arbol.getContador();
        String nodoReverseLabel = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoReverse + "[label=\"REVERSE\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idLista + "\"];\n";
        resultado += nodoPunto + "[label=\".\"];\n";
        resultado += nodoReverseLabel + "[label=\"reverse\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoReverse + ";\n";
        resultado += nodoReverse + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoReverse + "->" + nodoPunto + ";\n";
        resultado += nodoReverse + "->" + nodoReverseLabel + ";\n";
        resultado += nodoReverse + "->" + nodoPar1 + ";\n";
        resultado += nodoReverse + "->" + nodoPar2 + ";\n";
        resultado += nodoReverse + "->" + nodoPuntoComa + ";\n";

        return resultado;
    }
}