package org.inklang.intellij.parser

import com.intellij.lang.ASTNode
import com.intellij.lang.PsiBuilder
import com.intellij.lang.PsiParser
import com.intellij.psi.tree.IElementType
import org.inklang.intellij.lexer.InkTokens
import org.inklang.intellij.psi.InkElementTypes

/**
 * Minimal, safe parser for Ink that avoids creating error markers.
 * Just groups tokens loosely without strict validation.
 */
class InkParser : PsiParser {

    override fun parse(root: IElementType, builder: PsiBuilder): ASTNode {
        val marker = builder.mark()

        while (!builder.eof()) {
            parseAny(builder)
        }

        marker.done(root)
        return builder.treeBuilt
    }

    private fun parseAny(builder: PsiBuilder) {
        val token = builder.tokenType ?: return

        when (token) {
            // Comments - just skip
            InkTokens.LINE_COMMENT, InkTokens.BLOCK_COMMENT -> {
                builder.advanceLexer()
            }

            // Whitespace - just skip
            InkTokens.WHITE_SPACE -> {
                builder.advanceLexer()
            }

            // Block - parse contents
            InkTokens.LBRACE -> parseBracedBlock(builder)

            // Paren group
            InkTokens.LPAREN -> parseParenGroup(builder)

            // Bracket group
            InkTokens.LBRACKET -> parseBracketGroup(builder)

            // Everything else - just consume
            else -> builder.advanceLexer()
        }
    }

    private fun parseBracedBlock(builder: PsiBuilder) {
        val marker = builder.mark()
        builder.advanceLexer() // {

        var depth = 1
        while (!builder.eof() && depth > 0) {
            when (builder.tokenType) {
                InkTokens.LBRACE -> { builder.advanceLexer(); depth++ }
                InkTokens.RBRACE -> { builder.advanceLexer(); depth-- }
                else -> builder.advanceLexer()
            }
        }

        marker.done(InkElementTypes.BLOCK)
    }

    private fun parseParenGroup(builder: PsiBuilder) {
        builder.advanceLexer() // (

        var depth = 1
        while (!builder.eof() && depth > 0) {
            when (builder.tokenType) {
                InkTokens.LPAREN -> { builder.advanceLexer(); depth++ }
                InkTokens.RPAREN -> { builder.advanceLexer(); depth-- }
                else -> builder.advanceLexer()
            }
        }
    }

    private fun parseBracketGroup(builder: PsiBuilder) {
        builder.advanceLexer() // [

        var depth = 1
        while (!builder.eof() && depth > 0) {
            when (builder.tokenType) {
                InkTokens.LBRACKET -> { builder.advanceLexer(); depth++ }
                InkTokens.RBRACKET -> { builder.advanceLexer(); depth-- }
                else -> builder.advanceLexer()
            }
        }
    }
}
