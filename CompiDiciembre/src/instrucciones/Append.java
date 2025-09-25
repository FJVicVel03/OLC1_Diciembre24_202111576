package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.LinkedList;

public class Append extends Instruccion {
    private String idLista;
    private Instruccion valor;

    public Append(String idLista, Instruccion valor, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.idLista = idLista;
        this.valor = valor;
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
        Object valorNuevo = valor.interpretar(arbol, tabla);
        if (valorNuevo instanceof Errores) {
            return valorNuevo;
        }
        if (!lista.getTipo().esCompatible(valorNuevo)) {
            return new Errores("SEMANTICO", "El valor asignado no es compatible con el tipo de la lista", linea, col);
        }
        LinkedList<Object> valores = (LinkedList<Object>) lista.getValor();

        valores.add(valorNuevo);
        tabla.setVariable(new Simbolo(idLista, new Tipo(lista.getTipo().getTipo()), lista.getTipo().getTipo(), tabla.getNombre(), valores, this.linea, this.col, lista.isConstante()));
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // NATIVAS ::= ID:a PUNTO APPEND PAR1 EXPRESION:b PAR2 FINCADENA
        String nodoAppend = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoPunto = "n" + arbol.getContador();
        String nodoAppendLabel = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoAppend + "[label=\"APPEND\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idLista + "\"];\n";
        resultado += nodoPunto + "[label=\".\"];\n";
        resultado += nodoAppendLabel + "[label=\"APPEND\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoAppend + ";\n";
        resultado += nodoAppend + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoAppend + "->" + nodoPunto + ";\n";
        resultado += nodoAppend + "->" + nodoAppendLabel + ";\n";
        resultado += nodoAppend + "->" + nodoPar1 + ";\n";
        resultado += nodoAppend + "->" + nodoExpresion + ";\n";
        resultado += nodoAppend + "->" + nodoPar2 + ";\n";
        resultado += nodoAppend + "->" + nodoPuntoComa + ";\n";

        resultado += this.valor.generarAST(arbol, nodoExpresion);

        return resultado;
    }
}