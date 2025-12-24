lexer grammar MapLexer;
@header { package edu.curtin.gamedsl.parser; }

SIZE       : 'size' ;
START      : 'start' ;
GOAL       : 'goal' ;
ITEM       : 'item' ;
OBSTACLE   : 'obstacle' ;
AT         : 'at' ;
REQUIRES   : 'requires' ;
MESSAGE    : 'message' ;
PLUGIN     : 'plugin' ;
SCRIPT     : 'script' ;

LPAR       : '(' ;
RPAR       : ')' ;
LBRACE     : '{' ;
RBRACE     : '}' ;
COMMA      : ',' ;
DOT        : '.' ;

// Enter SCRIPT_MODE only after '!{'
BANGLBRACE : '!{' -> pushMode(SCRIPT_MODE) ;

STRING     : '"' (~["\r\n])* '"' ;
ID         : [A-Za-z_] [A-Za-z_0-9]* ;
INT        : [0-9]+ ;
WS         : [ \t\r\n]+ -> skip ;

mode SCRIPT_MODE;
// Consume everything until the closing '}' of the script
SCRIPT_BODY : ~[}]+ ;
// Return a normal RBRACE to the parser and pop back to default mode
SCRIPT_END  : '}' -> type(RBRACE), popMode ;