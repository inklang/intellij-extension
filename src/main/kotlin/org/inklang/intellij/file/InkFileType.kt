package org.inklang.intellij.file

import com.intellij.openapi.fileTypes.LanguageFileType
import org.inklang.intellij.lang.InkLanguage
import javax.swing.Icon

/**
 * File type definition for Ink source files (.ink).
 */
object InkFileType : LanguageFileType(InkLanguage.INSTANCE) {

    override fun getName(): String = "Ink"

    override fun getDescription(): String = "Ink source file"

    override fun getDefaultExtension(): String = "ink"

    override fun getIcon(): Icon = InkIcons.FILE
}
