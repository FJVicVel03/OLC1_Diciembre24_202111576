package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import static excepciones.Errores.errorList;

public class Asignacion extends Instruccion {
    private String id;
    private Instruccion exp;
    private boolean incremento = false;
    private boolean decremento = false;

    public Asignacion(String id, Instruccion exp, int linea, int col) {
        super(exp.tipo, linea, col);
        this.id = id;
        this.exp = exp;
    }


    public Asignacion(String id, int linea, int col, boolean incremento) {
        super(new Tipo(tipoDato.VOID), linea, col);
        this.id = id;
        this.incremento = incremento;
        this.decremento = !incremento;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        // Verificar si la variable existe
        var variable = tabla.get(id);
        if (variable == null) {
            return errorList.add(new Errores("SEMANTICO", "Variable no declarada", this.linea, this.col));
        }

        // Incremento
        if (incremento) {
            if (variable.getTipo().getTipo() == tipoDato.ENTERO || variable.getTipo().getTipo() == tipoDato.DECIMAL) {
                if (variable.getTipo().getTipo() == tipoDato.ENTERO) {
                    variable.setValor((Integer) variable.getValor() + 1);
                } else {
                    variable.setValor((Double) variable.getValor() + 1.0);
                }
                return null;
            } else {
                return errorList.add(new Errores("SEMANTICO", "Incremento no válido para el tipo de variable", this.linea, this.col));
            }
        }

        // Decremento
        if (decremento) {
            if (variable.getTipo().getTipo() == tipoDato.ENTERO || variable.getTipo().getTipo() == tipoDato.DECIMAL) {
                if (variable.getTipo().getTipo() == tipoDato.ENTERO) {
                    variable.setValor((Integer) variable.getValor() - 1);
                } else {
                    variable.setValor((Double) variable.getValor() - 1.0);
                }
                return null;
            } else {
                return errorList.add(new Errores("SEMANTICO", "Decremento no válido para el tipo de variable", this.linea, this.col));
            }
        }

        // Interpretar el nuevo valor a asignar y comprobar si es constante, si es constante, no se puede modificar, si no, se asigna el nuevo valor
        var newValor = this.exp.interpretar(arbol, tabla);
        if (newValor instanceof Errores) {
            return newValor;
        }

        // Validar tipos
        if (variable.getTipo().getTipo() != this.exp.tipo.getTipo()) {
            return errorList.add(new Errores("SEMANTICO", "Tipos incompatibles", this.linea, this.col));
        }

        // Asignar el nuevo valor
        if(variable.isConstante()){
            return errorList.add(new Errores("SEMANTICO", "No se puede modificar una constante", this.linea, this.col));
        }else{
            variable.setValor(newValor);
        }
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // ASIGNACION ::= ID:a IGUAL EXPRESION:b FINCADENA
        String nodoAsignacion = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoIgual = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoAsignacion + "[label=\"ASIGNACION\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.id + "\"];\n";
        resultado += nodoIgual + "[label=\"=\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoAsignacion + ";\n";
        resultado += nodoAsignacion + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoAsignacion + "->" + nodoIgual + ";\n";
        resultado += nodoAsignacion + "->" + nodoExpresion + ";\n";
        resultado += nodoAsignacion + "->" + nodoPuntoComa + ";\n";

        resultado += this.exp.generarAST(arbol, nodoExpresion);

        return resultado;
    }
}