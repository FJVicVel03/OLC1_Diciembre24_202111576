package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.LinkedList;

import static excepciones.Errores.errorList;

public class Match extends Instruccion {
    private Instruccion condicion;
    private LinkedList<Case> casos;
    private LinkedList<Instruccion> condicionDefault;

    public Match(Instruccion condicion, LinkedList<Case> casos, LinkedList<Instruccion> condicionDefault, int linea, int columna){
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.condicion = condicion;
        this.casos = casos;
        this.condicionDefault = condicionDefault;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla){
        var valorCondicion = this.condicion.interpretar(arbol, tabla);
        if(valorCondicion instanceof Errores){
            errorList.add((Errores) valorCondicion);
            return valorCondicion;
        }
        var MatchEntorno = new tablaSimbolos(tabla, tabla.getNombre() + " MATCH ");
        for(var caso : this.casos){
            var valorCaso = caso.interpretar(arbol, tabla);
            if(valorCaso instanceof Errores){
                errorList.add((Errores) valorCaso);
                return valorCaso;
            }
            if(valorCondicion.equals(valorCaso)){
                return BlockInstruccion(caso.getInstrucciones(), arbol, MatchEntorno);
            }
        }
        if(this.condicionDefault != null){
            return BlockInstruccion(this.condicionDefault, arbol, MatchEntorno);
        }
        return null;
    }
    public Object BlockInstruccion(LinkedList<Instruccion> instrucciones, Arbol arbol, tablaSimbolos tabla){
        for(var instruccion : instrucciones){
            var result = instruccion.interpretar(arbol, tabla);
            if(result instanceof Errores){
                errorList.add((Errores) result);
                return result;
            }
        }
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // SMATCH ::= MATCH EXPRESION:a LLAVE1 LISTA_CASOS:b LLAVE2 {: RESULT = new Match(a, b, null, aleft, aright); :}
        //          | MATCH EXPRESION:a LLAVE1 LISTA_CASOS:b DEFAULT FDERECHA LLAVE1 INSTRUCCIONES:c LLAVE2 LLAVE2 {: RESULT = new Match(a, b, c, aleft, aright); :}
        String nodoMatch = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoLlave1 = "n" + arbol.getContador();
        String nodoLlave2 = "n" + arbol.getContador();
        String nodoListaCasos = "n" + arbol.getContador();
        String nodoDefault = "n" + arbol.getContador();
        String nodoFlecha = "n" + arbol.getContador();
        String nodoLlaveDefault1 = "n" + arbol.getContador();
        String nodoLlaveDefault2 = "n" + arbol.getContador();
        String nodoInstruccionesDefault = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoMatch + "[label=\"MATCH\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoLlave1 + "[label=\"{\"];\n";
        resultado += nodoLlave2 + "[label=\"}\"];\n";
        resultado += nodoListaCasos + "[label=\"LISTA_CASOS\"];\n";

        resultado += str + "->" + nodoMatch + ";\n";
        resultado += nodoMatch + "->" + nodoExpresion + ";\n";
        resultado += nodoMatch + "->" + nodoLlave1 + ";\n";
        resultado += nodoMatch + "->" + nodoListaCasos + ";\n";
        resultado += nodoMatch + "->" + nodoLlave2 + ";\n";

        resultado += this.condicion.generarAST(arbol, nodoExpresion);
        for (Instruccion caso : this.casos) {
            resultado += caso.generarAST(arbol, nodoListaCasos);
        }

        if (this.condicionDefault != null) {
            resultado += nodoMatch + "->" + nodoDefault + ";\n";
            resultado += nodoDefault + "[label=\"DEFAULT\"];\n";
            resultado += nodoDefault + "->" + nodoFlecha + ";\n";
            resultado += nodoDefault + "->" + nodoLlaveDefault1 + ";\n";
            resultado += nodoDefault + "->" + nodoInstruccionesDefault + ";\n";
            resultado += nodoDefault + "->" + nodoLlaveDefault2 + ";\n";
            resultado += nodoFlecha + "[label=\"->\"];\n";
            resultado += nodoLlaveDefault1 + "[label=\"{\"];\n";
            resultado += nodoLlaveDefault2 + "[label=\"}\"];\n";
            resultado += nodoInstruccionesDefault + "[label=\"INSTRUCCIONES\"];\n";

            for (Instruccion instruccion : this.condicionDefault) {
                resultado += instruccion.generarAST(arbol, nodoInstruccionesDefault);
            }
        }

        return resultado;
    }
}