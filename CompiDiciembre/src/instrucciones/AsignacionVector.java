package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Simbolo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class AsignacionVector extends Instruccion {
    private String idVector;
    private Instruccion indice;
    private Instruccion valor;

    public AsignacionVector(String idVector, Instruccion indice, Instruccion valor, int linea, int columna) {
        super(new simbolos.Tipo(tipoDato.VOID), linea, columna);
        this.idVector = idVector;
        this.indice = indice;
        this.valor = valor;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        Simbolo vector = tabla.get(idVector);
        if (vector == null) {
            return errorList.add(new Errores("SEMANTICO", "Vector no existente: " + idVector, linea, col));
        }
        if (vector.isConstante()) {
            return errorList.add(new Errores("SEMANTICO", "No se puede modificar un vector constante: " + idVector, linea, col));
        }
        Object valorIndice = indice.interpretar(arbol, tabla);
        if (valorIndice instanceof Errores) {
            return valorIndice;
        }
        if (!(valorIndice instanceof Integer)) {
            return errorList.add(new Errores("SEMANTICO", "El índice debe ser un entero", linea, col));
        }
        int idx = (Integer) valorIndice;
        LinkedList<Object> valores = (LinkedList<Object>) vector.getValor();
        if (idx < 0 || idx >= valores.size()) {
            return errorList.add(new Errores("SEMANTICO", "Índice fuera de rango", linea, col));
        }
        Object valorNuevo = valor.interpretar(arbol, tabla);
        if (valorNuevo instanceof Errores) {
            return valorNuevo;
        }
        if (!vector.getTipo().esCompatible(valorNuevo)) {
            return errorList.add(new Errores("SEMANTICO", "El valor asignado no es compatible con el tipo del vector", linea, col));
        }
        valores.set(idx, valorNuevo);
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // ASIGNACION ::= ID:a CORCHETE1 EXPRESION:b CORCHETE2 IGUAL EXPRESION:c FINCADENA
        String nodoAsignacionVector = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoCorchete1 = "n" + arbol.getContador();
        String nodoCorchete2 = "n" + arbol.getContador();
        String nodoIgual = "n" + arbol.getContador();
        String nodoIndice = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoAsignacionVector + "[label=\"ASIGNACION_VECTOR\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idVector + "\"];\n";
        resultado += nodoCorchete1 + "[label=\"[\"];\n";
        resultado += nodoCorchete2 + "[label=\"]\"];\n";
        resultado += nodoIgual + "[label=\"=\"];\n";
        resultado += nodoIndice + "[label=\"INDICE\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoAsignacionVector + ";\n";
        resultado += nodoAsignacionVector + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoAsignacionVector + "->" + nodoCorchete1 + ";\n";
        resultado += nodoAsignacionVector + "->" + nodoIndice + ";\n";
        resultado += nodoAsignacionVector + "->" + nodoCorchete2 + ";\n";
        resultado += nodoAsignacionVector + "->" + nodoIgual + ";\n";
        resultado += nodoAsignacionVector + "->" + nodoExpresion + ";\n";
        resultado += nodoAsignacionVector + "->" + nodoPuntoComa + ";\n";

        resultado += this.indice.generarAST(arbol, nodoIndice);
        resultado += this.valor.generarAST(arbol, nodoExpresion);

        return resultado;
    }
}