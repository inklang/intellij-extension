package org.inklang.intellij.lang

import com.intellij.lang.BracePair
import com.intellij.lang.PairedBraceMatcher
import com.intellij.psi.PsiFile
import com.intellij.psi.tree.IElementType
import org.inklang.intellij.lexer.InkTokens

/**
 * Brace matcher for the Ink language.
 */
class InkBraceMatcher : PairedBraceMatcher {

    companion object {
        private val PAIRS = arrayOf(
            BracePair(InkTokens.LPAREN, InkTokens.RPAREN, false),
            BracePair(InkTokens.LBRACE, InkTokens.RBRACE, true),
            BracePair(InkTokens.LBRACKET, InkTokens.RBRACKET, false)
        )
    }

    override fun getPairs(): Array<BracePair> = PAIRS

    override fun isPairedBracesAllowedBeforeType(lbraceType: IElementType, contextType: IElementType?): Boolean = true

    override fun getCodeConstructStart(file: PsiFile, openingBraceOffset: Int): Int = openingBraceOffset
}
