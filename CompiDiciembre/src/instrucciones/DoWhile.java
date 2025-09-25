package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class DoWhile extends Instruccion {
    private Instruccion expresion;
    private LinkedList<Instruccion> instrucciones;

    public DoWhile(Instruccion expresion, LinkedList<Instruccion> instrucciones, int linea, int col) {
        super(new Tipo(tipoDato.VOID), linea, col);
        this.expresion = expresion;
        this.instrucciones = instrucciones;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        var newTabla = new tablaSimbolos(tabla, tabla.getNombre());

        do {
            var newTabla2 = new tablaSimbolos(newTabla, newTabla.getNombre() + " DOWHILE ");
            for (var i : this.instrucciones) {
                if (i instanceof Break) return null;
                var res = i.interpretar(arbol, newTabla2);
                if (res instanceof Break) return null;
                if (res instanceof Continue) break;
                if (res instanceof Errores) errorList.add((Errores) res);
                if(res instanceof Valor) return res;
            }

            var exp = this.expresion.interpretar(arbol, newTabla);
            if (exp instanceof Errores) {
                errorList.add((Errores) exp);
                return exp;
            }
            if (this.expresion.tipo.getTipo() != tipoDato.BOOLEANO) {
                return errorList.add(new Errores("SEMANTICO", "La condición debe ser Booleana", this.linea, this.col));
            }
        } while ((boolean) this.expresion.interpretar(arbol, newTabla));

        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // CDOWHILE ::= DO LLAVE1 INSTRUCCIONES:a LLAVE2 WHILE PAR1 EXPRESION:b PAR2 FINCADENA {: RESULT = new While(b, a, aleft, aright); :}
        String nodoDoWhile = "n" + arbol.getContador();
        String nodoDo = "n" + arbol.getContador();
        String nodoLlave1 = "n" + arbol.getContador();
        String nodoLlave2 = "n" + arbol.getContador();
        String nodoWhile = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoInstrucciones = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoDoWhile + "[label=\"DOWHILE\"];\n";
        resultado += nodoDo + "[label=\"DO\"];\n";
        resultado += nodoLlave1 + "[label=\"{\"];\n";
        resultado += nodoLlave2 + "[label=\"}\"];\n";
        resultado += nodoWhile + "[label=\"WHILE\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoInstrucciones + "[label=\"INSTRUCCIONES\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoDoWhile + ";\n";
        resultado += nodoDoWhile + "->" + nodoDo + ";\n";
        resultado += nodoDoWhile + "->" + nodoLlave1 + ";\n";
        resultado += nodoDoWhile + "->" + nodoInstrucciones + ";\n";
        resultado += nodoDoWhile + "->" + nodoLlave2 + ";\n";
        resultado += nodoDoWhile + "->" + nodoWhile + ";\n";
        resultado += nodoDoWhile + "->" + nodoPar1 + ";\n";
        resultado += nodoDoWhile + "->" + nodoExpresion + ";\n";
        resultado += nodoDoWhile + "->" + nodoPar2 + ";\n";
        resultado += nodoDoWhile + "->" + nodoPuntoComa + ";\n";

        for (Instruccion instruccion : this.instrucciones) {
            resultado += instruccion.generarAST(arbol, nodoInstrucciones);
        }
        resultado += this.expresion.generarAST(arbol, nodoExpresion);

        return resultado;
    }
}