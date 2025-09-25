package expresiones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolos.Arbol;
import simbolos.Tipo;
import simbolos.tablaSimbolos;
import simbolos.tipoDato;

import java.util.Objects;

import static excepciones.Errores.errorList;

public class Relacionales extends Instruccion {
    private Instruccion cond1;
    private Instruccion cond2;
    private OperadoresRelacionales relacional;
    public Relacionales(Instruccion cond1, Instruccion cond2, OperadoresRelacionales relacional, int linea, int col) {
        super(new Tipo(tipoDato.BOOLEANO), linea, col);
        this.cond1 = cond1;
        this.cond2 = cond2;
        this.relacional = relacional;
    }

    public Object interpretar(Arbol arbol, tablaSimbolos tabla) {
        var condIzq = this.cond1.interpretar(arbol, tabla);
        if (condIzq instanceof Errores) {
            errorList.add((Errores) condIzq);
            return condIzq;
        }
        var condDer = this.cond2.interpretar(arbol, tabla);
        if (condDer instanceof Errores) {
            errorList.add((Errores) condDer);
            return condDer;
        }
        return switch (relacional) {
            case EQUALS ->
                    this.equals(condIzq, condDer);
            case DIFERENTE ->
                    this.diferente(condIzq, condDer);
            case MAYORIGUAL ->
                    this.mayorigual(condIzq, condDer);
            case MENORIGUAL ->
                    this.menorigual(condIzq, condDer);
            case MENOR ->
                    this.menor(condIzq, condDer);
            case MAYOR ->
                    this.mayor(condIzq, condDer);
            default ->{
                Errores error = new Errores("SEMANTICO", "Operación relacional no válida", this.linea, this.col);
                errorList.add(error);
                yield error;
            }

        };
    }
    public Object equals(Object comp1, Object comp2) {
        var comparando1 = this.cond1.tipo.getTipo();
        var comparando2 = this.cond2.tipo.getTipo();

        return switch (comparando1) {
            case tipoDato.ENTERO ->
                    switch (comparando2) {
                        case tipoDato.ENTERO ->
                                (int) comp1 == (int) comp2;
                        case tipoDato.DECIMAL ->
                                (int) comp1 == (double) comp2;
                        case tipoDato.CARACTERES ->
                                (int) comp1 == comp2.toString().charAt(0);
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.DECIMAL ->
                    switch (comparando2) {
                        case tipoDato.ENTERO ->
                                (double) comp1 == (int) comp2;
                        case tipoDato.DECIMAL ->
                                (double) comp1 == (double) comp2;
                        case tipoDato.CARACTERES ->
                                (double) comp1 == comp2.toString().charAt(0);
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.BOOLEANO -> {
                if (comparando2 == tipoDato.BOOLEANO) {
                    yield (boolean) comp1 == (boolean) comp2;
                }
                yield errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            }
            case tipoDato.CARACTERES ->
                    switch (comparando2){
                        case tipoDato.ENTERO ->
                                comp1.toString().charAt(0) == (int) comp2;
                        case tipoDato.DECIMAL ->
                                comp1.toString().charAt(0) == (double) comp2;
                        case tipoDato.CARACTERES ->
                                comp1.toString().charAt(0) == comp2.toString().charAt(0);
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.CADENA ->
                    switch (comparando2){
                        case tipoDato.CADENA ->
                                comp1.toString().equals(comp2.toString());
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };

            case tipoDato.VOID ->
                switch (comparando2){
                    case tipoDato.ENTERO, tipoDato.VOID -> (int)comp1 == (int) comp2;
                    case tipoDato.DECIMAL -> (double) comp1 == (double) comp2;
                    case tipoDato.CARACTERES -> comp1.toString().charAt(0) == comp2.toString().charAt(0);
                    default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                };

            default ->
                    errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
        };
    }

    //Diferente de !=
    public Object diferente (Object comp1, Object comp2){
        var comparando1 = this.cond1.tipo.getTipo();
        var comparando2 = this.cond2.tipo.getTipo();

        return switch (comparando1) {
            case tipoDato.ENTERO ->
                    switch (comparando2) {
                        case tipoDato.ENTERO ->
                                (int) comp1 != (int) comp2;
                        case tipoDato.DECIMAL ->
                                (int) comp1 != (double) comp2;
                        case tipoDato.CARACTERES ->
                                (int) comp1 != comp2.toString().charAt(0);
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.DECIMAL ->
                    switch (comparando2) {
                        case tipoDato.ENTERO ->
                                (double) comp1 != (int) comp2;
                        case tipoDato.DECIMAL ->
                                (double) comp1 != (double) comp2;
                        case tipoDato.CARACTERES ->
                                (double) comp1 != comp2.toString().charAt(0);
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.BOOLEANO -> {
                if (comparando2 == tipoDato.BOOLEANO) {
                    yield (boolean) comp1 != (boolean) comp2;
                }
                yield errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            }
            case tipoDato.CARACTERES ->
                    switch (comparando2){
                        case tipoDato.ENTERO ->
                                comp1.toString().charAt(0) != (int) comp2;
                        case tipoDato.DECIMAL ->
                                comp1.toString().charAt(0) != (double) comp2;
                        case tipoDato.CARACTERES ->
                                comp1.toString().charAt(0) != comp2.toString().charAt(0);
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.CADENA ->
                    switch (comparando2){
                        case tipoDato.CADENA -> !Objects.equals(comp1.toString(), comp2.toString());
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.VOID -> switch (comparando2){
                case tipoDato.ENTERO, tipoDato.VOID -> (int)comp1 != (int) comp2;
                case tipoDato.DECIMAL -> (double) comp1 != (double) comp2;
                case tipoDato.CARACTERES -> comp1.toString().charAt(0) != comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };

            default ->
                    errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
        };

    }

    //Mayor Igual >=
    public Object mayorigual (Object comp1, Object comp2){
        var comparando1 = this.cond1.tipo.getTipo();
        var comparando2 = this.cond2.tipo.getTipo();

        return switch (comparando1) {
            case tipoDato.ENTERO ->
                    switch (comparando2) {
                        case tipoDato.ENTERO ->
                                (int) comp1 >= (int) comp2;
                        case tipoDato.DECIMAL ->
                                (int) comp1 >= (double) comp2;
                        case tipoDato.CARACTERES ->
                                (int) comp1 >= comp2.toString().charAt(0);
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.DECIMAL ->
                    switch (comparando2) {
                        case tipoDato.ENTERO ->
                                (double) comp1 >= (int) comp2;
                        case tipoDato.DECIMAL ->
                                (double) comp1 >= (double) comp2;
                        case tipoDato.CARACTERES ->
                                (double) comp1 >= comp2.toString().charAt(0);
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.BOOLEANO ->
                switch (comparando2) {
                    case tipoDato.BOOLEANO -> {
                        int aux1, aux2;
                        if(comp1.toString() == "true"){
                             aux1 = 1;
                        }else { aux1 = 0;}
                        if(comp2.toString() == "true"){
                             aux2 = 1;
                        }else { aux2 = 0;}
                        yield aux1 >= aux2;
                    }

                    default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                };
            case tipoDato.CARACTERES ->
                    switch (comparando2){
                        case tipoDato.ENTERO ->
                                comp1.toString().charAt(0) >= (int) comp2;
                        case tipoDato.DECIMAL ->
                                comp1.toString().charAt(0) >= (double) comp2;
                        case tipoDato.CARACTERES ->
                                comp1.toString().charAt(0) >= comp2.toString().charAt(0);
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.CADENA ->
                    switch (comparando2){
                        case tipoDato.CADENA -> comp1.toString().compareTo(comp2.toString()) >= 0;
                        default ->
                                errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
                    };
            case tipoDato.VOID -> switch (comparando2){
                case tipoDato.ENTERO, tipoDato.VOID -> (int) comp1>= (int) comp2;
                case tipoDato.DECIMAL -> (double) comp1 >= (double) comp2;
                case tipoDato.CARACTERES -> comp1.toString().charAt(0) >= comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };

            default ->
                    errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
        };

    }

    public Object menorigual (Object comp1, Object comp2) {
        var comparando1 = this.cond1.tipo.getTipo();
        var comparando2 = this.cond2.tipo.getTipo();

        return switch (comparando1) {
            case tipoDato.ENTERO -> switch (comparando2) {
                case tipoDato.ENTERO -> (int) comp1 <= (int) comp2;
                case tipoDato.DECIMAL -> (int) comp1 <= (double) comp2;
                case tipoDato.CARACTERES -> (int) comp1 <= comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.DECIMAL -> switch (comparando2) {
                case tipoDato.ENTERO -> (double) comp1 <= (int) comp2;
                case tipoDato.DECIMAL -> (double) comp1 <= (double) comp2;
                case tipoDato.CARACTERES -> (double) comp1 <= comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.BOOLEANO -> switch (comparando2) {
                case tipoDato.BOOLEANO -> {
                    int aux1, aux2;
                    if (comp1.toString() == "true") {
                        aux1 = 1;
                    } else {
                        aux1 = 0;
                    }
                    if (comp2.toString() == "true") {
                        aux2 = 1;
                    } else {
                        aux2 = 0;
                    }
                    yield aux1 <= aux2;
                }

                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.CARACTERES -> switch (comparando2) {
                case tipoDato.ENTERO, tipoDato.VOID -> comp1.toString().charAt(0) <= (int) comp2;
                case tipoDato.DECIMAL -> comp1.toString().charAt(0) <= (double) comp2;
                case tipoDato.CARACTERES -> comp1.toString().charAt(0) <= comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.CADENA -> switch (comparando2) {
                case tipoDato.CADENA -> comp1.toString().compareTo(comp2.toString()) <= 0;
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.VOID -> switch (comparando2){
                case tipoDato.ENTERO, tipoDato.VOID -> (int) comp1 <= (int) comp2;
                case tipoDato.DECIMAL -> (double) comp1 <= (double) comp2;
                case tipoDato.CARACTERES -> comp1.toString().charAt(0) <= comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };

            default -> new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col);
        };
    }

    public Object menor (Object comp1, Object comp2){
        var comparando1 = this.cond1.tipo.getTipo();
        var comparando2 = this.cond2.tipo.getTipo();

        return switch (comparando1) {
            case tipoDato.ENTERO -> switch (comparando2) {
                case tipoDato.ENTERO -> (int) comp1 < (int) comp2;
                case tipoDato.DECIMAL -> (int) comp1 < (double) comp2;
                case tipoDato.CARACTERES -> (int) comp1 < comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.DECIMAL -> switch (comparando2) {
                case tipoDato.ENTERO -> (double) comp1 < (int) comp2;
                case tipoDato.DECIMAL -> (double) comp1 < (double) comp2;
                case tipoDato.CARACTERES -> (double) comp1 < comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.BOOLEANO -> switch (comparando2) {
                case tipoDato.BOOLEANO -> {
                    int aux1, aux2;
                    if (comp1.toString() == "true") {
                        aux1 = 1;
                    } else {
                        aux1 = 0;
                    }
                    if (comp2.toString() == "true") {
                        aux2 = 1;
                    } else {
                        aux2 = 0;
                    }
                    yield aux1 < aux2;
                }

                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.CARACTERES -> switch (comparando2) {
                case tipoDato.ENTERO, tipoDato.VOID -> comp1.toString().charAt(0) < (int) comp2;
                case tipoDato.DECIMAL -> comp1.toString().charAt(0) < (double) comp2;
                case tipoDato.CARACTERES -> comp1.toString().charAt(0) < comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.CADENA -> switch (comparando2) {
                case tipoDato.CADENA -> comp1.toString().compareTo(comp2.toString()) < 0;
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.VOID -> switch (comparando2){
                case tipoDato.ENTERO, tipoDato.VOID -> 0 < (int) comp2;
                case tipoDato.DECIMAL -> 0 < (double) comp2;
                case tipoDato.CARACTERES -> 0 < comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));

            };

            default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
        };
    }

    public Object mayor (Object comp1, Object comp2){
        var comparando1 = this.cond1.tipo.getTipo();
        var comparando2 = this.cond2.tipo.getTipo();

        return switch (comparando1) {
            case tipoDato.ENTERO -> switch (comparando2) {
                case tipoDato.ENTERO -> (int) comp1 > (int) comp2;
                case tipoDato.DECIMAL -> (int) comp1 > (double) comp2;
                case tipoDato.CARACTERES -> (int) comp1 > comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.DECIMAL -> switch (comparando2) {
                case tipoDato.ENTERO -> (double) comp1 > (int) comp2;
                case tipoDato.DECIMAL -> (double) comp1 > (double) comp2;
                case tipoDato.CARACTERES -> (double) comp1 > comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.BOOLEANO -> switch (comparando2) {
                case tipoDato.BOOLEANO -> {
                    int aux1, aux2;
                    if (comp1.toString() == "true") {
                        aux1 = 1;
                    } else {
                        aux1 = 0;
                    }
                    if (comp2.toString() == "true") {
                        aux2 = 1;
                    } else {
                        aux2 = 0;
                    }
                    yield aux1 > aux2;
                }

                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.CARACTERES -> switch (comparando2) {
                case tipoDato.ENTERO -> comp1.toString().charAt(0) > (int) comp2;
                case tipoDato.DECIMAL -> comp1.toString().charAt(0) > (double) comp2;
                case tipoDato.CARACTERES -> comp1.toString().charAt(0) > comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.CADENA -> switch (comparando2) {
                case tipoDato.CADENA -> comp1.toString().compareTo(comp2.toString()) > 0;
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };
            case tipoDato.VOID -> switch (comparando2){
                case tipoDato.ENTERO, tipoDato.VOID -> (int)comp1 > (int) comp2;
                case tipoDato.DECIMAL -> (double) comp1> (double) comp2;
                case tipoDato.CARACTERES -> comp1.toString().charAt(0) > comp2.toString().charAt(0);
                default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
            };

            default -> errorList.add(new Errores("SEMANTICO", "Relacional Invalido", this.linea, this.col));
        };
    }
    @Override
    public String generarAST(Arbol arbol, String str) {
        return "";
    }
}
