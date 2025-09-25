package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.*;

import static excepciones.Errores.errorList;

public class AccesoVariable extends Instruccion {
    private String id;

    public AccesoVariable(String id, int linea, int col) {
        super(new Tipo(tipoDato.VOID), linea, col);
        this.id = id;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        var valor = tabla.get(this.id);
        if (valor == null) {
            return errorList.add(new Errores("SEMANTICO", "Variable no existente", this.linea, this.col));
        }
        this.tipo.setTipo(valor.getTipo().getTipo());
        return valor.getValor(); // Retornar el valor de la variable
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // EXPRESION ::= ID:a
        String nodoAccesoVariable = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoAccesoVariable + "[label=\"ACCESO_VARIABLE\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.id + "\"];\n";

        resultado += str + "->" + nodoAccesoVariable + ";\n";
        resultado += nodoAccesoVariable + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";

        return resultado;
    }
}
