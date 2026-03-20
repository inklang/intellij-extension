package org.inklang.intellij.templates

import com.intellij.codeInsight.template.impl.DefaultLiveTemplatesProvider

/**
 * Provides live templates for the Ink language.
 */
class InkLiveTemplatesProvider : DefaultLiveTemplatesProvider {
    override fun getDefaultLiveTemplateFiles(): Array<String> = emptyArray()

    override fun getHiddenLiveTemplateFiles(): Array<String> = arrayOf("/liveTemplates/Ink")
}
