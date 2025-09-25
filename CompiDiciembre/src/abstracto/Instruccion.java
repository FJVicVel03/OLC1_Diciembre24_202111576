package abstracto;

import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;

public abstract class Instruccion {
    public Tipo tipo;
    public int linea;
    public int col;
    public Instruccion(Tipo tipo, int linea, int col) {
        this.tipo = tipo;
        this.linea = linea;
        this.col = col;
    }
    public abstract Object interpretar(Arbol arbol, tablaSimbolos tabla);
    public abstract String generarAST(Arbol arbol, String str);
}