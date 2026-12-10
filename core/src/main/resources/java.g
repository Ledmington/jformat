source_file = package_declaration? import_declaration* class_declaration ;

package_declaration = PACKAGE ID ( DOT ID )* SEMICOLON ;

import_declaration = IMPORT ID ( DOT ID )* SEMICOLON ;

class_declaration = CLASS ID LEFT_CURLY_BRACKET class_body? RIGHT_CURLY_BRACKET ;

class_body = method_declaration* ;

method_declaration = type ID LEFT_PARENTHESIS RIGHT_PARENTHESIS LEFT_CURLY_BRACKET RIGHT_CURLY_BRACKET ;

type = primitive_type | ID ;

primitive_type = VOID | BOOLEAN | BYTE | CHAR | SHORT | INT | FLOAT | LONG | DOUBLE ;

CLASS = "class" ;
PACKAGE = "package" ;
IMPORT = "import" ;
VOID = "void" ;
BOOLEAN = "boolean" ;
BYTE = "byte" ;
CHAR = "char" ;
SHORT = "short" ;
INT = "int" ;
FLOAT = "float" ;
LONG = "long" ;
DOUBLE = "double" ;
DOT = "." ;
SEMICOLON = ";" ;
LEFT_PARENTHESIS = "(" ;
RIGHT_PARENTHESIS = ")" ;
LEFT_CURLY_BRACKET = "{" ;
RIGHT_CURLY_BRACKET = "}" ;

ID = LETTER+ ;

LETTER = "A" | "B" | "C" | "D" | "E" | "F" | "G"
       | "H" | "I" | "J" | "K" | "L" | "M" | "N"
       | "O" | "P" | "Q" | "R" | "S" | "T" | "U"
       | "V" | "W" | "X" | "Y" | "Z" | "a" | "b"
       | "c" | "d" | "e" | "f" | "g" | "h" | "i"
       | "j" | "k" | "l" | "m" | "n" | "o" | "p"
       | "q" | "r" | "s" | "t" | "u" | "v" | "w"
       | "x" | "y" | "z" ;

_WHITESPACE = ( " " | "\t" | "\n" )+ ;
_SINGLE_LINE_COMMENT = "//" [ ^ "\n" ]* "\n" ;
_MULTI_LINE_COMMENT = "/*" ( [ ^ "*" ] | "*"+ [ ^ "*" "/" ] )* "*"+ "/" ;
