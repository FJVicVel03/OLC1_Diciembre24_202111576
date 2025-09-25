package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class For extends Instruccion {
    private Instruccion asignacion;
    private Instruccion condicion;
    private Instruccion actualizacion;
    private LinkedList<Instruccion> instrucciones;

    public For(Instruccion asignacion, Instruccion condicion, Instruccion actualizacion, LinkedList<Instruccion> instrucciones, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.asignacion = asignacion;
        this.condicion = condicion;
        this.actualizacion = actualizacion;
        this.instrucciones = instrucciones;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        // Nuevo entorno
        tablaSimbolos nuevoEntorno = new tablaSimbolos(tabla, tabla.getNombre());

        // Asignación o declaración
        var res1 = this.asignacion.interpretar(arbol, nuevoEntorno);
        if (res1 instanceof Errores) {
            errorList.add((Errores) res1);
            return res1;
        }

        // Validar la condición -> BOOLEANO
        var cond = this.condicion.interpretar(arbol, nuevoEntorno);
        if (cond instanceof Errores) {
            errorList.add((Errores) cond);
            return cond;
        }
        if (this.condicion.tipo.getTipo() != tipoDato.BOOLEANO) {
            var error = new Errores("SEMANTICO", "La condición debe ser Booleana", this.linea, this.col);
            errorList.add(error);
            return error;
        }

        while ((boolean) cond) {
            // Nuevo entorno
            tablaSimbolos nuevoEntorno2 = new tablaSimbolos(nuevoEntorno, nuevoEntorno.getNombre() + " FOR ");

            // Ejecutar las instrucciones
            for (var i : this.instrucciones) {
                if (i instanceof Break) {
                    return null;
                } else if (i instanceof Continue) {
                    break;
                }
                var res = i.interpretar(arbol, nuevoEntorno2);
                if (res instanceof Break) {
                    return null;
                } else if (res instanceof Continue) {
                    break;
                } else if (res instanceof Errores) {
                    errorList.add((Errores) res);
                    return res;
                } else if(res instanceof Valor){
                    return res;
                }

            }

            // Actualizar la variable
            var act = this.actualizacion.interpretar(arbol, nuevoEntorno);
            if (act instanceof Errores) {
                errorList.add((Errores) act);
                return act;
            }

            // Re-evaluar la condición
            cond = this.condicion.interpretar(arbol, nuevoEntorno);
            if (cond instanceof Errores) {
                errorList.add((Errores) cond);
                return cond;
            }
        }
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // CFOR ::= FOR PAR1 ASIGNACION:a EXPRESION:b FINCADENA ACTUALIZA_FOR:c PAR2 LLAVE1 INSTRUCCIONES:d LLAVE2 {: RESULT = new For(a, b, c, d, aleft, aright); :}
        String nodoFor = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoLlave1 = "n" + arbol.getContador();
        String nodoLlave2 = "n" + arbol.getContador();
        String nodoAsignacion = "n" + arbol.getContador();
        String nodoCondicion = "n" + arbol.getContador();
        String nodoActualizacion = "n" + arbol.getContador();
        String nodoInstrucciones = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoFor + "[label=\"FOR\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoLlave1 + "[label=\"{\"];\n";
        resultado += nodoLlave2 + "[label=\"}\"];\n";
        resultado += nodoAsignacion + "[label=\"ASIGNACION\"];\n";
        resultado += nodoCondicion + "[label=\"CONDICION\"];\n";
        resultado += nodoActualizacion + "[label=\"ACTUALIZACION\"];\n";
        resultado += nodoInstrucciones + "[label=\"INSTRUCCIONES\"];\n";

        resultado += str + "->" + nodoFor + ";\n";
        resultado += nodoFor + "->" + nodoPar1 + ";\n";
        resultado += nodoFor + "->" + nodoAsignacion + ";\n";
        resultado += nodoFor + "->" + nodoCondicion + ";\n";
        resultado += nodoFor + "->" + nodoActualizacion + ";\n";
        resultado += nodoFor + "->" + nodoPar2 + ";\n";
        resultado += nodoFor + "->" + nodoLlave1 + ";\n";
        resultado += nodoFor + "->" + nodoInstrucciones + ";\n";
        resultado += nodoFor + "->" + nodoLlave2 + ";\n";

        resultado += this.asignacion.generarAST(arbol, nodoAsignacion);
        resultado += this.condicion.generarAST(arbol, nodoCondicion);
        resultado += this.actualizacion.generarAST(arbol, nodoActualizacion);
        for (Instruccion instruccion : this.instrucciones) {
            resultado += instruccion.generarAST(arbol, nodoInstrucciones);
        }

        return resultado;
    }
}