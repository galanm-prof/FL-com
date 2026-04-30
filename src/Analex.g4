lexer grammar Analex;

BLANK: ' ' ->skip;
TAB: '\t'->skip;
EOL: '\r'?'\n' ->skip;

fragment DIGIT: [0-9];
fragment LETTER:[A-Za-z];

PROGRAM: 'PROGRAM';
VARIABLES: 'VARIABLES';
INSTRUCTIONS: 'INSTRUCTIONS';
EVAL: 'EVAL';
DEF: 'DEF';

NUMBER : ('-')?DIGIT+;
IDENT : LETTER(LETTER|DIGIT)*;
OPENPARENTHESIS : '(';
CLOSEDPARENTHESIS : ')';
SEMICOLON : ';';
COMMA : ',';
PLUS : '+';
MINUS : '-';
TIMES : '*';

COM_B : '/*' .*? '*/' -> skip ;
COM_L : '//' .*? EOL -> skip ;