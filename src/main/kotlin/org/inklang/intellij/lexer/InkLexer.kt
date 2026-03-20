package org.inklang.intellij.lexer

import com.intellij.lexer.LexerBase
import com.intellij.psi.tree.IElementType

/**
 * Simple, safe lexer for Ink that avoids infinite loops.
 * Only does basic tokenization for syntax highlighting.
 */
class InkLexer : LexerBase() {

    private var buffer: CharSequence = ""
    private var startOffset: Int = 0
    private var endOffset: Int = 0
    private var bufferEnd: Int = 0
    private var tokenType: IElementType? = null

    override fun start(buffer: CharSequence, startOffset: Int, endOffset: Int, initialState: Int) {
        this.buffer = buffer
        this.bufferEnd = endOffset
        this.startOffset = startOffset
        this.endOffset = startOffset
        this.tokenType = null
        advance()
    }

    override fun getState(): Int = 0

    override fun getTokenType(): IElementType? = tokenType

    override fun getTokenStart(): Int = startOffset

    override fun getTokenEnd(): Int = endOffset

    override fun getBufferSequence(): CharSequence = buffer

    override fun getBufferEnd(): Int = bufferEnd

    override fun advance() {
        if (endOffset >= bufferEnd) {
            tokenType = null
            return
        }

        startOffset = endOffset
        val c = buffer[endOffset]

        when {
            // Whitespace
            c.isWhitespace() -> {
                while (endOffset < bufferEnd && buffer[endOffset].isWhitespace()) {
                    endOffset++
                }
                tokenType = InkTokens.WHITE_SPACE
            }

            // Line comment
            c == '/' && peek(1) == '/' -> {
                endOffset += 2
                while (endOffset < bufferEnd && buffer[endOffset] != '\n') {
                    endOffset++
                }
                tokenType = InkTokens.LINE_COMMENT
            }

            // Block comment
            c == '/' && peek(1) == '*' -> {
                endOffset += 2
                while (endOffset < bufferEnd - 1) {
                    if (buffer[endOffset] == '*' && buffer[endOffset + 1] == '/') {
                        endOffset += 2
                        break
                    }
                    endOffset++
                }
                if (endOffset >= bufferEnd - 1) endOffset = bufferEnd
                tokenType = InkTokens.BLOCK_COMMENT
            }

            // String
            c == '"' -> {
                endOffset++
                while (endOffset < bufferEnd) {
                    when (buffer[endOffset]) {
                        '\\' -> endOffset += 2
                        '"' -> { endOffset++; break }
                        else -> endOffset++
                    }
                    if (endOffset > bufferEnd) endOffset = bufferEnd
                }
                tokenType = InkTokens.STRING_LITERAL
            }

            // Number
            c.isDigit() -> {
                while (endOffset < bufferEnd && buffer[endOffset].isDigit()) {
                    endOffset++
                }
                if (endOffset < bufferEnd && buffer[endOffset] == '.' &&
                    endOffset + 1 < bufferEnd && buffer[endOffset + 1].isDigit()) {
                    endOffset++
                    while (endOffset < bufferEnd && buffer[endOffset].isDigit()) {
                        endOffset++
                    }
                    if (endOffset < bufferEnd && (buffer[endOffset] == 'd' || buffer[endOffset] == 'D')) {
                        endOffset++
                        tokenType = InkTokens.DOUBLE_LITERAL
                    } else {
                        tokenType = InkTokens.FLOAT_LITERAL
                    }
                } else {
                    tokenType = InkTokens.INTEGER_LITERAL
                }
            }

            // Identifier or keyword
            c.isLetter() || c == '_' -> {
                while (endOffset < bufferEnd && (buffer[endOffset].isLetterOrDigit() || buffer[endOffset] == '_')) {
                    endOffset++
                }
                val text = buffer.subSequence(startOffset, endOffset).toString()
                tokenType = KEYWORDS[text] ?: InkTokens.IDENTIFIER
            }

            // Multi-char operators
            match("**") -> { endOffset += 2; tokenType = InkTokens.STAR_STAR }
            match("++") -> { endOffset += 2; tokenType = InkTokens.PLUS_PLUS }
            match("--") -> { endOffset += 2; tokenType = InkTokens.MINUS_MINUS }
            match("==") -> { endOffset += 2; tokenType = InkTokens.EQ_EQ }
            match("!=") -> { endOffset += 2; tokenType = InkTokens.BANG_EQ }
            match("<=") -> { endOffset += 2; tokenType = InkTokens.LT_EQ }
            match(">=") -> { endOffset += 2; tokenType = InkTokens.GT_EQ }
            match("+=") -> { endOffset += 2; tokenType = InkTokens.PLUS_EQ }
            match("-=") -> { endOffset += 2; tokenType = InkTokens.MINUS_EQ }
            match("*=") -> { endOffset += 2; tokenType = InkTokens.STAR_EQ }
            match("/=") -> { endOffset += 2; tokenType = InkTokens.SLASH_EQ }
            match("%=") -> { endOffset += 2; tokenType = InkTokens.PERCENT_EQ }
            match("->") -> { endOffset += 2; tokenType = InkTokens.ARROW }
            match("..") -> { endOffset += 2; tokenType = InkTokens.DOT_DOT }

            // Single char tokens
            else -> {
                endOffset++
                tokenType = when (c) {
                    '+' -> InkTokens.PLUS
                    '-' -> InkTokens.MINUS
                    '*' -> InkTokens.STAR
                    '/' -> InkTokens.SLASH
                    '%' -> InkTokens.PERCENT
                    '<' -> InkTokens.LT
                    '>' -> InkTokens.GT
                    '=' -> InkTokens.EQ
                    '!' -> InkTokens.BANG
                    '.' -> InkTokens.DOT
                    ':' -> InkTokens.COLON
                    ',' -> InkTokens.COMMA
                    ';' -> InkTokens.SEMICOLON
                    '(' -> InkTokens.LPAREN
                    ')' -> InkTokens.RPAREN
                    '{' -> InkTokens.LBRACE
                    '}' -> InkTokens.RBRACE
                    '[' -> InkTokens.LBRACKET
                    ']' -> InkTokens.RBRACKET
                    else -> InkTokens.BAD_CHARACTER
                }
            }
        }
    }

    private fun peek(offset: Int): Char {
        val idx = endOffset + offset
        return if (idx < bufferEnd) buffer[idx] else '\u0000'
    }

    private fun match(s: String): Boolean {
        if (endOffset + s.length > bufferEnd) return false
        for (i in s.indices) {
            if (buffer[endOffset + i] != s[i]) return false
        }
        return true
    }

    companion object {
        private val KEYWORDS = mapOf(
            "bool" to InkTokens.BOOL,
            "int" to InkTokens.INT,
            "float" to InkTokens.FLOAT,
            "double" to InkTokens.DOUBLE,
            "string" to InkTokens.STRING,
            "true" to InkTokens.TRUE,
            "false" to InkTokens.FALSE,
            "null" to InkTokens.NULL,
            "let" to InkTokens.LET,
            "const" to InkTokens.CONST,
            "if" to InkTokens.IF,
            "else" to InkTokens.ELSE,
            "while" to InkTokens.WHILE,
            "for" to InkTokens.FOR,
            "in" to InkTokens.IN,
            "fn" to InkTokens.FN,
            "return" to InkTokens.RETURN,
            "and" to InkTokens.AND,
            "or" to InkTokens.OR,
            "not" to InkTokens.NOT,
            "break" to InkTokens.BREAK,
            "next" to InkTokens.NEXT,
            "enum" to InkTokens.ENUM,
            "class" to InkTokens.CLASS,
            "extends" to InkTokens.EXTENDS,
            "import" to InkTokens.IMPORT,
            "from" to InkTokens.FROM,
            "is" to InkTokens.IS,
            "this" to InkTokens.THIS
        )
    }
}
