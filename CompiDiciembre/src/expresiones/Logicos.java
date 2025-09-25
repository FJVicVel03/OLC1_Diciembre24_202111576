package expresiones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import static excepciones.Errores.errorList;

public class Logicos extends Instruccion {
    private Instruccion cond1;
    private Instruccion cond2;
    private Instruccion condUnica;
    private OperadoresLogicos operador;

    public Logicos(Instruccion cond1, Instruccion cond2, OperadoresLogicos operador, int linea, int columna) {
        super(new Tipo(tipoDato.BOOLEANO), linea, columna);
        this.cond1 = cond1;
        this.cond2 = cond2;
        this.operador = operador;
    }
    //constructor para una sola condicion
    public Logicos(Instruccion condUnica, OperadoresLogicos operador, int linea, int columna) {
        super(new Tipo(tipoDato.BOOLEANO), linea, columna);
        this.condUnica = condUnica;
        this.operador = operador;
    }

    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        Object condIzq = null, condDer = null, condUnica = null;
        if (this.condUnica != null) {
            condUnica = this.condUnica.interpretar(arbol, tabla);
            if (condUnica instanceof Errores) {
                errorList.add((Errores) condUnica);
                return condUnica;
            }
        } else {
            condIzq = this.cond1.interpretar(arbol, tabla);
            if (condIzq instanceof Errores) {
                errorList.add((Errores) condIzq);
                return condIzq;
            }
            condDer = this.cond2.interpretar(arbol, tabla);
            if (condDer instanceof Errores) {
                errorList.add((Errores) condDer);
                return condDer;
            }
        }
        return switch (operador) {
            case AND -> this.and(condIzq, condDer);
            case OR -> this.or(condIzq, condDer);
            case NOT -> this.not(condUnica);
            default -> {
                Errores error = new Errores("SEMANTICO", "Operación lógica no válida", this.linea, this.col);
                errorList.add(error);
                yield error;
            }
        };
    }

    public Object and(Object condIzq, Object condDer){
        if (condIzq instanceof Boolean && condDer instanceof Boolean) {
            return (Boolean)condIzq && (Boolean)condDer;
        }
        Errores error = new Errores("SEMANTICO", "Operación lógica no válida", this.linea, this.col);
        errorList.add(error);
        return error;
    }
    public Object or(Object condIzq, Object condDer){
        if (condIzq instanceof Boolean && condDer instanceof Boolean) {
            return (Boolean)condIzq || (Boolean)condDer;
        }
        Errores error = new Errores("SEMANTICO", "Operación lógica no válida", this.linea, this.col);
        errorList.add(error);
        return error;
    }
    public Object not(Object cond){
        if (cond instanceof Boolean) {
            return !(Boolean)cond;
        }
        Errores error = new Errores("SEMANTICO", "Operación lógica no válida", this.linea, this.col);
        errorList.add(error);
        return error;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        return "";
    }
}
