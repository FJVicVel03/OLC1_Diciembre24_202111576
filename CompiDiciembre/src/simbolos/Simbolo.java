package simbolos;

public class Simbolo {
    private String id;
    private Tipo tipo;
    private tipoDato tipoDato;
    private String entorno;
    private Object valor;
    private int linea;
    private int columna;
    private boolean constante;
    private int numero;

    public Simbolo(String id, Tipo tipo, tipoDato tipoDato, String entorno, Object valor, int linea, int columna, boolean constante) {
        this.id = id;
        this.tipo = tipo;
        this.tipoDato = tipoDato;
        this.entorno = entorno;
        this.valor = valor;
        this.linea = linea;
        this.columna = columna;
        this.constante = constante;
    }

    public String getId() {
        return id;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public tipoDato getTipoDato() {
        return tipoDato;
    }

    public String setValor(Object valor) {
        this.valor = valor;
        return null;
    }
    public String getEntorno() {
        return entorno;
    }

    public Object getValor() {
        return valor;
    }

    public int getLinea() {
        return linea;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isConstante() {
        return constante;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }
}