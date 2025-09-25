package expresiones;

import abstracto.Instruccion;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

public class Nativo extends Instruccion {
    public Object valor;
    public Nativo(Object valor, Tipo tipo, int linea, int col) {
        super(tipo, linea, col);
        this.valor = valor;
    }

    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        if(this.tipo.getTipo() == tipoDato.CARACTERES){
            return this.valor.toString().charAt(0);
        }
        return this.valor;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // NATIVO
        // valor
        // NATIVO -> VALOR
        //ANTERIOR -> NATIVO

        String nodoNativo = "n" + arbol.getContador(); //n1
        String nodoValor = "n" + arbol.getContador(); //n2

        String resultado = "";
        resultado += nodoNativo + "[label=\"NATIVO\"];\n";
        resultado += nodoValor + "[label=\"" + this.valor.toString() + "\"];\n";
        resultado += nodoNativo + " -> " + nodoValor + ";\n";
        resultado += str + " -> " + nodoNativo + ";\n";
        return resultado;
    }
}
