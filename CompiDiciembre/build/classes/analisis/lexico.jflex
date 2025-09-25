package analisis;
//imports
import java_cup.runtime.Symbol;

import java.util.LinkedList;
import tokens.tablaTokens;
import static tokens.tablaTokens.*;
import excepciones.Errores;



%%

//codigo de usuario, cuando es necesario

%{
    String cadena = "";
    public static LinkedList<Errores> erroresLexicos = new LinkedList<>();
%}

%init{
    yyline = 1;
    yycolumn = 1;
    erroresLexicos = new LinkedList<>();
%init}

//declaracion de caracteristicas de JFLEX

%cup //usamos cup para la parte sintactica
%class scanner //nombre de la clase del compilado
%public //tipo de clase
%line // conteo de lineas
%char // conteo de caracteres
%column //conteo de columnas
%full //reconocimiento de caracteres
%debug //imprime en consola lo que reconoce
%ignorecase //ignora mayusculas y minusculas


//creacion de estados (si es necesario)

%state CADENA


//simbolos del sistema
PAR1="("
PAR2=")"
LLAVE1="{"
LLAVE2="}"
CORCHETE1="["
CORCHETE2="]"
PUNTO="."
COMA=","
DOSPUNTOS=":"
MAS="+"
MENOS="-"
MULTIPLICACION="*"
DIVISION="/"
MODULO="%"
POTENCIA="^"
RAIZ="$"
IGUAL="="
EQUALS="=="
EXCLAMACION="!="
SMENOR="<"
SMAYOR=">"
MENORIGUAL="<="
MAYORIGUAL=">="
AND="&&"
FDERECHA="=>"
OR="||"
NOT="!"
FINCADENA=";"
BLANCOS=[\ \r\t\f\n]+
ENTERO=[0-9]+
DECIMAL=[0-9]+"."[0-9]+
CADENA = \"([^\"\\]|\\.)*\"
BOOLEANO = "true"|"false"
CARACTERES = \'([a-zA-Z])\'
ID=[a-zA-Z][a-zA-Z0-9_]*


//palabras reservadas

CONSOLE="console"
LOG="log"
CAST="cast"
AS="as"
LET="let"
CONST="const"
INT="int"
DOUBLE="double"
STRING="string"
BOOLEAN="bool"
CHAR="char"
VOID="void"
LIST="List"
GET="get"
APPEND="append"
SET="set"
POP="pop"
REMOVE="remove"
REVERSE="reverse"
ROUND="round"
LENGTH="length"
TOSTRING="toString"
RUNMAIN="RUN_MAIN"
IF="if"
ELSE="else"
MATCH="match"
DEFAULT="default"
BREAK="break"
CONTINUE="continue"
RETURN="return"
FOR="for"
WHILE="while"
DO="do"




%%
<YYINITIAL> {CONSOLE} {
    tablaTokens token = new tablaTokens("CONSOLE", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.CONSOLE, yyline, yycolumn,yytext());
}

<YYINITIAL> {LOG} {
    tablaTokens token = new tablaTokens("LOG", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.LOG, yyline, yycolumn,yytext());
}
<YYINITIAL> {CAST} {
    tablaTokens token = new tablaTokens("CAST", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.CAST, yyline, yycolumn,yytext());
}
<YYINITIAL> {AS} {
    tablaTokens token = new tablaTokens("AS", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.AS, yyline, yycolumn,yytext());
}

<YYINITIAL> {LET} {
    tablaTokens token = new tablaTokens("LET", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.LET, yyline, yycolumn,yytext());
}

<YYINITIAL> {IF} {
    tablaTokens token = new tablaTokens("IF", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.IF, yyline, yycolumn,yytext());
}

<YYINITIAL> {ELSE} {
    tablaTokens token = new tablaTokens("ELSE", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.ELSE, yyline, yycolumn,yytext());
}

<YYINITIAL> {MATCH} {
    tablaTokens token = new tablaTokens("MATCH", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.MATCH, yyline, yycolumn,yytext());
}

<YYINITIAL> {DEFAULT} {
    tablaTokens token = new tablaTokens("DEFAULT", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.DEFAULT, yyline, yycolumn,yytext());
}

<YYINITIAL> {BREAK} {
    tablaTokens token = new tablaTokens("BREAK", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.BREAK, yyline, yycolumn,yytext());
}

<YYINITIAL> {CONTINUE} {
    tablaTokens token = new tablaTokens("CONTINUE", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.CONTINUE, yyline, yycolumn,yytext());
}

<YYINITIAL> {RETURN} {
    tablaTokens token = new tablaTokens("RETURN", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.RETURN, yyline, yycolumn,yytext());
}

<YYINITIAL> {FOR} {
    tablaTokens token = new tablaTokens("FOR", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.FOR, yyline, yycolumn,yytext());
}

<YYINITIAL> {WHILE} {
    tablaTokens token = new tablaTokens("WHILE", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.WHILE, yyline, yycolumn,yytext());
}

<YYINITIAL> {DO} {
    tablaTokens token = new tablaTokens("DO", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.DO, yyline, yycolumn,yytext());
}


<YYINITIAL> {CONST} {
    tablaTokens token = new tablaTokens("CONST", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.CONST, yyline, yycolumn,yytext());
}

<YYINITIAL> {INT} {
    tablaTokens token = new tablaTokens("INT", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.INT, yyline, yycolumn,yytext());
}

<YYINITIAL> {DOUBLE} {
    tablaTokens token = new tablaTokens("DOUBLE", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.DOUBLE, yyline, yycolumn,yytext());
}

<YYINITIAL> {STRING} {
    tablaTokens token = new tablaTokens("STRING", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.STRING, yyline, yycolumn,yytext());
}

<YYINITIAL> {BOOLEAN} {
    tablaTokens token = new tablaTokens("BOOLEAN", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.BOOLEAN, yyline, yycolumn,yytext());
}

<YYINITIAL> {PUNTO} {
    tablaTokens token = new tablaTokens("PUNTO", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.PUNTO, yyline, yycolumn,yytext());
}

<YYINITIAL> {COMA} {
    tablaTokens token = new tablaTokens("COMA", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.COMA, yyline, yycolumn,yytext());
}

<YYINITIAL> {DOSPUNTOS} {
    tablaTokens token = new tablaTokens("DOSPUNTOS", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.DOSPUNTOS, yyline, yycolumn,yytext());
}

<YYINITIAL> {DECIMAL} {
tablaTokens token = new tablaTokens("DECIMAL", true, yyline, yycolumn, yytext());
tokenList.add(token);
return new Symbol(sym.DECIMAL, yyline, yycolumn,yytext());
}
<YYINITIAL> {ENTERO} {
tablaTokens token = new tablaTokens("ENTERO", true, yyline, yycolumn, yytext());
tokenList.add(token);
return new Symbol(sym.ENTERO, yyline, yycolumn,yytext());
}
<YYINITIAL> {CADENA} {
    String cadena = yytext();
    cadena = cadena.substring(1, cadena.length() - 1);
    cadena = cadena.replace("\\\\", "\\")
                   .replace("\\n", "\n")
                   .replace("\\t", "\t")
                   .replace("\\\"", "\"")
                   .replace("\\'", "\'")
                   .replace("\\r", "\r");
    tablaTokens token = new tablaTokens("CADENA", true, yyline, yycolumn, cadena);
    tokenList.add(token);
    return new Symbol(sym.CADENA, yyline, yycolumn, cadena);
}

<YYINITIAL> {BOOLEANO} {
    tablaTokens token = new tablaTokens("BOOLEANO", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.BOOLEANO, yyline, yycolumn,yytext());
}

<YYINITIAL> {CHAR} {
    tablaTokens token = new tablaTokens("CHAR", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.CHAR, yyline, yycolumn,yytext());
}
<YYINITIAL> {VOID} {
    tablaTokens token = new tablaTokens("VOID", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.VOID, yyline, yycolumn,yytext());
}
<YYINITIAL> {LIST} {
    tablaTokens token = new tablaTokens("LIST", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.LIST, yyline, yycolumn,yytext());
}

<YYINITIAL> {GET} {
    tablaTokens token = new tablaTokens("GET", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.GET, yyline, yycolumn,yytext());
}

<YYINITIAL> {APPEND} {
    tablaTokens token = new tablaTokens("APPEND", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.APPEND, yyline, yycolumn,yytext());
}
<YYINITIAL> {SET} {
    tablaTokens token = new tablaTokens("SET", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.SET, yyline, yycolumn,yytext());
}
<YYINITIAL> {POP} {
    tablaTokens token = new tablaTokens("POP", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.POP, yyline, yycolumn,yytext());
}

<YYINITIAL> {REMOVE} {
    tablaTokens token = new tablaTokens("REMOVE", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.REMOVE, yyline, yycolumn,yytext());
}

<YYINITIAL> {REVERSE} {
    tablaTokens token = new tablaTokens("REVERSE", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.REVERSE, yyline, yycolumn,yytext());
}
<YYINITIAL> {ROUND} {
    tablaTokens token = new tablaTokens("ROUND", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.ROUND, yyline, yycolumn,yytext());
}
<YYINITIAL> {LENGTH} {
    tablaTokens token = new tablaTokens("LENGTH", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.LENGTH, yyline, yycolumn,yytext());
}
<YYINITIAL> {TOSTRING} {
    tablaTokens token = new tablaTokens("TOSTRING", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.TOSTRING, yyline, yycolumn,yytext());
}
<YYINITIAL> {RUNMAIN} {
    tablaTokens token = new tablaTokens("RUNMAIN", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.RUNMAIN, yyline, yycolumn,yytext());
}

<YYINITIAL> {CARACTERES} {
    String charValue = yytext().substring(1, 2);
    tablaTokens token = new tablaTokens("CARACTERES", true, yyline, yycolumn, charValue);
    tokenList.add(token);
    return new Symbol(sym.CARACTERES, yyline, yycolumn, charValue);
}

<YYINITIAL> {ID} {
    tablaTokens token = new tablaTokens("ID", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.ID, yyline, yycolumn,yytext());
}



<YYINITIAL> {FINCADENA} {
    tablaTokens token = new tablaTokens("FINCADENA", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.FINCADENA, yyline, yycolumn,yytext());
}
<YYINITIAL> {PAR1} {
    tablaTokens token = new tablaTokens("PAR1", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.PAR1, yyline, yycolumn,yytext());
}
<YYINITIAL> {PAR2} {
    tablaTokens token = new tablaTokens("PAR2", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.PAR2, yyline, yycolumn,yytext());
}

<YYINITIAL> {LLAVE1} {
    tablaTokens token = new tablaTokens("LLAVE1", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.LLAVE1, yyline, yycolumn,yytext());
}

<YYINITIAL> {LLAVE2} {
    tablaTokens token = new tablaTokens("LLAVE2", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.LLAVE2, yyline, yycolumn,yytext());
}
<YYINITIAL> {CORCHETE1} {
    tablaTokens token = new tablaTokens("CORCHETE1", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.CORCHETE1, yyline, yycolumn,yytext());
}
<YYINITIAL> {CORCHETE2} {
    tablaTokens token = new tablaTokens("CORCHETE2", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.CORCHETE2, yyline, yycolumn,yytext());
}
<YYINITIAL> {FDERECHA} {
    tablaTokens token = new tablaTokens("FDERECHA", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.FDERECHA, yyline, yycolumn,yytext());
}

<YYINITIAL> {MAS} {
    tablaTokens token = new tablaTokens("MAS", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.MAS, yyline, yycolumn,yytext());
}
<YYINITIAL> {MENOS} {
    tablaTokens token = new tablaTokens("MENOS", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.MENOS, yyline, yycolumn,yytext());
}

<YYINITIAL> {MULTIPLICACION} {
    tablaTokens token = new tablaTokens("MULTIPLICACION", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.MULTIPLICACION, yyline, yycolumn,yytext());
}

<YYINITIAL> {DIVISION} {
    tablaTokens token = new tablaTokens("DIVISION", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.DIVISION, yyline, yycolumn,yytext());
}

<YYINITIAL> {MODULO} {
    tablaTokens token = new tablaTokens("MODULO", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.MODULO, yyline, yycolumn,yytext());
}

<YYINITIAL> {POTENCIA} {
    tablaTokens token = new tablaTokens("POTENCIA", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.POTENCIA, yyline, yycolumn,yytext());
}

<YYINITIAL> {RAIZ} {
    tablaTokens token = new tablaTokens("RAIZ", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.RAIZ, yyline, yycolumn,yytext());
}

<YYINITIAL> {IGUAL} {
    tablaTokens token = new tablaTokens("IGUAL", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.IGUAL, yyline, yycolumn,yytext());
}

<YYINITIAL> {EQUALS} {
    tablaTokens token = new tablaTokens("EQUALS", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.EQUALS, yyline, yycolumn,yytext());
}

<YYINITIAL> {EXCLAMACION} {
    tablaTokens token = new tablaTokens("EXCLAMACION", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.EXCLAMACION, yyline, yycolumn,yytext());
}

<YYINITIAL> {SMENOR} {
    tablaTokens token = new tablaTokens("SMENOR", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.SMENOR, yyline, yycolumn,yytext());
}

<YYINITIAL> {SMAYOR} {
    tablaTokens token = new tablaTokens("SMAYOR", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.SMAYOR, yyline, yycolumn,yytext());
}

<YYINITIAL> {MENORIGUAL} {
    tablaTokens token = new tablaTokens("MENORIGUAL", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.MENORIGUAL, yyline, yycolumn,yytext());
}

<YYINITIAL> {MAYORIGUAL} {
    tablaTokens token = new tablaTokens("MAYORIGUAL", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.MAYORIGUAL, yyline, yycolumn,yytext());
}

<YYINITIAL> {AND} {
    tablaTokens token = new tablaTokens("AND", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.AND, yyline, yycolumn,yytext());
}

<YYINITIAL> {OR} {
    tablaTokens token = new tablaTokens("OR", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.OR, yyline, yycolumn,yytext());
}

<YYINITIAL> {NOT} {
    tablaTokens token = new tablaTokens("NOT", true, yyline, yycolumn, yytext());
    tokenList.add(token);
    return new Symbol(sym.NOT, yyline, yycolumn,yytext());
}

<YYINITIAL> {BLANCOS} {}

<YYINITIAL> "//".* { /* Ignore */ }
<YYINITIAL> "/*"[\s\S]*?"*/" { /* Ignore */ }

<YYINITIAL> . {
    erroresLexicos.add(new Errores("LÉXICO", "Caracter no reconocido: " + yytext(), yyline, yycolumn));
}

