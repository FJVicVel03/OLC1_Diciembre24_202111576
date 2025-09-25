package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

public class Print extends Instruccion {
    private Instruccion expresion;
    public Print(Instruccion expresion, int linea, int col) {
        super(new Tipo(tipoDato.VOID), linea, col);
        this.expresion = expresion;
    }
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        var resultado = this.expresion.interpretar(arbol, tabla);
        if (resultado instanceof Errores) {
            return resultado;
        }
        arbol.Print(resultado.toString());
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // INSTRUCCION ::= CONSOLE PUNTO LOG PAR1 EXPRESION:a PAR2 FINCADENA
        String nodoPrint = "n" + arbol.getContador();
        String nodoConsole = "n" + arbol.getContador();
        String nodoPunto = "n" + arbol.getContador();
        String nodoLog = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoPrint + "[label=\"PRINT\"];\n";
        resultado += nodoConsole + "[label=\"CONSOLE\"];\n";
        resultado += nodoPunto + "[label=\".\"];\n";
        resultado += nodoLog + "[label=\"LOG\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoPrint + ";\n";
        resultado += nodoPrint + "->" + nodoConsole + ";\n";
        resultado += nodoPrint + "->" + nodoPunto + ";\n";
        resultado += nodoPrint + "->" + nodoLog + ";\n";
        resultado += nodoPrint + "->" + nodoPar1 + ";\n";
        resultado += nodoPrint + "->" + nodoExpresion + ";\n";
        resultado += nodoPrint + "->" + nodoPar2 + ";\n";
        resultado += nodoPrint + "->" + nodoPuntoComa + ";\n";

        resultado += this.expresion.generarAST(arbol, nodoExpresion);

        return resultado;
    }

}
