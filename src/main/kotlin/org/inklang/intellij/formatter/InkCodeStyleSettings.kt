package org.inklang.intellij.formatter

import com.intellij.application.options.CodeStyleAbstractConfigurable
import com.intellij.application.options.CodeStyleAbstractPanel
import com.intellij.application.options.TabbedLanguageCodeStylePanel
import com.intellij.openapi.options.Configurable
import com.intellij.psi.codeStyle.CodeStyleSettings
import com.intellij.psi.codeStyle.CodeStyleSettingsProvider
import com.intellij.psi.codeStyle.CustomCodeStyleSettings
import org.inklang.intellij.lang.InkLanguage

/**
 * Code style settings for the Ink language.
 */
class InkCodeStyleSettings(container: CodeStyleSettings) :
    CustomCodeStyleSettings("InkCodeStyleSettings", container)

/**
 * Provider for Ink code style settings.
 */
class InkCodeStyleSettingsProvider : CodeStyleSettingsProvider() {

    override fun createCustomSettings(settings: CodeStyleSettings): CustomCodeStyleSettings {
        return InkCodeStyleSettings(settings)
    }

    override fun getConfigurableDisplayName(): String = InkLanguage.INSTANCE.displayName

    override fun createSettingsPage(settings: CodeStyleSettings, originalSettings: CodeStyleSettings): Configurable {
        return object : CodeStyleAbstractConfigurable(settings, originalSettings, InkLanguage.INSTANCE.displayName) {
            override fun createPanel(settings: CodeStyleSettings): CodeStyleAbstractPanel {
                return InkCodeStyleMainPanel(currentSettings, settings)
            }
        }
    }
}

/**
 * Main panel for Ink code style settings.
 */
private class InkCodeStyleMainPanel(
    currentSettings: CodeStyleSettings,
    settings: CodeStyleSettings
) : TabbedLanguageCodeStylePanel(InkLanguage.INSTANCE, currentSettings, settings) {

    override fun initTabs(settings: CodeStyleSettings) {
        addIndentOptionsTab(settings)
        addWrappingAndBracesTab(settings)
        addBlankLinesTab(settings)
    }
}

/**
 * Provider for Ink language code style settings.
 */
class InkLanguageCodeStyleSettingsProvider : com.intellij.psi.codeStyle.LanguageCodeStyleSettingsProvider() {

    override fun getLanguage() = InkLanguage.INSTANCE

    override fun getCodeSample(settingsType: SettingsType): String? {
        return when (settingsType) {
            SettingsType.INDENT_SETTINGS -> INDENT_SAMPLE
            SettingsType.WRAPPING_AND_BRACES_SETTINGS -> WRAPPING_SAMPLE
            SettingsType.BLANK_LINES_SETTINGS -> BLANK_LINES_SAMPLE
            else -> null
        }
    }

    companion object {
        private const val INDENT_SAMPLE = """
fn factorial(n) {
    if (n <= 1) {
        return 1
    }
    return n * factorial(n - 1)
}

class Person {
    let name
    let age

    fn greet() {
        print("Hello, I'm " + this.name)
    }
}
"""

        private const val WRAPPING_SAMPLE = """
fn longFunction(param1, param2, param3, param4, param5) {
    let result = param1 + param2 + param3 + param4 + param5
    return result
}

class VeryLongClassName extends BaseClass {
    fn method() {
        if (condition1 and condition2 and condition3) {
            doSomething()
        }
    }
}
"""

        private const val BLANK_LINES_SAMPLE = """
// Import statements
import math
from "utils" import { helper }

// Class definition
class Calculator {
    fn add(a, b) {
        return a + b
    }

    fn subtract(a, b) {
        return a - b
    }
}

// Main function
fn main() {
    let calc = Calculator()
    print(calc.add(1, 2))
}
"""
    }
}
