package expresiones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import static excepciones.Errores.errorList;

public class Aritmeticas extends Instruccion {
    private Instruccion operando1;
    private Instruccion operando2;
    private OperadoresAritmeticos operacion;
    private Instruccion operandoUnico;
    //negacion
    public Aritmeticas(Instruccion operandoUnico, OperadoresAritmeticos operacion, int linea, int col) {
        super(new Tipo(tipoDato.ENTERO), linea, col);
        this.operacion = operacion;
        this.operandoUnico = operandoUnico;
    }
    //cualquier operacion menos negacion
    public Aritmeticas(Instruccion operando1, Instruccion operando2, OperadoresAritmeticos operacion, int linea, int col) {
        super(new Tipo(tipoDato.ENTERO), linea, col);
        this.operando1 = operando1;
        this.operando2 = operando2;
        this.operacion = operacion;
    }

    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        Object opIzq = null, opDer = null, Unico = null;
        if (this.operandoUnico != null) {
            Unico = this.operandoUnico.interpretar(arbol, tabla);
            if (Unico instanceof Errores) {
                errorList.add((Errores) Unico);
                return Unico;
            }
        } else {
            opIzq = this.operando1.interpretar(arbol, tabla);
            if (opIzq instanceof Errores) {
                errorList.add((Errores) opIzq);
                return opIzq;
            }
            opDer = this.operando2.interpretar(arbol, tabla);
            if (opDer instanceof Errores) {
                errorList.add((Errores) opDer);
                return opDer;
            }
        }
        return switch (operacion) {
            case SUMA -> this.suma(opIzq, opDer);
            case RESTA -> this.resta(opIzq, opDer);
            case MULTIPLICACION -> this.multiplicacion(opIzq, opDer);
            case DIVISION -> this.division(opIzq, opDer);
            case MODULO -> this.modulo(opIzq, opDer);
            case POTENCIA -> this.potencia(opIzq, opDer);
            case RAIZ -> this.raiz(opIzq, opDer);
            case NEGACION -> this.negacion(Unico);
            default -> {
                Errores error = new Errores("SEMANTICO", "Operador invalido", this.linea, this.col);
                errorList.add(error);
                yield error;
            }
        };
    }




    public Object suma(Object op1, Object op2) {
        var tipo1 = this.operando1.tipo.getTipo();
        var tipo2 = this.operando2.tipo.getTipo();
        System.out.println("valor y tipo de op1 "+ op1 + tipo1);
        System.out.println("valor y tipo de op2 "+ op2 + tipo2);
        switch (tipo1) {
            case tipoDato.ENTERO -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        System.out.println("suma de enteros" + (int) op1 + (int) op2);
                        return (int) op1 + (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (int) op1 + (double) op2;
                    }
                    case tipoDato.CADENA -> {
                        this.tipo.setTipo(tipoDato.CADENA);
                        return op1.toString() + op2.toString();
                    }
                    case tipoDato.BOOLEANO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        if(op2.toString() == "true") {
                            return (int) op1 + 1;
                        }
                        return op1;

                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        //al ser un caracter por ejemplo a = 97 en ascii
                        return (int) op1 + op2.toString().charAt(0);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Suma erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.DECIMAL -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 + (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 + (double) op2;
                    }
                    case tipoDato.BOOLEANO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        if(op2.toString() == "true") {
                            return (double) op1 + 1;
                        }
                        return op1;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 + op2.toString().charAt(0);
                    }
                    case tipoDato.CADENA -> {
                        this.tipo.setTipo(tipoDato.CADENA);
                        return op1.toString() + op2.toString();
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Suma erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.BOOLEANO -> {
                switch (tipo2){
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        if(op1.toString() == "true") {
                            return 1 + (int) op2;
                        }
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        if(op1.toString() == "true") {
                            return 1 + (double) op2;
                        }
                    }
                    case tipoDato.CADENA -> {
                        this.tipo.setTipo(tipoDato.CADENA);
                        return op1.toString() + op2.toString();
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Suma erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.CARACTERES -> {
                switch (tipo2){
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return op1.toString().charAt(0) + (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return op1.toString().charAt(0) + (double) op2;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.CADENA);
                        return op1.toString() + op2.toString();
                    }
                    case tipoDato.CADENA -> {
                        this.tipo.setTipo(tipoDato.CADENA);
                        return op1.toString() + op2.toString();
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Suma erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }

            case tipoDato.VOID -> {
                switch (tipo2){
                    case tipoDato.ENTERO, tipoDato.VOID -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 + (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 + (double) op2;
                    }
                    case tipoDato.CADENA -> {
                        this.tipo.setTipo(tipoDato.CADENA);
                        return op1.toString() + op2.toString();
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Suma erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }

            case tipoDato.CADENA -> {
                this.tipo.setTipo(tipoDato.CADENA);
                return op1.toString() + op2.toString();
            }
            default -> {
                Errores error = new Errores("SEMANTICO", "Suma erronea", this.linea, this.col);
                errorList.add(error);
                return error;
            }
        }
        return op1;
    }

    public Object resta(Object op1, Object op2) {
        var tipo1 = this.operando1.tipo.getTipo();
        var tipo2 = this.operando2.tipo.getTipo();
        switch (tipo1) {
            case tipoDato.ENTERO -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 - (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (int) op1 - (double) op2;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 - op2.toString().charAt(0);
                    }
                    default -> {
                        //agregar el error a la lista de errores (errorList)
                        Errores error = new Errores("SEMANTICO", "Resta erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;

                    }
                }
            }
            case tipoDato.DECIMAL -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 - (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 - (double) op2;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 - op2.toString().charAt(0);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Resta erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.CARACTERES -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return op1.toString().charAt(0) - (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return op1.toString().charAt(0) - (double) op2;
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Resta erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.VOID -> {
                switch (tipo2){
                    case tipoDato.ENTERO, tipoDato.VOID -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 - (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 - (double) op2;
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Resta erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            default -> {
                Errores error = new Errores("SEMANTICO", "Resta erronea", this.linea, this.col);
                errorList.add(error);
                return error;
            }
        }
    }

    public Object multiplicacion (Object op1, Object op2){
        var tipo1 = this.operando1.tipo.getTipo();
        var tipo2 = this.operando2.tipo.getTipo();
        switch (tipo1) {
            case tipoDato.ENTERO -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 * (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (int) op1 * (double) op2;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 * op2.toString().charAt(0);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Multiplicacion erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.DECIMAL -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 * (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 * (double) op2;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 * op2.toString().charAt(0);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Multiplicacion erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.CARACTERES -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return op1.toString().charAt(0) * (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return op1.toString().charAt(0) * (double) op2;
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Multiplicacion erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }

            case tipoDato.VOID -> {
                switch (tipo2){
                    case tipoDato.ENTERO, tipoDato.VOID -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 * (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 * (double) op2;
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Multiplicacion erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            default -> {
                Errores error = new Errores("SEMANTICO", "Multiplicacion erronea", this.linea, this.col);
                errorList.add(error);
                return error;
            }
        }
    }

    public Object division (Object op1, Object op2){
        var tipo1 = this.operando1.tipo.getTipo();
        var tipo2 = this.operando2.tipo.getTipo();
        switch (tipo1) {
            case tipoDato.ENTERO -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double)(int) op1 / (double) (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double)(int) op1 / (double) op2;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double)(int) op1 / (double) op2.toString().charAt(0);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Division erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.DECIMAL -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 / (double) (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 / (double) op2;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 / (double)op2.toString().charAt(0);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Division erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.CARACTERES -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return op1.toString().charAt(0) / (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return op1.toString().charAt(0) / (double) op2;
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Division erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
    }
            case tipoDato.VOID -> {
                switch (tipo2){
                    case tipoDato.ENTERO, tipoDato.VOID -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) (int) op1 / (double) (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 / (double) op2;
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Division erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
    default -> {
        Errores error = new Errores("SEMANTICO", "Division erronea", this.linea, this.col);
        errorList.add(error);
        return error;
    }
}
    }

    public Object negacion(Object op1) {
        var opU = this.operandoUnico.tipo.getTipo();
        switch (opU) {
            case tipoDato.ENTERO -> {
                this.tipo.setTipo(tipoDato.ENTERO);
                return (int) op1 * -1;
            }
            case tipoDato.DECIMAL -> {
                this.tipo.setTipo(tipoDato.DECIMAL);
                return (double) op1 * -1;
            }
            case tipoDato.VOID -> {
                this.tipo.setTipo(tipoDato.ENTERO);
                return (int) op1 * -1;
            }

            default -> {
                Errores error = new Errores("SEMANTICO", "Negacion erronea", this.linea, this.col);
                errorList.add(error);
                return error;
            }
        }
    }

    private Object modulo(Object op1, Object op2) {
        var tipo1 = this.operando1.tipo.getTipo();
        var tipo2 = this.operando2.tipo.getTipo();
        switch (tipo1) {
            case tipoDato.ENTERO -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 % (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (int) op1 % (double) op2;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 % op2.toString().charAt(0);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Negacion erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.DECIMAL -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 % (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 % (double) op2;
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 % op2.toString().charAt(0);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Negacion erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.CARACTERES -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return op1.toString().charAt(0) % (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return op1.toString().charAt(0) % (double) op2;
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Negacion erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.VOID -> {
                switch(tipo2){
                    case tipoDato.ENTERO, tipoDato.VOID -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int) op1 % (int) op2;
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return (double) op1 % (double) op2;
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Negacion erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            default -> {
                Errores error = new Errores("SEMANTICO", "Negacion erronea", this.linea, this.col);
                errorList.add(error);
                return error;
    }
}
    }

    private Object potencia (Object op1, Object op2){
        var tipo1 = this.operando1.tipo.getTipo();
        var tipo2 = this.operando2.tipo.getTipo();
        switch (tipo1) {
            case tipoDato.ENTERO -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int)Math.pow((int) op1, (int) op2);
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((int) op1, (double) op2);
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return Math.pow((int) op1, op2.toString().charAt(0));
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Potencia erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.DECIMAL -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((double) op1, (int) op2);
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((double) op1, (double) op2);
                    }
                    case tipoDato.CARACTERES -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((double) op1, op2.toString().charAt(0));
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Potencia erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.CARACTERES -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return Math.pow(op1.toString().charAt(0), (int) op2);
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow(op1.toString().charAt(0), (double) op2);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Potencia erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;

                    }
                }
            }

            case tipoDato.VOID -> {
                switch (tipo2){
                    case tipoDato.ENTERO, tipoDato.VOID -> {
                        this.tipo.setTipo(tipoDato.ENTERO);
                        return (int)Math.pow((int) op1, (int) op2);
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((double) op1, (double) op2);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Potencia erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            default -> {
                Errores error = new Errores("SEMANTICO", "Potencia erronea", this.linea, this.col);
                errorList.add(error);
                return error;
            }
        }
    }

    private Object raiz (Object op1, Object op2) {
        var tipo1 = this.operando1.tipo.getTipo();
        var tipo2 = this.operando2.tipo.getTipo();
        switch (tipo1) {
            case tipoDato.ENTERO -> {
                switch (tipo2) {
                    case tipoDato.ENTERO, tipoDato.VOID -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((int) op1, (double) 1 / (int) op2);
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((int) op1, 1 / (double) op2);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Raiz erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.DECIMAL -> {
                switch (tipo2) {
                    case tipoDato.ENTERO -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((double) op1, (double) 1 / (int) op2);
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((double) op1, 1 / (double) op2);
                    }

                    default -> {
                        Errores error = new Errores("SEMANTICO", "Raiz erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
            case tipoDato.VOID -> {
                switch (tipo2){
                    case tipoDato.ENTERO , tipoDato.VOID-> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((int) op1, (double) 1 / (int) op2);
                    }
                    case tipoDato.DECIMAL -> {
                        this.tipo.setTipo(tipoDato.DECIMAL);
                        return Math.pow((double) op1, 1 / (double) op2);
                    }
                    default -> {
                        Errores error = new Errores("SEMANTICO", "Raiz erronea", this.linea, this.col);
                        errorList.add(error);
                        return error;
                    }
                }
            }
        }
        Errores error = new Errores("SEMANTICO", "Raiz erronea", this.linea, this.col);
        errorList.add(error);
        return error;
    }
    @Override
    public String generarAST(Arbol arbol, String str) {

        //EXPRESION :: = EXPRESION:a MAS EXPRESION:b
        String nodoE0 = "n" + arbol.getContador();
        String nodoE1 = "n" + arbol.getContador();
        String nodoOperador = "n" + arbol.getContador();
        String nodoE2 = "n" + arbol.getContador();

        String resultado = "";
        //generamos nodos
        resultado += nodoE0 + "[label=\"EXPRESION\"];\n";
        resultado += nodoE1 + "[label=\"EXPRESION\"];\n";
        resultado += nodoOperador + "[label=\"" + this.operacion + "\"];\n";
        resultado += nodoE2 + "[label=\"EXPRESION\"];\n";
        //union de nodos
        resultado += nodoE0 + " -> " + nodoE1 + ";\n";
        resultado += nodoE0 + " -> " + nodoOperador + ";\n";
        resultado += nodoE0 + " -> " + nodoE2 + ";\n";

        //E1 PRODUCE
        resultado += this.operando1.generarAST(arbol, nodoE1);

        //E2 PRODUCE
        resultado += this.operando2.generarAST(arbol, nodoE2);

        //anterior
        resultado += str + " -> " + nodoE0 + ";\n";
        return resultado;
    }
    }

