package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

public class ToString extends Instruccion {
    private Instruccion expresion;

    public ToString(Instruccion expresion, int linea, int columna) {
        super(new Tipo(tipoDato.CADENA), linea, columna);
        this.expresion = expresion;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        Object valor = expresion.interpretar(arbol, tabla);
        if (valor instanceof Errores) {
            return valor;
        }

        if (valor instanceof Integer || valor instanceof Double || valor instanceof Boolean || valor instanceof Character) {
            System.out.println("Valor: " + valor);
            return valor.toString();
        } else {
            return new Errores("SEMANTICO", "Tipo de dato no soportado para ToString", this.linea, this.col);
        }
    }

    @Override
    public String generarAST(Arbol arbol, String str) {
        String nodoToString = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoToString + "[label=\"TOSTRING\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";

        resultado += str + "->" + nodoToString + ";\n";
        resultado += nodoToString + "->" + nodoExpresion + ";\n";
        resultado += this.expresion.generarAST(arbol, nodoExpresion);

        return resultado;
    }
}