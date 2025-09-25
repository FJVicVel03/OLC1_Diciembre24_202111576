package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Simbolo;
import simbolos.Tipo;
import simbolos.tablaSimbolos;

import javax.print.DocFlavor;

import static excepciones.Errores.errorList;

public class Declaracion extends Instruccion {
    private String id;
    private Tipo tipo;
    private Instruccion valor;
    private boolean esConstante;

    public Declaracion(String id, Tipo tipo, Instruccion valor, boolean esConstante, int linea, int col) {
        super(tipo,linea,col);
        this.id = id;
        this.tipo = tipo;
        this.valor = valor;
        this.esConstante = esConstante;
    }
    public Object interpretar(Arbol arbol, tablaSimbolos tabla){
        Object valorInterpretado = null;
        if(valor != null){
            valorInterpretado = valor.interpretar(arbol, tabla);
            if(valorInterpretado instanceof Errores){
                return valorInterpretado;
            }
            if(!tipo.esCompatible(valorInterpretado)){
                System.out.println(valor.interpretar(arbol, tabla));
                return errorList.add(new Errores("SEMANTICO","El valor asignado a la variable "+id+" no es compatible con el tipo de dato "+tipo.getTipo(), this.linea, this.col));
            }
        } else {
            valorInterpretado = tipo.getValorPorDefecto();
        }
        //    public Simbolo(String id, Tipo tipo, tipoDato tipoDato, String entorno, Object valor, int linea, int columna, boolean constante) {
        Simbolo simbolo = new Simbolo(id, tipo, tipo.getTipo(), tabla.getNombre(), valorInterpretado, this.linea, this.col, esConstante);
        System.out.println("Declaracion: " + simbolo.getTipo().getTipo() + " " + simbolo.getId() + " " + simbolo.getValor());
        boolean creacion = tabla.setVariable(simbolo);
        if(!creacion){
            return errorList.add(new Errores("SEMANTICO","La variable "+id+" ya ha sido declarada", this.linea, this.col));
        }
        return null;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        //formas de declarar
        // DECLARACION ::= LET ID:a DOSPUNTOS TIPO:b IGUAL EXPRESION:c FINCADENA
        // DECLARACION ::= LET ID:a DOSPUNTOS TIPO:b FINCADENA
        // DECLARACION ::= CONST ID:a DOSPUNTOS TIPO:b IGUAL EXPRESION:c FINCADENA
        // DECLARACION ::= CONST ID:a DOSPUNTOS TIPO:b FINCADENA
        String nodoDeclaracion = "n" + arbol.getContador();
        String nodoTipos = "n" + arbol.getContador();
        String nodoTipos2 = "n" + arbol.getContador() ;

        String nodoId = "n" + arbol.getContador();
        String nodoId2 = "n" + arbol.getContador();

        String nodoIgual = "n" + arbol.getContador();
        String nodoExpresion = "n" + arbol.getContador();
        String nodoPuntoComa = "n" + arbol.getContador();

        String resultado = "";
        resultado += nodoDeclaracion + "[label=\"DECLARACION\"];\n";
        resultado += nodoTipos + "[label=\"TIPOS\"];\n";
        resultado += nodoTipos2 + "[label=\""+this.tipo.getTipoOperador()+"\"];\n";

        resultado += nodoId + "[label=\"ID\"];\n";
        resultado += nodoId2 + "[label=\""+this.id+"\"];\n";

        resultado += nodoIgual + "[label=\"=\"];\n";
        resultado += nodoExpresion + "[label=\"EXPRESION\"];\n";
        resultado += nodoPuntoComa + "[label=\";\"];\n";

        resultado += str + "->" + nodoDeclaracion + ";\n";
        resultado += nodoDeclaracion + "->" + nodoTipos + ";\n";
        resultado += nodoDeclaracion + "->" + nodoId + ";\n";
        resultado += nodoDeclaracion + "->" + nodoIgual + ";\n";
        resultado += nodoDeclaracion + "->" + nodoExpresion+ ";\n";
        resultado += nodoDeclaracion + "->" + nodoPuntoComa + ";\n";

        resultado += nodoTipos + "->" + nodoTipos2 + ";\n";
        resultado += nodoId + "->" + nodoId2 + ";\n";

        resultado += this.valor.generarAST(arbol, nodoExpresion);


        return resultado;
    }

}
