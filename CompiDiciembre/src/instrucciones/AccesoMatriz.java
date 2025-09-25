package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Simbolo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

public class AccesoMatriz extends Instruccion {
    private String idMatriz;
    private Instruccion indiceFila;
    private Instruccion indiceColumna;

    public AccesoMatriz(String idMatriz, Instruccion indiceFila, Instruccion indiceColumna, int linea, int columna) {
        super(new simbolos.Tipo(tipoDato.VOID), linea, columna);
        this.idMatriz = idMatriz;
        this.indiceFila = indiceFila;
        this.indiceColumna = indiceColumna;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        Simbolo matriz = tabla.get(idMatriz);
        if (matriz == null) {
            return new Errores("SEMANTICO", "Matriz no existente: " + idMatriz, linea, col);
        }
        Object valorIndiceFila = indiceFila.interpretar(arbol, tabla);
        if (valorIndiceFila instanceof Errores) {
            return valorIndiceFila;
        }
        if (!(valorIndiceFila instanceof Integer)) {
            return new Errores("SEMANTICO", "El índice de fila debe ser un entero", linea, col);
        }
        int idxFila = (Integer) valorIndiceFila;
        LinkedList<Object> valores = (LinkedList<Object>) matriz.getValor();
        if (idxFila < 0 || idxFila >= valores.size()) {
            return new Errores("SEMANTICO", "Índice de fila fuera de rango", linea, col);
        }
        Object valorIndiceColumna = indiceColumna.interpretar(arbol, tabla);
        if (valorIndiceColumna instanceof Errores) {
            return valorIndiceColumna;
        }
        if (!(valorIndiceColumna instanceof Integer)) {
            return new Errores("SEMANTICO", "El índice de columna debe ser un entero", linea, col);
        }
        int idxColumna = (Integer) valorIndiceColumna;
        LinkedList<Object> fila = (LinkedList<Object>) valores.get(idxFila);
        if (idxColumna < 0 || idxColumna >= fila.size()) {
            return new Errores("SEMANTICO", "Índice de columna fuera de rango", linea, col);
        }
        this.tipo.setTipo(matriz.getTipo().getTipo());
        return fila.get(idxColumna);
    }

    @Override
    public String generarAST(Arbol arbol, String str) {
        // EXPRESION ::= ID:a CORCHETE1 EXPRESION:b CORCHETE2 CORCHETE1 EXPRESION:c CORCHETE2
        String nodoAccesoMatriz = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoCorchete1 = "n" + arbol.getContador();
        String nodoCorchete2 = "n" + arbol.getContador();
        String nodoCorchete3 = "n" + arbol.getContador();
        String nodoCorchete4 = "n" + arbol.getContador();
        String nodoIndiceFila = "n" + arbol.getContador();
        String nodoIndiceColumna = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoAccesoMatriz + "[label=\"ACCESO_MATRIZ\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idMatriz + "\"];\n";
        resultado += nodoCorchete1 + "[label=\"[\"];\n";
        resultado += nodoCorchete2 + "[label=\"]\"];\n";
        resultado += nodoCorchete3 + "[label=\"[\"];\n";
        resultado += nodoCorchete4 + "[label=\"]\"];\n";
        resultado += nodoIndiceFila + "[label=\"INDICE_FILA\"];\n";
        resultado += nodoIndiceColumna + "[label=\"INDICE_COLUMNA\"];\n";

        resultado += str + "->" + nodoAccesoMatriz + ";\n";
        resultado += nodoAccesoMatriz + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoAccesoMatriz + "->" + nodoCorchete1 + ";\n";
        resultado += nodoAccesoMatriz + "->" + nodoIndiceFila + ";\n";
        resultado += nodoAccesoMatriz + "->" + nodoCorchete2 + ";\n";
        resultado += nodoAccesoMatriz + "->" + nodoCorchete3 + ";\n";
        resultado += nodoAccesoMatriz + "->" + nodoIndiceColumna + ";\n";
        resultado += nodoAccesoMatriz + "->" + nodoCorchete4 + ";\n";

        resultado += this.indiceFila.generarAST(arbol, nodoIndiceFila);
        resultado += this.indiceColumna.generarAST(arbol, nodoIndiceColumna);

        return resultado;
    }
}