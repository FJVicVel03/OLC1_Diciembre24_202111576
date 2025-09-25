package instrucciones;

import abstracto.Instruccion;
import simbolos.*;
import excepciones.Errores;

import java.util.HashMap;
import java.util.LinkedList;

public class DeclaracionMatriz extends Instruccion {
    private String id;
    private Tipo tipo;
    private LinkedList<Instruccion> valores;
    private LinkedList<Instruccion> valores2;
    private boolean esConstante;

    public DeclaracionMatriz(String id, Tipo tipo, LinkedList<Instruccion> valores, LinkedList<Instruccion> valores2, boolean esConstante, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.id = id;
        this.tipo = tipo;
        this.valores = valores;
        this.valores2 = valores2;
        this.esConstante = esConstante;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        //Explicacion
        // 1. Se obtiene el tipo de la variable
        // 2. Se obtiene el valor de la variable
        // 3. Se verifica si el valor es un error
        // 4. Se verifica si el valor es un entero
        // 5. Se obtiene el indice
        // 6. Se obtiene los valores del vector
        // 7. Se verifica si el indice esta fuera de rango
        // 8. Se retorna el valor del vector en el indice

        LinkedList<Object> valoresInterpretados = new LinkedList<>();
        for (Instruccion valor : valores) {
            Object valorInterpretado = valor.interpretar(arbol, tabla);
            if (valorInterpretado instanceof Errores) {
                return valorInterpretado;
            }
            valoresInterpretados.add(valorInterpretado);
        }

        LinkedList<Object> valores2Interpretados = new LinkedList<>();
        for (Instruccion valor : valores2) {
            Object valorInterpretado = valor.interpretar(arbol, tabla);
            if (valorInterpretado instanceof Errores) {
                return valorInterpretado;
            }
            valores2Interpretados.add(valorInterpretado);
        }

        LinkedList<Object> matrizCompleta = new LinkedList<>();
        matrizCompleta.add(valoresInterpretados);
        matrizCompleta.add(valores2Interpretados);

        tabla.setVariable(new Simbolo(id, new Tipo(tipo.getTipo()), tipo.getTipo(), tabla.getNombre(), matrizCompleta, this.linea, this.col, esConstante));
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // DECLARACION ::= LET ID:a DOSPUNTOS TIPO:b CORCHETE1 CORCHETE2 CORCHETE1 CORCHETE2 IGUAL CORCHETE1 CORCHETE1 LISTA_COLUMNA:c CORCHETE2 COMA CORCHETE1 LISTA_FILA:d CORCHETE2 CORCHETE2 FINCADENA
        // DECLARACION ::= CONST ID:a DOSPUNTOS TIPO:b CORCHETE1 CORCHETE2 CORCHETE1 CORCHETE2 IGUAL CORCHETE1 CORCHETE1 LISTA_COLUMNA:c CORCHETE2 COMA CORCHETE1 LISTA_FILA:d CORCHETE2 CORCHETE2 FINCADENA
        String nodoDeclaracionMatriz = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoTipo = "n" + arbol.getContador();
        String nodoTipo2 = "n" + arbol.getContador();
        String nodoCorchete1 = "n" + arbol.getContador();
        String nodoCorchete2 = "n" + arbol.getContador();
        String nodoCorchete3 = "n" + arbol.getContador();
        String nodoCorchete4 = "n" + arbol.getContador();
        String nodoIgual = "n" + arbol.getContador();
        String nodoListaColumna = "n" + arbol.getContador();
        String nodoListaFila = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoDeclaracionMatriz + "[label=\"DECLARACION_MATRIZ\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.id + "\"];\n";
        resultado += nodoTipo + "[label=\"TIPO\"];\n";
        resultado += nodoTipo2 + "[label=\"" + this.tipo.getTipoOperador() + "\"];\n";
        resultado += nodoCorchete1 + "[label=\"[\"];\n";
        resultado += nodoCorchete2 + "[label=\"]\"];\n";
        resultado += nodoCorchete3 + "[label=\"[\"];\n";
        resultado += nodoCorchete4 + "[label=\"]\"];\n";
        resultado += nodoIgual + "[label=\"=\"];\n";
        resultado += nodoListaColumna + "[label=\"LISTA_COLUMNA\"];\n";
        resultado += nodoListaFila + "[label=\"LISTA_FILA\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoDeclaracionMatriz + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoTipo + ";\n";
        resultado += nodoTipo + "->" + nodoTipo2 + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoCorchete1 + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoCorchete2 + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoCorchete3 + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoCorchete4 + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoIgual + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoListaColumna + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoListaFila + ";\n";
        resultado += nodoDeclaracionMatriz + "->" + nodoPuntoComa + ";\n";

        for (Instruccion instr : valores) {
            resultado += nodoListaColumna + "->" + instr.generarAST(arbol, nodoListaColumna) + ";\n";
        }

        for (Instruccion instr : valores2) {
            resultado += nodoListaFila + "->" + instr.generarAST(arbol, nodoListaFila) + ";\n";
        }

        return resultado;
    }
}