package org.inklang.intellij.lexer

import com.intellij.psi.tree.IElementType
import org.inklang.intellij.lang.InkLanguage

/**
 * Token types for the Ink language.
 */
class InkToken(debugName: String) : IElementType(debugName, InkLanguage.INSTANCE) {
    override fun toString(): String = "InkToken." + super.toString()
}

/**
 * Token type constants for Ink language.
 */
object InkTokens {
    // Type keywords
    @JvmField val BOOL = InkToken("bool")
    @JvmField val INT = InkToken("int")
    @JvmField val FLOAT = InkToken("float")
    @JvmField val DOUBLE = InkToken("double")
    @JvmField val STRING = InkToken("string")

    // Boolean/null literals
    @JvmField val TRUE = InkToken("true")
    @JvmField val FALSE = InkToken("false")
    @JvmField val NULL = InkToken("null")

    // Variable keywords
    @JvmField val LET = InkToken("let")
    @JvmField val CONST = InkToken("const")

    // Control flow keywords
    @JvmField val IF = InkToken("if")
    @JvmField val ELSE = InkToken("else")
    @JvmField val WHILE = InkToken("while")
    @JvmField val FOR = InkToken("for")
    @JvmField val IN = InkToken("in")

    // Function keywords
    @JvmField val FN = InkToken("fn")
    @JvmField val RETURN = InkToken("return")

    // Logical keywords
    @JvmField val AND = InkToken("and")
    @JvmField val OR = InkToken("or")
    @JvmField val NOT = InkToken("not")

    // Loop control
    @JvmField val BREAK = InkToken("break")
    @JvmField val NEXT = InkToken("next")

    // Type definitions
    @JvmField val ENUM = InkToken("enum")
    @JvmField val CLASS = InkToken("class")
    @JvmField val EXTENDS = InkToken("extends")

    // Module keywords
    @JvmField val IMPORT = InkToken("import")
    @JvmField val FROM = InkToken("from")

    // Other keywords
    @JvmField val IS = InkToken("is")
    @JvmField val THIS = InkToken("this")

    // Literals
    @JvmField val INTEGER_LITERAL = InkToken("INTEGER")
    @JvmField val FLOAT_LITERAL = InkToken("FLOAT")
    @JvmField val DOUBLE_LITERAL = InkToken("DOUBLE")
    @JvmField val STRING_LITERAL = InkToken("STRING")
    @JvmField val IDENTIFIER = InkToken("IDENTIFIER")

    // Operators
    @JvmField val PLUS = InkToken("+")
    @JvmField val MINUS = InkToken("-")
    @JvmField val STAR = InkToken("*")
    @JvmField val SLASH = InkToken("/")
    @JvmField val PERCENT = InkToken("%")
    @JvmField val PLUS_PLUS = InkToken("++")
    @JvmField val MINUS_MINUS = InkToken("--")
    @JvmField val STAR_STAR = InkToken("**")
    @JvmField val EQ_EQ = InkToken("==")
    @JvmField val BANG_EQ = InkToken("!=")
    @JvmField val LT = InkToken("<")
    @JvmField val GT = InkToken(">")
    @JvmField val LT_EQ = InkToken("<=")
    @JvmField val GT_EQ = InkToken(">=")
    @JvmField val EQ = InkToken("=")
    @JvmField val PLUS_EQ = InkToken("+=")
    @JvmField val MINUS_EQ = InkToken("-=")
    @JvmField val STAR_EQ = InkToken("*=")
    @JvmField val SLASH_EQ = InkToken("/=")
    @JvmField val PERCENT_EQ = InkToken("%=")
    @JvmField val ARROW = InkToken("->")
    @JvmField val BANG = InkToken("!")
    @JvmField val DOT_DOT = InkToken("..")
    @JvmField val DOT = InkToken(".")
    @JvmField val COLON = InkToken(":")
    @JvmField val COMMA = InkToken(",")
    @JvmField val SEMICOLON = InkToken(";")

    // Brackets
    @JvmField val LPAREN = InkToken("(")
    @JvmField val RPAREN = InkToken(")")
    @JvmField val LBRACE = InkToken("{")
    @JvmField val RBRACE = InkToken("}")
    @JvmField val LBRACKET = InkToken("[")
    @JvmField val RBRACKET = InkToken("]")

    // Comments
    @JvmField val LINE_COMMENT = InkToken("LINE_COMMENT")
    @JvmField val BLOCK_COMMENT = InkToken("BLOCK_COMMENT")

    // Special
    @JvmField val WHITE_SPACE = InkToken("WHITE_SPACE")
    @JvmField val BAD_CHARACTER = InkToken("BAD_CHARACTER")
}
