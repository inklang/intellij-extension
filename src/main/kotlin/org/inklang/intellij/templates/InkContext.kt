package org.inklang.intellij.templates

import com.intellij.codeInsight.template.TemplateActionContext
import com.intellij.codeInsight.template.TemplateContextType
import org.inklang.intellij.lang.InkLanguage

/**
 * Live template context for the Ink language.
 */
class InkContext : TemplateContextType("LECTERN", "Ink") {

    override fun isInContext(templateActionContext: TemplateActionContext): Boolean {
        return templateActionContext.file.language == InkLanguage.INSTANCE
    }
}
