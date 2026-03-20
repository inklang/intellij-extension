package org.inklang.intellij.lang

import com.intellij.lang.Language

/**
 * The Ink programming language definition.
 */
class InkLanguage private constructor() : Language("Ink") {

    companion object {
        @JvmStatic
        val INSTANCE = InkLanguage()
    }

    override fun isCaseSensitive(): Boolean = true

    override fun getDisplayName(): String = "Ink"

    override fun getMimeTypes(): Array<String> = arrayOf("text/x-ink")
}
