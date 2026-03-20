package org.inklang.intellij.parser

import com.intellij.lang.ASTNode
import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiParser
import com.intellij.lexer.Lexer
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.impl.source.tree.LeafPsiElement
import com.intellij.psi.tree.ICompositeElementType
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.TokenSet
import org.inklang.intellij.lang.InkLanguage
import org.inklang.intellij.lexer.InkLexer
import org.inklang.intellij.lexer.InkTokens
import org.inklang.intellij.psi.InkFile

/**
 * Parser definition for the Ink language.
 */
class InkParserDefinition : ParserDefinition {

    companion object {
        val FILE = IFileElementType(InkLanguage.INSTANCE)

        val WHITESPACES = TokenSet.create(InkTokens.WHITE_SPACE)
        val COMMENTS = TokenSet.create(InkTokens.LINE_COMMENT, InkTokens.BLOCK_COMMENT)
        val STRING_LITERALS = TokenSet.create(InkTokens.STRING_LITERAL)
    }

    override fun createLexer(project: Project?): Lexer = InkLexer()

    override fun createParser(project: Project?): PsiParser = InkParser()

    override fun getFileNodeType(): IFileElementType = FILE

    override fun getCommentTokens(): TokenSet = COMMENTS

    override fun getStringLiteralElements(): TokenSet = STRING_LITERALS

    override fun createElement(node: ASTNode): PsiElement {
        val type = node.elementType
        return if (type is ICompositeElementType) {
            type.createCompositeNode().psi
        } else {
            LeafPsiElement(type, node.text)
        }
    }

    override fun createFile(viewProvider: FileViewProvider): PsiFile = InkFile(viewProvider)
}
