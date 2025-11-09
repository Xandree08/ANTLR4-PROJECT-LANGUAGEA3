grammar LinguagemA3;

@header {
package antlr;
}

// --- Programa principal ---
programa: (declaracao ';' | comando)* EOF ;

// --- Declarações ---
declaracao
    : tipo ID '=' expressao          #declaracaoComAtribuicao
    | tipo ID                        #declaracaoSimples
    ;
// --- Atribuições ---
atribuicao
    : ID '=' expressao
    ;
// --- Tipos ---
tipo
    : 'INTEIRO'
    | 'STRING'
    | 'BOOLEANO'
    ;

// --- Expressões ---
expressao
    : expressao ('+'|'-'|'*'|'/'|'%') expressao             #exprAritmetica
    | expressao ('=='|'!='|'>'|'<'|'>='|'<=') expressao     #exprComparacao
    | '(' expressao ')'                                     #exprParenteses
    | INT                                                   #inteiro
    | STRING                                                #texto
    | BOOLEAN                                               #booleano
    | ID                                                    #variavel
    | ID '++'                                               #incremento
    | ID '--'                                               #decremento
    ;

// --- Comandos ---
comando
    : estruturaCondicional
    | estruturaRepeticao
    ;

// --- Estruturas condicionais ---
estruturaCondicional
    : 'SE' '(' expressao ')' 'ENTAO' bloco ('SENAO' bloco)?
    ;

// --- Estruturas de repetição ---
estruturaRepeticao
    : 'PARA' '(' declaracao ';' expressao ';' expressao')' bloco
    ;

// --- Blocos ---
bloco
    : '{' (declaracao ';' | comando | expressao ';'| atribuicao ';')* '}'
    ;

// --- Léxicos ---
BOOLEAN : 'VERDADEIRO' | 'FALSO' ;
STRING  : '"' (~["\r\n])* '"' ;
INT     : [0-9]+ ;
ID      : [a-zA-Z_][a-zA-Z0-9_]* ;
WS      : [ \t\r\n]+ -> skip ;

COMENTARIO
    : '//' ~[\r\n]* -> skip
    ;

BLOCO_COMENTARIO
    : '/*' .*? '*/' -> skip
    ;
