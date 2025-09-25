package instrucciones;

import abstracto.Instruccion;
import simbolos.Arbol;
import simbolos.tablaSimbolos;

public class Continue extends Instruccion {
    public Continue(int linea, int columna) {
        super(null, linea, columna);
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        return this;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // ICONTINUE ::= CONTINUE:a FINCADENA {: RESULT = new Continue(aleft, aright); :}
        String nodoContinue = "n" + arbol.getContador();
        String nodoContinueLabel = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoContinue + "[label=\"CONTINUE\"];\n";
        resultado += nodoContinueLabel + "[label=\"continue\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoContinue + ";\n";
        resultado += nodoContinue + "->" + nodoContinueLabel + ";\n";
        resultado += nodoContinue + "->" + nodoPuntoComa + ";\n";

        return resultado;
    }
}
