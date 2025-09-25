package simbolos;

public class Tipo {
    private tipoDato tipo;
    public Tipo(tipoDato tipo) {
        this.tipo = tipo;
    }
    public tipoDato getTipo() {
        return tipo;
    }
    public void setTipo(tipoDato tipo) {
        this.tipo = tipo;
    }

    public boolean esCompatible(Object valor){
        switch (this.tipo) {
            case ENTERO:
                return valor instanceof Integer;
            case DECIMAL:
                return valor instanceof Double;
            case BOOLEANO:
                return valor instanceof Boolean;
            case CADENA:
                return valor instanceof String;
            case CARACTERES:
                return valor instanceof Character;
            default:
                return false;
        }
    }

    public Object getValorPorDefecto(){
        switch (this.tipo) {
            case ENTERO:
                return 0;
            case DECIMAL:
                return 0.0;
            case BOOLEANO:
                return true;
            case CADENA:
                return "";
            case CARACTERES:
                return '\u0000';
            default:
                return null;
        }
    }
    public String getTipoOperador(){
        switch (this.tipo) {
            case ENTERO:
                return "int";
            case DECIMAL:
                return "double";
            case BOOLEANO:
                return "boolean";
            case CADENA:
                return "string";
            case CARACTERES:
                return "char";
            case VOID:
                return "void";
            default:
                return "";
        }
    }
}
