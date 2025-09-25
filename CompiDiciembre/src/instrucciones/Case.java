package instrucciones;

import abstracto.Instruccion;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

public class Case extends Instruccion {
    private Instruccion condicion;
    private LinkedList<Instruccion> instrucciones;

    public Case(Instruccion condicion, LinkedList<Instruccion> instrucciones, int linea, int columna){
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.condicion = condicion;
        this.instrucciones = instrucciones;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla){
        return this.condicion.interpretar(arbol, tabla);

    }
    public LinkedList<Instruccion>getInstrucciones(){
        return this.instrucciones;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // CASO ::= EXPRESION:a FDERECHA LLAVE1 INSTRUCCIONES:b LLAVE2 {: RESULT = new Case(a, b, aleft, aright); :}
        String nodoCase = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoFlecha = "n" + arbol.getContador();
        String nodoLlave1 = "n" + arbol.getContador();
        String nodoLlave2 = "n" + arbol.getContador();
        String nodoInstrucciones = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoCase + "[label=\"CASE\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoFlecha + "[label=\"->\"];\n";
        resultado += nodoLlave1 + "[label=\"{\"];\n";
        resultado += nodoLlave2 + "[label=\"}\"];\n";
        resultado += nodoInstrucciones + "[label=\"INSTRUCCIONES\"];\n";

        resultado += str + "->" + nodoCase + ";\n";
        resultado += nodoCase + "->" + nodoExpresion + ";\n";
        resultado += nodoCase + "->" + nodoFlecha + ";\n";
        resultado += nodoCase + "->" + nodoLlave1 + ";\n";
        resultado += nodoCase + "->" + nodoInstrucciones + ";\n";
        resultado += nodoCase + "->" + nodoLlave2 + ";\n";

        resultado += this.condicion.generarAST(arbol, nodoExpresion);
        for (Instruccion instruccion : this.instrucciones) {
            resultado += instruccion.generarAST(arbol, nodoInstrucciones);
        }

        return resultado;
    }
}
