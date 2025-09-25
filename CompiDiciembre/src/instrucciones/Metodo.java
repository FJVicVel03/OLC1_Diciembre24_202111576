package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.HashMap;
import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class Metodo extends Instruccion {
    public String id;
    public LinkedList<HashMap> parametros;
    public LinkedList<Instruccion> instrucciones;

    public Metodo(String id, LinkedList<HashMap> parametros, LinkedList<Instruccion> instrucciones, Tipo tipo, int linea, int columna) {
        super(tipo, linea, columna);
        this.id = id;
        this.parametros = parametros;
        this.instrucciones = instrucciones;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        for (var i: this.instrucciones) {
            var resultado = i.interpretar(arbol, tabla);
            // Recuperamos errores
            if (resultado instanceof Errores) {
                return resultado;
            }
            // Verificamos si el resultado es un valor de retorno
            if (resultado instanceof Valor) {
                Valor valor = (Valor) resultado;
                // Validamos el tipo de retorno
                if (this.tipo.getTipo() == tipoDato.VOID) {
                    if (valor.getValor() != null) {
                        return errorList.add(new Errores("SEMANTICO", "Función de tipo VOID no puede retornar un valor", this.linea, this.col));
                    }
                    return valor;
                } else {
                    if (valor.getTipo() != this.tipo.getTipo()) {
                        return errorList.add(new Errores("SEMANTICO", "Tipo de retorno incorrecto", this.linea, this.col));
                    }
                    return valor;
                }
            }

        }
        // Si la función no es VOID y no se ha retornado un valor, se agrega un error
        if (this.tipo.getTipo() != tipoDato.VOID) {
            return errorList.add(new Errores("SEMANTICO", "Función debe retornar un valor", this.linea, this.col));
        }
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        String nodoMetodo = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoParams = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoMetodo + "[label=\"METODO\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.id + "\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoParams + "[label=\"PARAMETROS\"];\n";

        resultado += str + "->" + nodoMetodo + ";\n";
        resultado += nodoMetodo + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoMetodo + "->" + nodoPar1 + ";\n";
        resultado += nodoMetodo + "->" + nodoPar2 + ";\n";
        resultado += nodoPar1 + "->" + nodoParams + ";\n";
        resultado += nodoPar2 + "->" + nodoParams + ";\n";

        for (HashMap param : this.parametros) {
            String nodoParam = "n" + arbol.getContador();
            String nodoParamId = "n" + arbol.getContador();
            String nodoParamId2 = "n" + arbol.getContador();
            String nodoParamExpr = "n" + arbol.getContador();

            resultado += nodoParams + "->" + nodoParam + ";\n";
            resultado += nodoParam + "[label=\"PARAM\"];\n";
            resultado += nodoParam + "->" + nodoParamId + ";\n";
            resultado += nodoParamId + "[label=\"ID\"];\n";
            resultado += nodoParamId2 + "[label=\"" + param.get("id") + "\"];\n";
            resultado += nodoParamId + "->" + nodoParamId2 + ";\n";

            Instruccion expr = (Instruccion) param.get("expresion");
            if (expr != null) {
                resultado += nodoParam + "->" + nodoParamExpr + ";\n";
                resultado += nodoParamExpr + "[label=\"EXPRESION\"];\n";
                resultado += expr.generarAST(arbol, nodoParamExpr);
            }
        }

        return resultado;
    }
}
