package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.LinkedList;

public class AccesoVector extends Instruccion {
    private String idVector;
    private Instruccion indice;

    public AccesoVector(String idVector, Instruccion indice, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.idVector = idVector;
        this.indice = indice;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        //Explicacion
        // 1. Se obtiene el vector
        // 2. Se verifica si el vector existe
        // 3. Se obtiene el valor del indice
        // 4. Se verifica si el indice es un error
        // 5. Se verifica si el indice es un entero
        // 6. Se obtiene el indice
        // 7. Se obtiene los valores del vector
        // 8. Se verifica si el indice esta fuera de rango
        // 9. Se retorna el valor del vector en el indice
        Simbolo vector = tabla.get(this.idVector);
        if (vector == null) {
            return new Errores("SEMANTICO", "Vector no existente: " + idVector, linea, col);
        }
        Object valorIndice = indice.interpretar(arbol, tabla);
        if (valorIndice instanceof Errores) {
            return valorIndice;
        }
        if (!(valorIndice instanceof Integer)) {
            return new Errores("SEMANTICO", "El índice debe ser un entero", linea, col);
        }
        int idx = (Integer) valorIndice;
        LinkedList<Object> valores = (LinkedList<Object>) vector.getValor();
        if (idx < 0 || idx >= valores.size()) {
            return new Errores("SEMANTICO", "Índice fuera de rango", linea, col);
        }
        this.tipo.setTipo(vector.getTipo().getTipo());
        return valores.get(idx);
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // EXPRESION ::= ID:a CORCHETE1 EXPRESION:b CORCHETE2
        String nodoAccesoVector = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoCorchete1 = "n" + arbol.getContador();
        String nodoCorchete2 = "n" + arbol.getContador();
        String nodoIndice = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoAccesoVector + "[label=\"ACCESO_VECTOR\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.idVector + "\"];\n";
        resultado += nodoCorchete1 + "[label=\"[\"];\n";
        resultado += nodoCorchete2 + "[label=\"]\"];\n";
        resultado += nodoIndice + "[label=\"INDICE\"];\n";

        resultado += str + "->" + nodoAccesoVector + ";\n";
        resultado += nodoAccesoVector + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoAccesoVector + "->" + nodoCorchete1 + ";\n";
        resultado += nodoAccesoVector + "->" + nodoIndice + ";\n";
        resultado += nodoAccesoVector + "->" + nodoCorchete2 + ";\n";

        resultado += this.indice.generarAST(arbol, nodoIndice);

        return resultado;
    }
}