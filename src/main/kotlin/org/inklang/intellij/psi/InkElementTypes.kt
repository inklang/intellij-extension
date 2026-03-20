package org.inklang.intellij.psi

import com.intellij.lang.ASTNode
import com.intellij.psi.impl.source.tree.CompositePsiElement
import com.intellij.psi.tree.IElementType
import com.intellij.psi.tree.ICompositeElementType
import org.inklang.intellij.lang.InkLanguage

/**
 * Element type for composite PSI elements in the Ink language.
 */
class InkElementType(debugName: String) : IElementType(debugName, InkLanguage.INSTANCE), ICompositeElementType {

    override fun createCompositeNode(): ASTNode {
        return InkCompositeElement(this)
    }
}

/**
 * Composite PSI element for Ink.
 */
class InkCompositeElement(type: IElementType) : CompositePsiElement(type) {
    override fun toString(): String = "Ink:${elementType}"
}

/**
 * PSI element types for Ink.
 */
object InkElementTypes {
    @JvmField val BLOCK = InkElementType("BLOCK")
}
