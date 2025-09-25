package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import static excepciones.Errores.errorList;

public class Casteo extends Instruccion {
    private Instruccion expresion;
    private Tipo tipo;

    public Casteo(Instruccion expresion, Tipo tipo, int linea, int col) {
        super(tipo, linea, col);
        this.expresion = expresion;
        this.tipo = tipo;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        Object valor = this.expresion.interpretar(arbol, tabla);
        if (valor instanceof Errores){
            errorList.add((Errores) valor);
            return valor;
        }
        switch (this.tipo.getTipo()) {
            case tipoDato.ENTERO:
                return this.castearEntero(valor);
            case tipoDato.DECIMAL:
                return this.castearDecimal(valor);
            case tipoDato.CARACTERES:
                return this.castearCaracter(valor);
            default:
                return errorList.add(new Errores("Semantico", "Tipo de dato no válido", this.linea, this.col));
        }
    }

    @Override
    public String generarAST(Arbol arbol, String str) {
        // CASTEO ::= CAST PAR1 EXPRESION:a AS TIPO:b PAR2 {: RESULT = new Casteo(a, b, aleft, aright); :}
        String nodoCasteo = "n" + arbol.getContador();
        String nodoCast = "n" + arbol.getContador();
        String nodoPar1 = "n" + arbol.getContador();
        String nodoPar2 = "n" + arbol.getContador();
        String nodoAs = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoTipo = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoCasteo + "[label=\"CASTEO\"];\n";
        resultado += nodoCast + "[label=\"CAST\"];\n";
        resultado += nodoPar1 + "[label=\"(\"];\n";
        resultado += nodoPar2 + "[label=\")\"];\n";
        resultado += nodoAs + "[label=\"AS\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoTipo + "[label=\"TIPO\"];\n";

        resultado += str + "->" + nodoCasteo + ";\n";
        resultado += nodoCasteo + "->" + nodoCast + ";\n";
        resultado += nodoCasteo + "->" + nodoPar1 + ";\n";
        resultado += nodoCasteo + "->" + nodoExpresion + ";\n";
        resultado += nodoCasteo + "->" + nodoAs + ";\n";
        resultado += nodoCasteo + "->" + nodoTipo + ";\n";
        resultado += nodoCasteo + "->" + nodoPar2 + ";\n";

        resultado += this.expresion.generarAST(arbol, nodoExpresion);

        return resultado;
    }

    public Object castearEntero(Object valor) {
        var tipoE = this.expresion.tipo.getTipo(); // if tipo es igual a  entero

        if (valor instanceof Double) {
            this.tipo.setTipo(tipoDato.ENTERO);
            return (int) Math.floor((double) valor);
        } else if (valor instanceof Character) {
            this.tipo.setTipo(tipoDato.ENTERO);
            return (int) valor.toString().charAt(0);
        } else {
            return errorList.add(new Errores("Semantico", "No se puede castear a entero", this.linea, this.col));
        }
    }

    public Object castearCaracter(Object valor) {
        if (valor instanceof Integer) {
            this.tipo.setTipo(tipoDato.CARACTERES);
            //devolver valor del ascii
            return (char) (int) valor;
        }else if(valor instanceof Double){
            this.tipo.setTipo(tipoDato.CARACTERES);
            return (char) (double) valor;
        }
        else {
            return errorList.add(new Errores("Semantico", "No se puede castear a caracter", this.linea, this.col));
        }
    }

    public Object castearDecimal(Object valor) {
        if (valor instanceof Integer) {
            this.tipo.setTipo(tipoDato.DECIMAL);
            return (double) (int) valor;
        } else if (valor instanceof Character) {
            this.tipo.setTipo(tipoDato.DECIMAL);
            return (double) valor.toString().charAt(0);
        } else {
            return errorList.add(new Errores("Semantico", "No se puede castear a decimal", this.linea, this.col));
        }
    }
}
