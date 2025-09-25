package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import static excepciones.Errores.errorList;

public class Round extends Instruccion {
    private Instruccion expresion;

    public Round(Instruccion expresion, int linea, int columna) {
        super(new Tipo(tipoDato.ENTERO), linea, columna);
        this.expresion = expresion;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        var res = this.expresion.interpretar(arbol, tabla);
        if (res instanceof Errores) return res;
        if (!(res instanceof Double)) {
            return errorList.add(new Errores("SEMANTICO", "La expresion no es de tipo numerico", linea, col));
        }
        double valor = (Double) res;
        int resultado = (valor - Math.floor(valor) >= 0.5) ? (int) Math.ceil(valor) : (int) Math.floor(valor);
        return resultado;
    }

    @Override
    public String generarAST(Arbol arbol, String str) {
        String nodoRound = "n" + arbol.getContador();
        String nodoRoundLabel = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String resultado = "";

        resultado += nodoRound + "[label=\"ROUND\"];\n";
        resultado += nodoRoundLabel + "[label=\"round\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";

        resultado += str + "->" + nodoRound + ";\n";
        resultado += nodoRound + "->" + nodoRoundLabel + ";\n";
        resultado += nodoRound + "->" + nodoPar1 + ";\n";
        resultado += nodoRound + "->" + nodoPar2 + ";\n";

        if (this.expresion != null) {
            String nodoExpresion = "n" + arbol.getContador();
            resultado += nodoRound + "->" + nodoExpresion + ";\n";
            resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
            resultado += this.expresion.generarAST(arbol, nodoExpresion);
        }

        return resultado;
    }
}