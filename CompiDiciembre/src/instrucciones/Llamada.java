package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.HashMap;
import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class Llamada extends Instruccion {
    private String id;
    private LinkedList<HashMap> parametros;

    public Llamada(String id, LinkedList<HashMap> parametros, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.id = id;
        this.parametros = parametros;
    }
    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        var busqueda = arbol.getFuncion(id);
        if(busqueda == null){
            return errorList.add(new Errores("SEMANTICO", "Función no encontrada: " + id,
                    linea, col));
        }
        if(busqueda instanceof Metodo metodo){
            var newTabla = new tablaSimbolos(arbol.getTablaGlobal(), tabla.getNombre());
            newTabla.setNombre(" LLAMADA " + id);


            //declaramos los parametros
            for (int i = 0; i < metodo.parametros.size(); i++){
                var identificador = (String) metodo.parametros.get(i).get("id");
                var tipo = (Tipo) metodo.parametros.get(i).get("tipo");
                var expresion = (Instruccion) metodo.parametros.get(i).get("expresion");

                Object valorExpresion = null;

                //validamos la expresion
                if(expresion != null){
                    valorExpresion = expresion.interpretar(arbol, tabla);
                    if(valorExpresion instanceof Errores){
                        return valorExpresion;
                    }
                    if(tipo.getTipo() != expresion.tipo.getTipo()){
                        return errorList.add(new Errores("SEMANTICO", "Tipo de dato incorrecto en el parametro: " + identificador,
                                linea, col));
                    }
                }
                //si no se declara
                //    public Simbolo(String id, Tipo tipo, tipoDato tipoDato, String entorno, Object valor, int linea, int columna, boolean constante) {
                if(!newTabla.setVariable(new Simbolo(identificador, tipo, tipo.getTipo(), newTabla.getNombre(), valorExpresion, linea, col, false))){
                    return errorList.add(new Errores("SEMANTICO", "Variable ya declarada: " + identificador,
                            linea, col));
                }
            }
            //reasignar el valor
            for (int i = 0; i< this.parametros.size(); i++){
                var variable = newTabla.get((String) this.parametros.get(i).get("id"));
                if(variable == null){
                    return errorList.add(new Errores("SEMANTICO", "Variable no declarada: " + this.parametros.get(i).get("id"),
                            linea, col));
                }
                var valor = (Instruccion) this.parametros.get(i).get("expresion");
                var resultado = valor.interpretar(arbol, tabla);
                if(resultado instanceof Errores){
                    return resultado;
                }
                //se validan los tipos
                if(valor.tipo.getTipo() != variable.getTipo().getTipo()){
                    return errorList.add(new Errores("SEMANTICO", "Tipo de dato incorrecto en el parametro: " + variable.getId(),
                            linea, col));
                }
                variable.setValor(resultado);
            }
            //validar parametros, que no existan null
            for (int i=0;i<metodo.parametros.size(); i++){
                var identificador = (String) metodo.parametros.get(i).get("id");
                var resultado = newTabla.get(identificador);
                if(resultado == null){
                    return errorList.add(new Errores("SEMANTICO", "Falta parametro: " + identificador,
                            linea, col));
                }
                if(resultado.getValor() == null){
                    return errorList.add(new Errores("SEMANTICO", "Valor nulo en el parametro: " + identificador,
                            linea, col));
                }
            }
            var resultadoMetodo = metodo.interpretar(arbol, newTabla);
            if(resultadoMetodo instanceof Errores){
                return resultadoMetodo;
            }
            if(resultadoMetodo instanceof Valor){
                this.tipo = metodo.tipo;
                Valor retorno = (Valor) resultadoMetodo;
                return retorno.getValor();
            }
        }
        return null;

    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        String nodoLlamada = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoParams = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoLlamada + "[label=\"LLAMADA\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.id + "\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoParams + "[label=\"PARAMETROS\"];\n";

        resultado += str + "->" + nodoLlamada + ";\n";
        resultado += nodoLlamada + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoLlamada + "->" + nodoPar1 + ";\n";
        resultado += nodoLlamada + "->" + nodoParams + ";\n";
        resultado += nodoLlamada + "->" + nodoPar2 + ";\n";

        for (int i = 0; i < this.parametros.size(); i++) {
            String nodoParam = "n" + arbol.getContador();
            String nodoParamId = "n" + arbol.getContador();
            String nodoParamExpr = "n" + arbol.getContador();

            resultado += nodoParams + "->" + nodoParam + ";\n";
            resultado += nodoParam + "[label=\"PARAM\"];\n";
            resultado += nodoParam + "->" + nodoParamId + ";\n";
            resultado += nodoParamId + "[label=\"ID\"];\n";
            resultado += nodoParamId + "->" + "n" + arbol.getContador() + "[label=\"" + this.parametros.get(i).get("id") + "\"];\n";

            Instruccion expr = (Instruccion) this.parametros.get(i).get("expresion");
            if (expr != null) {
                resultado += nodoParam + "->" + nodoParamExpr + ";\n";
                resultado += nodoParamExpr + "[label=\"EXPRESION\"];\n";
                resultado += expr.generarAST(arbol, nodoParamExpr);
            }
        }



        return resultado;
    }


}
