package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import static excepciones.Errores.errorList;

public class Return extends Instruccion {
    private Instruccion expresion;

    public Return(Instruccion expresion, int linea, int columna) {
        super(new Tipo(expresion != null ? expresion.tipo.getTipo() : tipoDato.VOID), linea, columna);
        this.expresion = expresion;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        //explicacion
        //si la expresion es nula, entonces retornamos un valor void
        //si no, retornamos el valor de la expresion
        if (this.expresion == null) return new Valor(tipoDato.VOID, null);
        else {
            var res = this.expresion.interpretar(arbol, tabla);
            if (res instanceof Errores) return res;
            return new Valor(this.expresion.tipo.getTipo(), res);
        }
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // IRETURN ::= RETURN EXPRESION:a FINCADENA {: RESULT = new Return(a, aleft, aright); :}
        //           | RETURN:a FINCADENA {: RESULT = new Return(null, aleft, aright); :}
        String nodoReturn = "n" + arbol.getContador();
        String nodoReturnLabel = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();
        String resultado = "";

        resultado += nodoReturn + "[label=\"RETURN\"];\n";
        resultado += nodoReturnLabel + "[label=\"return\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoReturn + ";\n";
        resultado += nodoReturn + "->" + nodoReturnLabel + ";\n";
        resultado += nodoReturn + "->" + nodoPuntoComa + ";\n";

        if (this.expresion != null) {
            String nodoExpresion = "n" + arbol.getContador();
            resultado += nodoReturn + "->" + nodoExpresion + ";\n";
            resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
            resultado += this.expresion.generarAST(arbol, nodoExpresion);
        }

        return resultado;
    }
}
class Valor{
    private tipoDato tipo;
    private Object valor;

    public Valor(tipoDato tipo, Object valor){
        this.tipo = tipo;
        this.valor = valor;
    }
    public tipoDato getTipo(){
        return tipo;
    }
    public Object getValor(){
        return valor;
    }
}
