package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class If extends Instruccion {

    private Instruccion condicion;
    private LinkedList<Instruccion> instrucciones;
    private LinkedList<Instruccion> instruccionesElse;
    private Instruccion elseIf;

    public If(Instruccion condicion, LinkedList<Instruccion> instrucciones, LinkedList<Instruccion> instruccionesElse,
              Instruccion elseIf, int linea, int col) {
        super(new Tipo(tipoDato.VOID), linea, col);
        this.condicion = condicion;
        this.instrucciones = instrucciones;
        this.instruccionesElse = instruccionesElse;
        this.elseIf = elseIf;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        var cond = this.condicion.interpretar(arbol, tabla);
        if (cond instanceof Errores) {
            return cond;
        }

        // Verificar que cond sea booleano
        if (this.condicion.tipo.getTipo() != tipoDato.BOOLEANO) {
            return errorList.add(new Errores("SEMÁNTICO", "La condición del if debe ser de tipo booleano", this.linea, this.col));
        }

        var newTabla = new tablaSimbolos(tabla, tabla.getNombre() + " IF ");

        LinkedList<Instruccion> instruccionesAEjecutar = (boolean) cond ? this.instrucciones : (this.instruccionesElse != null ? this.instruccionesElse : null);
        if (instruccionesAEjecutar != null) {
            for (var i : instruccionesAEjecutar) {

                if (i instanceof Continue) {
                    return i;
                }
                if (i instanceof Break) {
                    return i;
                }

                var resultado = i.interpretar(arbol, newTabla);
                if(resultado instanceof Valor){
                    return resultado; // Retornar el valor cuando resultado es una instancia de Valor
                }
                if (resultado instanceof Continue) {
                    return resultado; // Continuar con la siguiente iteración cuando resultado es una instancia de Continue
                }
                if (resultado instanceof Break) {
                    return resultado; // Salir de la función cuando resultado es una instancia de Break
                }
                if (resultado instanceof  Return) {
                    return resultado; // Retornar el valor de la expresión cuando resultado es una instancia de Return
                }
                if (resultado instanceof Errores) {
                    arbol.addErrores((Errores) resultado); // Agregar el error a la lista de errores del árbol
                }

            }
        } else if (this.elseIf != null) {
            return this.elseIf.interpretar(arbol, tabla);
        }
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // SIF ::= IF PAR1 EXPRESION:a PAR2 LLAVE1 INSTRUCCIONES:b LLAVE2 {: RESULT = new If(a, b, null,null, aleft, aright); :}
        //     | IF PAR1 EXPRESION:a PAR2 LLAVE1 INSTRUCCIONES:b LLAVE2 ELSE LLAVE1 INSTRUCCIONES:c LLAVE2 {: RESULT = new If(a, b, c,null, aleft, aright); :}
        //     | IF PAR1 EXPRESION:a PAR2 LLAVE1 INSTRUCCIONES:b LLAVE2 ELSE SIF:c {: RESULT = new If(a, b,null,c, aleft, aright); :}
        String nodoIf = "n" + arbol.getContador();
        String nodoCondicion = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoLlave1 = "n" + arbol.getContador();
        String nodoLlave2 = "n" + arbol.getContador();
        String nodoInstrucciones = "n" + arbol.getContador();
        String nodoElse = "n" + arbol.getContador();
        String nodoElseLlave1 = "n" + arbol.getContador();
        String nodoElseLlave2 = "n" + arbol.getContador();
        String nodoInstruccionesElse = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoIf + "[label=\"IF\"];\n";
        resultado += nodoCondicion + "[label=\"CONDICION\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoLlave1 + "[label=\"{\"];\n";
        resultado += nodoLlave2 + "[label=\"}\"];\n";
        resultado += nodoInstrucciones + "[label=\"INSTRUCCIONES\"];\n";

        resultado += str + "->" + nodoIf + ";\n";
        resultado += nodoIf + "->" + nodoPar1 + ";\n";
        resultado += nodoIf + "->" + nodoCondicion + ";\n";
        resultado += nodoIf + "->" + nodoPar2 + ";\n";
        resultado += nodoIf + "->" + nodoLlave1 + ";\n";
        resultado += nodoIf + "->" + nodoInstrucciones + ";\n";
        resultado += nodoIf + "->" + nodoLlave2 + ";\n";

        resultado += this.condicion.generarAST(arbol, nodoCondicion);
        for (Instruccion instruccion : this.instrucciones) {
            resultado += instruccion.generarAST(arbol, nodoInstrucciones);
        }

        if (this.instruccionesElse != null) {
            resultado += nodoIf + "->" + nodoElse + ";\n";
            resultado += nodoElse + "[label=\"ELSE\"];\n";
            resultado += nodoElse + "->" + nodoElseLlave1 + ";\n";
            resultado += nodoElse + "->" + nodoInstruccionesElse + ";\n";
            resultado += nodoElse + "->" + nodoElseLlave2 + ";\n";
            resultado += nodoElseLlave1 + "[label=\"{\"];\n";
            resultado += nodoElseLlave2 + "[label=\"}\"];\n";
            resultado += nodoInstruccionesElse + "[label=\"INSTRUCCIONES\"];\n";

            for (Instruccion instruccion : this.instruccionesElse) {
                resultado += instruccion.generarAST(arbol, nodoInstruccionesElse);
            }
        } else if (this.elseIf != null) {
            resultado += nodoIf + "->" + nodoElse + ";\n";
            resultado += nodoElse + "[label=\"ELSE IF\"];\n";
            resultado += resultado += this.elseIf.generarAST(arbol, nodoElse);
        }

        return resultado;
    }
}

