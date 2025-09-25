package instrucciones;

import abstracto.Instruccion;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

public class Break extends Instruccion {
    public Break(int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        return this;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // IBREAK ::= BREAK:a FINCADENA {: RESULT = new Break(aleft, aright); :}
        String nodoBreak = "n" + arbol.getContador();
        String nodoBreakLabel = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoBreak + "[label=\"BREAK\"];\n";
        resultado += nodoBreakLabel + "[label=\"break\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoBreak + ";\n";
        resultado += nodoBreak + "->" + nodoBreakLabel + ";\n";
        resultado += nodoBreak + "->" + nodoPuntoComa + ";\n";

        return resultado;
    }
}
