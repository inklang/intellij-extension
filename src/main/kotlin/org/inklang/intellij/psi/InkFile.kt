package org.inklang.intellij.psi

import com.intellij.extapi.psi.PsiFileBase
import com.intellij.openapi.fileTypes.FileType
import com.intellij.psi.FileViewProvider
import org.inklang.intellij.file.InkFileType
import org.inklang.intellij.lang.InkLanguage

/**
 * PSI file representation for Ink source files.
 */
class InkFile(viewProvider: FileViewProvider) : PsiFileBase(viewProvider, InkLanguage.INSTANCE) {

    override fun getFileType(): FileType = InkFileType

    override fun toString(): String = "Ink File"
}
