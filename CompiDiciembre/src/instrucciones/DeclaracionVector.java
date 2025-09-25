package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.LinkedList;

public class DeclaracionVector extends Instruccion {
    private String id;
    private Tipo tipo;
    private LinkedList<Instruccion> valores;
    private boolean esConstante;

    public DeclaracionVector(String id, Tipo tipo, LinkedList<Instruccion> valores, boolean esConstante, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.id = id;
        this.tipo = tipo;
        this.valores = valores;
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
        tabla.setVariable(new Simbolo(id, new Tipo(tipo.getTipo()), tipo.getTipo(), tabla.getNombre(), valoresInterpretados, this.linea, this.col, esConstante));
    return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // DECLARACION ::= LET ID:a DOSPUNTOS TIPO:b CORCHETE1 CORCHETE2 IGUAL CORCHETE1 LISTA_VALORES:c CORCHETE2 FINCADENA
        // DECLARACION ::= CONST ID:a DOSPUNTOS TIPO:b CORCHETE1 CORCHETE2 IGUAL CORCHETE1 LISTA_VALORES:c CORCHETE2 FINCADENA
        String nodoDeclaracionVector = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoTipo = "n" + arbol.getContador();
        String nodoTipo2 = "n" + arbol.getContador();
        String nodoCorchete1 = "n" + arbol.getContador();
        String nodoCorchete2 = "n" + arbol.getContador();
        String nodoIgual = "n" + arbol.getContador();
        String nodoListaValores = "n" + arbol.getContador();

        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoDeclaracionVector + "[label=\"DECLARACION_VECTOR\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.id + "\"];\n";
        resultado += nodoTipo + "[label=\"TIPO\"];\n";
        resultado += nodoTipo2 + "[label=\"" + this.tipo.getTipoOperador() + "\"];\n";
        resultado += nodoCorchete1 + "[label=\"[\"];\n";
        resultado += nodoCorchete2 + "[label=\"]\"];\n";
        resultado += nodoIgual + "[label=\"=\"];\n";
        resultado += nodoListaValores + "[label=\"LISTA_VALORES\"];\n";

        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoDeclaracionVector + ";\n";
        resultado += nodoDeclaracionVector + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoDeclaracionVector + "->" + nodoTipo + ";\n";
        resultado += nodoTipo + "->" + nodoTipo2 + ";\n";
        resultado += nodoDeclaracionVector + "->" + nodoCorchete1 + ";\n";
        resultado += nodoDeclaracionVector + "->" + nodoCorchete2 + ";\n";
        resultado += nodoDeclaracionVector + "->" + nodoIgual + ";\n";
        resultado += nodoDeclaracionVector + "->" + nodoListaValores + ";\n";
        resultado += nodoDeclaracionVector + "->" + nodoPuntoComa + ";\n";

        for (Instruccion valor : valores) {
            resultado += valor.generarAST(arbol, nodoListaValores);
        }



        return resultado;
    }
}