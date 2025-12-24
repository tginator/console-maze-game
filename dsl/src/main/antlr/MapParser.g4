parser grammar MapParser;
@header { package edu.curtin.gamedsl.parser; }
options { tokenVocab = MapLexer; }

file
    : (sizeDecl | startDecl | goalDecl | itemDecl | obstacleDecl | pluginDecl | scriptDecl)* EOF
    ;

sizeDecl   : SIZE LPAR INT COMMA INT RPAR ;
startDecl  : START LPAR INT COMMA INT RPAR ;
goalDecl   : GOAL LPAR INT COMMA INT RPAR ;

itemDecl
    : ITEM STRING LBRACE AT locList MESSAGE STRING RBRACE
    ;

obstacleDecl
    : OBSTACLE LBRACE AT locList REQUIRES strList RBRACE
    ;

pluginDecl : PLUGIN fqcn ;
scriptDecl : SCRIPT BANGLBRACE SCRIPT_BODY RBRACE ;

locList    : LPAR INT COMMA INT RPAR (COMMA LPAR INT COMMA INT RPAR)* ;
strList    : STRING (COMMA STRING)* ;
fqcn       : ID (DOT ID)* ;