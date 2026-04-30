
parser grammar Anasint3;
options{
	tokenVocab=Analex;
}

program : PROGRAM IDENT variables instructions;
variables: VARIABLES idents SEMICOLON;
idents :    IDENT COMMA idents #identList
          | IDENT #singleIdent
          ;
instructions : INSTRUCTIONS (definition|evaluation)*;
definition : IDENT DEF expression SEMICOLON;
evaluation : EVAL IDENT SEMICOLON;
expression : OPENPARENTHESIS expression CLOSEDPARENTHESIS #parenExpression
          | MINUS expression  #unaryMinusExpression
          | expression TIMES expression #timesExpression
          | expression PLUS expression #plusExpression
          | expression MINUS expression #minusExpression
          | NUMBER #numberExpression
          | IDENT  #varExpression
          ;
