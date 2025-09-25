package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

public class Length extends Instruccion {
    private Instruccion expresion;

    public Length(Instruccion expresion, int linea, int columna) {
        super(new Tipo(tipoDato.ENTERO), linea, columna);
        this.expresion = expresion;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        var res = this.expresion.interpretar(arbol, tabla);
        if (res instanceof Errores) return res;
        if (res instanceof String) {
            return ((String) res).length();
        } else if (res instanceof LinkedList) {
            return ((LinkedList<?>) res).size();
        } else if (res.getClass().isArray()) {
            return java.lang.reflect.Array.getLength(res);
        } else {
            return new Errores("SEMANTICO", "El parámetro no es un vector, lista o cadena", linea, col);
        }
    }

    @Override
    public String generarAST(Arbol arbol, String str) {
        String nodoLength = "n" + arbol.getContador();
        String nodoLengthLabel = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String resultado = "";

        resultado += nodoLength + "[label=\"LENGTH\"];\n";
        resultado += nodoLengthLabel + "[label=\"length\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";

        resultado += str + "->" + nodoLength + ";\n";
        resultado += nodoLength + "->" + nodoLengthLabel + ";\n";
        resultado += nodoLength + "->" + nodoPar1 + ";\n";
        resultado += nodoLength + "->" + nodoPar2 + ";\n";

        if (this.expresion != null) {
            String nodoExpresion = "n" + arbol.getContador();
            resultado += nodoLength + "->" + nodoExpresion + ";\n";
            resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
            resultado += this.expresion.generarAST(arbol, nodoExpresion);
        }

        return resultado;
    }
}