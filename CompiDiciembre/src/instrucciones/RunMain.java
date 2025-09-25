package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import java.util.HashMap;
import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class RunMain extends Instruccion {
    private String id;
    private LinkedList<HashMap> parametros;

    public RunMain(String id, LinkedList<HashMap> parametros, int linea, int columna) {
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
            newTabla.setNombre(" RUN MAIN " + id);


            //declaramos los parametros
            for (int i = 0; i <metodo.parametros.size();i++){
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
                    return errorList.add(new Errores("SEMANTICO", "Variable no encontrada: " + this.parametros.get(i).get("id"),
                            linea, col));
                }
                var valor = (Instruccion) this.parametros.get(i).get("expresion");
                var resultadoValor = valor.interpretar(arbol, tabla);
                if(resultadoValor instanceof Errores){
                    return resultadoValor;
                }
                //validamos el tipo de dato
                if(valor.tipo.getTipo() != variable.getTipo().getTipo()){
                    return errorList.add(new Errores("SEMANTICO", "Tipo de dato incorrecto en el parametro: " + variable.getId(),
                            linea, col));
                }
                variable.setValor(valor);
            }
            //validar que no hayan parametros null
            for(int i = 0; i< metodo.parametros.size(); i++){
                var identificador = (String) metodo.parametros.get(i).get("id");
                var resultado = newTabla.get(identificador);
                if(resultado == null){
                    return errorList.add(new Errores("SEMANTICO", "Variable no encontrada: " + identificador,
                            linea, col));
                }
                if(resultado.getValor() == null){
                    return errorList.add(new Errores("SEMANTICO", "Falta parametro: " + identificador,
                            linea, col));
                }
            }
            //ejecutamos las instrucciones
            var resultadoMetodo = metodo.interpretar(arbol, newTabla);
            if(resultadoMetodo instanceof Errores){
                return resultadoMetodo;
            }
    }
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // RUN ::= RUNMAIN ID:a PAR1 PARAMSCALL:b PAR2 {: RESULT = new RunMain(a, b, aleft, aright); :}
        //       | RUNMAIN ID:a PAR1 PAR2 {: RESULT = new RunMain(a, new LinkedList<HashMap>(), aleft, aright); :}
        String nodoRunMain = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoParams = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoRunMain + "[label=\"RUNMAIN\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.id + "\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoParams + "[label=\"PARAMETROS\"];\n";

        resultado += str + "->" + nodoRunMain + ";\n";
        resultado += nodoRunMain + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoRunMain + "->" + nodoPar1 + ";\n";
        resultado += nodoRunMain + "->" + nodoParams + ";\n";
        resultado += nodoRunMain + "->" + nodoPar2 + ";\n";

        for (HashMap param : this.parametros) {
            Instruccion expr = (Instruccion) param.get("expresion");
            resultado += expr.generarAST(arbol, nodoParams);
        }

        return resultado;
    }
}
