package simbolos;

import abstracto.Instruccion;
import excepciones.Errores;
import instrucciones.Metodo;

import java.util.LinkedList;

public class Arbol {
    private LinkedList<Instruccion> instrucciones;
    private String consola;
    private LinkedList<Errores> errores;
    private tablaSimbolos tablaGlobal;
    private LinkedList<Instruccion> funciones;
    private int contador;
    //después se añade una tabla de simbolos global

    public Arbol(LinkedList<Instruccion> instrucciones) {
        this.instrucciones = instrucciones;
        this.consola="";
        this.errores = new LinkedList<>();
        this.funciones = new LinkedList<>();
    }

    public void Print(String valor){
        this.consola+=valor+"\n";
    }
    //getters y setters de linkedlist instrucciones
    public LinkedList<Instruccion> getInstrucciones() {

        return instrucciones;
    }
    public void setInstrucciones(LinkedList<Instruccion> instrucciones) {
        this.instrucciones = instrucciones;
    }
    public String getConsola() {
        return consola;
    }
    public void setConsola(String consola) {
        this.consola = consola;
    }

    public LinkedList<Errores> getErrores() {
        return errores;
    }
    public void addErrores(Errores error) {
        this.errores.add(error);
    }

    public LinkedList<Instruccion> getFunciones(){
        return funciones;
    }
    public void setFunciones(LinkedList<Instruccion> funciones){
        this.funciones = funciones;
    }
    public void addFunciones(Instruccion funcion){
        this.funciones.add(funcion);
    }
    public Instruccion getFuncion(String id){
        for(var i: this.funciones){
            if (i instanceof Metodo metodo){
                if(metodo.id.equalsIgnoreCase(id)){
                    return i;
                }
            }
        }
        return null;
    }
    public tablaSimbolos getTablaGlobal() {
        return tablaGlobal;
    }
    public void setTablaGlobal(tablaSimbolos tablaGlobal) {
        this.tablaGlobal = tablaGlobal;
    }


    public int getContador() {
        this.contador++;
        return contador;
    }
}
