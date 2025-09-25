package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class While extends Instruccion {
    private Instruccion condicion;
    private LinkedList<Instruccion> instrucciones;

    public While(Instruccion condicion, LinkedList<Instruccion> instrucciones, int linea, int col) {
        super(new Tipo(tipoDato.VOID), linea, col);
        this.condicion = condicion;
        this.instrucciones = instrucciones;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        var entornoCondicion = new tablaSimbolos(tabla, tabla.getNombre());
        var condi = this.condicion.interpretar(arbol, entornoCondicion);
        if (condi instanceof Errores) return condi;
        if (this.condicion.tipo.getTipo() != tipoDato.BOOLEANO) return new Errores("Semantico", "La condicion no es booleana", this.linea, this.col);

        while ((boolean) this.condicion.interpretar(arbol, entornoCondicion)) {
            var entornoWhile = new tablaSimbolos(entornoCondicion, entornoCondicion.getNombre() + " WHILE ");
            for (var i : this.instrucciones) {
                if (i instanceof Break) return null;
                var resIns = i.interpretar(arbol, entornoWhile);
                if (resIns instanceof Break) return null;
                if (resIns instanceof Continue) break;
                if (resIns instanceof Errores) errorList.add((Errores) resIns);
                if(resIns instanceof Valor) return resIns;

            }
        }
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // CWHILE ::= WHILE PAR1 EXPRESION:a PAR2 LLAVE1 INSTRUCCIONES:b LLAVE2 {: RESULT = new While(a, b, aleft, aright); :}
        String nodoWhile = "n" + arbol.getContador();
        String nodoWhileLabel = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoLlave1 = "n" + arbol.getContador();
        String nodoLlave2 = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoInstrucciones = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoWhile + "[label=\"WHILE\"];\n";
        resultado += nodoWhileLabel + "[label=\"while\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoLlave1 + "[label=\"{\"];\n";
        resultado += nodoLlave2 + "[label=\"}\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoInstrucciones + "[label=\"INSTRUCCIONES\"];\n";

        resultado += str + "->" + nodoWhile + ";\n";
        resultado += nodoWhile + "->" + nodoWhileLabel + ";\n";
        resultado += nodoWhile + "->" + nodoPar1 + ";\n";
        resultado += nodoWhile + "->" + nodoExpresion + ";\n";
        resultado += nodoWhile + "->" + nodoPar2 + ";\n";
        resultado += nodoWhile + "->" + nodoLlave1 + ";\n";
        resultado += nodoWhile + "->" + nodoInstrucciones + ";\n";
        resultado += nodoWhile + "->" + nodoLlave2 + ";\n";

        resultado += this.condicion.generarAST(arbol, nodoExpresion);
        for (Instruccion instruccion : this.instrucciones) {
            resultado += instruccion.generarAST(arbol, nodoInstrucciones);
        }

        return resultado;
    }
}