package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Simbolo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class AsignacionMatriz extends Instruccion {
    private String idMatriz;
    private Instruccion indiceFila;
    private Instruccion indiceColumna;
    private Instruccion valor;

    public AsignacionMatriz(String idMatriz, Instruccion indiceFila, Instruccion indiceColumna, Instruccion valor, int linea, int columna) {
        super(new simbolos.Tipo(tipoDato.VOID), linea, columna);
        this.idMatriz = idMatriz;
        this.indiceFila = indiceFila;
        this.indiceColumna = indiceColumna;
        this.valor = valor;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        Simbolo matriz = tabla.get(idMatriz);
        if (matriz == null) {
            return errorList.add(new Errores("SEMANTICO", "Matriz no existente: " + idMatriz, linea, col));
        }
        if (matriz.isConstante()) {
            return errorList.add(new Errores("SEMANTICO", "No se puede modificar una matriz constante: " + idMatriz, linea, col));
        }
        Object valorIndiceFila = indiceFila.interpretar(arbol, tabla);
        if (valorIndiceFila instanceof Errores) {
            return valorIndiceFila;
        }
        if (!(valorIndiceFila instanceof Integer)) {
            return errorList.add(new Errores("SEMANTICO", "El índice de fila debe ser un entero", linea, col));
        }
        int idxFila = (Integer) valorIndiceFila;
        LinkedList<Object> valores = (LinkedList<Object>) matriz.getValor();
        if (idxFila < 0 || idxFila >= valores.size()) {
            return errorList.add(new Errores("SEMANTICO", "Índice de fila fuera de rango", linea, col));
        }
        Object valorIndiceColumna = indiceColumna.interpretar(arbol, tabla);
        if (valorIndiceColumna instanceof Errores) {
            return valorIndiceColumna;
        }
        if (!(valorIndiceColumna instanceof Integer)) {
            return errorList.add(new Errores("SEMANTICO", "El índice de columna debe ser un entero", linea, col));
        }
        int idxColumna = (Integer) valorIndiceColumna;
        LinkedList<Object> fila = (LinkedList<Object>) valores.get(idxFila);
        if (idxColumna < 0 || idxColumna >= fila.size()) {
            return errorList.add(new Errores("SEMANTICO", "Índice de columna fuera de rango", linea, col));
        }
        Object valorNuevo = valor.interpretar(arbol, tabla);
        if (valorNuevo instanceof Errores) {
            return valorNuevo;
        }
        if (!matriz.getTipo().esCompatible(valorNuevo)) {
            return errorList.add(new Errores("SEMANTICO", "El valor asignado no es compatible con el tipo de la matriz", linea, col));
        }
        fila.set(idxColumna, valorNuevo);
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // ASIGNACION ::= ID:a CORCHETE1 EXPRESION:b CORCHETE2 CORCHETE1 EXPRESION:c CORCHETE2 IGUAL EXPRESION:d FINCADENA
        String nodoAsignacionMatriz = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoCorchete1 = "n" + arbol.getContador();
        String nodoCorchete2 = "n" + arbol.getContador();
        String nodoCorchete3 = "n" + arbol.getContador();
        String nodoCorchete4 = "n" + arbol.getContador();
        String nodoIgual = "n" + arbol.getContador();
        String nodoIndiceFila = "n" + arbol.getContador();
        String nodoIndiceColumna = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoAsignacionMatriz + "[label=\"ASIGNACION_MATRIZ\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idMatriz + "\"];\n";
        resultado += nodoCorchete1 + "[label=\"[\"];\n";
        resultado += nodoCorchete2 + "[label=\"]\"];\n";
        resultado += nodoCorchete3 + "[label=\"[\"];\n";
        resultado += nodoCorchete4 + "[label=\"]\"];\n";
        resultado += nodoIgual + "[label=\"=\"];\n";
        resultado += nodoIndiceFila + "[label=\"INDICE_FILA\"];\n";
        resultado += nodoIndiceColumna + "[label=\"INDICE_COLUMNA\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoAsignacionMatriz + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoCorchete1 + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoIndiceFila + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoCorchete2 + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoCorchete3 + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoIndiceColumna + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoCorchete4 + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoIgual + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoExpresion + ";\n";
        resultado += nodoAsignacionMatriz + "->" + nodoPuntoComa + ";\n";

        resultado += this.indiceFila.generarAST(arbol, nodoIndiceFila);
        resultado += this.indiceColumna.generarAST(arbol, nodoIndiceColumna);
        resultado += this.valor.generarAST(arbol, nodoExpresion);

        return resultado;
    }
}