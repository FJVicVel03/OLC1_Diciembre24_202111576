package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.LinkedList;

public class Set extends Instruccion {
    private String idLista;
    private Instruccion indice;
    private Instruccion nuevoValor;

    public Set(String idLista, Instruccion indice, Instruccion nuevoValor, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.idLista = idLista;
        this.indice = indice;
        this.nuevoValor = nuevoValor;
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
        Object valorNuevo = nuevoValor.interpretar(arbol, tabla);
        if (valorNuevo instanceof Errores) {
            return valorNuevo;
        }
        if (!lista.getTipo().esCompatible(valorNuevo)) {
            return new Errores("SEMANTICO", "El valor asignado no es compatible con el tipo de la lista", linea, col);
        }
        valores.set(idx, valorNuevo);
        lista.setValor(valores);
        tabla.setVariable(lista);
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // NATIVAS ::= ID:a PUNTO SET PAR1 EXPRESION:b COMA EXPRESION:c PAR2 FINCADENA
        String nodoSet = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoPunto = "n" + arbol.getContador();
        String nodoSetLabel = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoComa = "n" + arbol.getContador();
        String nodoExpresion1 = "n" + arbol.getContador();
        String nodoExpresion2 = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoSet + "[label=\"SET\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idLista + "\"];\n";
        resultado += nodoPunto + "[label=\".\"];\n";
        resultado += nodoSetLabel + "[label=\"set\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoComa + "[label=\",\"];\n";
        resultado += nodoExpresion1 + "[label=\"EXPRESION\"];\n";
        resultado += nodoExpresion2 + "[label=\"EXPRESION\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoSet + ";\n";
        resultado += nodoSet + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoSet + "->" + nodoPunto + ";\n";
        resultado += nodoSet + "->" + nodoSetLabel + ";\n";
        resultado += nodoSet + "->" + nodoPar1 + ";\n";
        resultado += nodoSet + "->" + nodoExpresion1 + ";\n";
        resultado += nodoSet + "->" + nodoComa + ";\n";
        resultado += nodoSet + "->" + nodoExpresion2 + ";\n";
        resultado += nodoSet + "->" + nodoPar2 + ";\n";
        resultado += nodoSet + "->" + nodoPuntoComa + ";\n";

        resultado += this.indice.generarAST(arbol, nodoExpresion1);
        resultado += this.nuevoValor.generarAST(arbol, nodoExpresion2);

        return resultado;
    }
}