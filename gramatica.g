grammar gramatica;

@header{
    import java.util.HashMap; 
    import java.util.ArrayList;
}

@members{   
    HashMap<String, Integer> BTA_Table = new HashMap<String, Integer>();
    public ArrayList<String> logResultados = new ArrayList<String>();

    public void declararVar(String id){
        if(!BTA_Table.containsKey(id)){
            BTA_Table.put(id, 1); 
        }
    } 

    public int obtenerEstado(String id){
        Integer estado = BTA_Table.get(id);
        if(estado == null){ return 2; }
        return estado;
    }

    public void imprimirResumen() {
        logResultados.add("\n--- TABLA DE SÍMBOLOS: ESTADO FINAL BTA ---");
        for (String key : BTA_Table.keySet()) {
            String tipo = (BTA_Table.get(key) == 1) ? "Estática (S)" : "Dinámica (D)";
            logResultados.add(" [Var] " + key + " terminó como: " + tipo);
        }
    }
}

program  :  clase+   ; 

clase    :  modif_acceso CLASS ID '{' member* '}'   ;

member   :  method | attribute ;

attribute:  modif_acceso? tipo id1=ID {declararVar($id1.text);} 
            (COMMA id2=ID {declararVar($id2.text);})* SEMICOLON ;

method   :  modif_acceso? tipo ID {BTA_Table.clear(); logResultados.clear();} 
              '(' decl_args?  ')' '{' sentence* '}' { imprimirResumen(); }  ;

decl_args     : tipo id1=ID {BTA_Table.put($id1.text, 2);} 
                (COMMA tipo id2=ID {BTA_Table.put($id2.text, 2);})* ;

declVar_local : tipo id1=ID {declararVar($id1.text);}
                  ( COMMA id2=ID {declararVar($id2.text);} 
                  )* SEMICOLON ;

modif_acceso: PUBLIC | PRIVATE | PROTECTED ;
tipo        : INT | DOUBLE | VOID ;

sentence    :  assignment  | declVar_local | if_stat | while_stat ;

if_stat     : 'if' '(' expr ')' '{' sentence* '}' ;
while_stat  : 'while' '(' expr ')' '{' sentence* '}' ;

assignment : ID '=' expr 
              {  
                 int estado = $expr.btaVal;
                 BTA_Table.put($ID.text, estado);
                 String tipoBTA = (estado == 1) ? "Estática" : "Dinámica";
                 logResultados.add("Línea " + $ID.line + " -> Asignación a '" + $ID.text + "' evaluada como: " + tipoBTA);
              }
              SEMICOLON ; 

expr returns [int btaVal] :  
                  m1=addExpr {$btaVal = $m1.btaAdd;} 
                   ( ('>'|'<'|'=='|'!=')  m2=addExpr
                       { if($btaVal == 2 || $m2.btaAdd == 2) { $btaVal = 2; } } 
                   )*;

addExpr returns [int btaAdd] :  
                  m1=multExpr {$btaAdd = $m1.btaMul;} 
                   ( ('+'|'-')  m2=multExpr
                       { if($btaAdd == 2 || $m2.btaMul == 2) { $btaAdd = 2; } } 
                   )*;

multExpr returns [int btaMul]  : 
                 a1=atom {$btaMul = $a1.btaAt;}
                 ( ('*'|'/') a2=atom
                      { if($btaMul == 2 || $a2.btaAt == 2) { $btaMul = 2; } }  
                 )* ;

atom returns [int btaAt] :    
                  ID        { $btaAt = obtenerEstado($ID.text); } 
                | CINT      { $btaAt = 1; }  
                | CDOUBLE   { $btaAt = 1; }  
                | 'read()'  { $btaAt = 2; }  
                | '(' expr ')' { $btaAt = $expr.btaVal; } ;

INT       : 'int'       ;
DOUBLE    : 'double'    ;
VOID      : 'void'      ;  
PUBLIC    : 'public'    ;
PRIVATE   : 'private'   ;
PROTECTED : 'protected' ;
CLASS     : 'class'     ;  

SEMICOLON: ';'            ;
COMMA    : ','            ;
CINT     : ('0'..'9')+    ;
CDOUBLE  : CINT '.' CINT  ;

ID: ('a'..'z'|'A'..'Z') ('a'..'z'|'A'..'Z'|'0'..'9')* ;  
WS: (' '|'\n'|'\r'|'\t')+    { $channel=HIDDEN; } ;