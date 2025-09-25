package instrucciones;

import abstracto.Instruccion;
import simbolos.*;
import excepciones.Errores;

import java.util.LinkedList;

public class DeclaracionLista extends Instruccion {
    private String id;
    private Tipo tipo;

    public DeclaracionLista(String id, Tipo tipo, int linea, int columna) {
        super(new Tipo(tipoDato.VOID), linea, columna);
        this.id = id;
        this.tipo = tipo;
    }

    @Override
    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        if (tabla.get(id) != null) {
            return new Errores("SEMANTICO", "Ya existe una lista con el nombre: " + id, linea, col);
        }
        LinkedList<Object> lista = new LinkedList<>();
        lista.add(tipo.getValorPorDefecto());
        System.out.println("Lista: " + lista);
        tabla.setVariable(new Simbolo(id, new Tipo(tipo.getTipo()), tipo.getTipo(), tabla.getNombre(), lista, this.linea, this.col, false));
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        // DECLARACION ::= LET ID:a DOSPUNTOS LIST SMENOR TIPO:b SMAYOR FINCADENA
        String nodoDeclaracionLista = "n" + arbol.getContador();
        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();
        String nodoList = "n" + arbol.getContador();
        String nodoTipo = "n" + arbol.getContador();
        String nodoTipo2 = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoDeclaracionLista + "[label=\"DECLARACION_LISTA\"];\n";
        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\"" + this.id + "\"];\n";
        resultado += nodoList + "[label=\"LIST\"];\n";
        resultado += nodoTipo + "[label=\"TIPO\"];\n";
        resultado += nodoTipo2 + "[label=\"" + this.tipo.getTipoOperador() + "\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoDeclaracionLista + ";\n";
        resultado += nodoDeclaracionLista + "->" + nodoId + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";
        resultado += nodoDeclaracionLista + "->" + nodoList + ";\n";
        resultado += nodoDeclaracionLista + "->" + nodoTipo + ";\n";
        resultado += nodoTipo + "->" + nodoTipo2 + ";\n";
        resultado += nodoDeclaracionLista + "->" + nodoPuntoComa + ";\n";


        return resultado;
    }
}