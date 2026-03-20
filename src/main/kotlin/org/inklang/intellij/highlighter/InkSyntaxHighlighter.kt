package org.inklang.intellij.highlighter

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.HighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.editor.colors.TextAttributesKey.createTextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighter
import com.intellij.openapi.fileTypes.SyntaxHighlighterFactory
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IElementType
import org.inklang.intellij.lexer.InkLexer
import org.inklang.intellij.lexer.InkTokens

/**
 * Syntax highlighter for the Ink language.
 */
class InkSyntaxHighlighter : SyntaxHighlighter {

    companion object {
        // Colors
        val KEYWORD = createTextAttributesKey("LECTERN_KEYWORD", DefaultLanguageHighlighterColors.KEYWORD)
        val STRING = createTextAttributesKey("LECTERN_STRING", DefaultLanguageHighlighterColors.STRING)
        val NUMBER = createTextAttributesKey("LECTERN_NUMBER", DefaultLanguageHighlighterColors.NUMBER)
        val BOOLEAN = createTextAttributesKey("LECTERN_BOOLEAN", DefaultLanguageHighlighterColors.KEYWORD)
        val NULL = createTextAttributesKey("LECTERN_NULL", DefaultLanguageHighlighterColors.KEYWORD)
        val COMMENT = createTextAttributesKey("LECTERN_COMMENT", DefaultLanguageHighlighterColors.LINE_COMMENT)
        val OPERATOR = createTextAttributesKey("LECTERN_OPERATOR", DefaultLanguageHighlighterColors.OPERATION_SIGN)
        val BRACKET = createTextAttributesKey("LECTERN_BRACKET", DefaultLanguageHighlighterColors.BRACKETS)
        val PAREN = createTextAttributesKey("LECTERN_PAREN", DefaultLanguageHighlighterColors.PARENTHESES)
        val BRACE = createTextAttributesKey("LECTERN_BRACE", DefaultLanguageHighlighterColors.BRACES)
        val IDENTIFIER = createTextAttributesKey("LECTERN_IDENTIFIER", DefaultLanguageHighlighterColors.IDENTIFIER)
        val BAD_CHARACTER = createTextAttributesKey("LECTERN_BAD_CHARACTER", HighlighterColors.BAD_CHARACTER)

        private val KEYWORD_TOKENS = setOf(
            InkTokens.BOOL, InkTokens.INT, InkTokens.FLOAT, InkTokens.DOUBLE, InkTokens.STRING,
            InkTokens.TRUE, InkTokens.FALSE, InkTokens.NULL,
            InkTokens.LET, InkTokens.CONST,
            InkTokens.IF, InkTokens.ELSE, InkTokens.WHILE, InkTokens.FOR, InkTokens.IN,
            InkTokens.FN, InkTokens.RETURN,
            InkTokens.AND, InkTokens.OR, InkTokens.NOT,
            InkTokens.BREAK, InkTokens.NEXT,
            InkTokens.ENUM, InkTokens.CLASS, InkTokens.EXTENDS,
            InkTokens.IMPORT, InkTokens.FROM, InkTokens.IS, InkTokens.THIS
        )

        private val OPERATOR_TOKENS = setOf(
            InkTokens.PLUS, InkTokens.MINUS, InkTokens.STAR, InkTokens.SLASH, InkTokens.PERCENT,
            InkTokens.PLUS_PLUS, InkTokens.MINUS_MINUS, InkTokens.STAR_STAR,
            InkTokens.EQ_EQ, InkTokens.BANG_EQ, InkTokens.LT, InkTokens.GT, InkTokens.LT_EQ, InkTokens.GT_EQ,
            InkTokens.EQ, InkTokens.PLUS_EQ, InkTokens.MINUS_EQ, InkTokens.STAR_EQ, InkTokens.SLASH_EQ, InkTokens.PERCENT_EQ,
            InkTokens.ARROW, InkTokens.BANG, InkTokens.DOT_DOT, InkTokens.DOT, InkTokens.COLON, InkTokens.COMMA, InkTokens.SEMICOLON
        )
    }

    override fun getHighlightingLexer(): Lexer = InkLexer()

    override fun getTokenHighlights(tokenType: IElementType): Array<TextAttributesKey> {
        return when (tokenType) {
            in KEYWORD_TOKENS -> arrayOf(KEYWORD)
            InkTokens.STRING_LITERAL -> arrayOf(STRING)
            InkTokens.INTEGER_LITERAL, InkTokens.FLOAT_LITERAL, InkTokens.DOUBLE_LITERAL -> arrayOf(NUMBER)
            InkTokens.LINE_COMMENT, InkTokens.BLOCK_COMMENT -> arrayOf(COMMENT)
            in OPERATOR_TOKENS -> arrayOf(OPERATOR)
            InkTokens.LPAREN, InkTokens.RPAREN -> arrayOf(PAREN)
            InkTokens.LBRACE, InkTokens.RBRACE -> arrayOf(BRACE)
            InkTokens.LBRACKET, InkTokens.RBRACKET -> arrayOf(BRACKET)
            InkTokens.BAD_CHARACTER -> arrayOf(BAD_CHARACTER)
            else -> emptyArray()
        }
    }
}

/**
 * Factory for creating Ink syntax highlighters.
 */
class InkSyntaxHighlighterFactory : SyntaxHighlighterFactory() {
    override fun getSyntaxHighlighter(project: Project?, virtualFile: VirtualFile?): SyntaxHighlighter {
        return InkSyntaxHighlighter()
    }
}
