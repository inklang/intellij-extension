package org.inklang.intellij.highlighter

import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighter
import com.intellij.openapi.options.colors.AttributesDescriptor
import com.intellij.openapi.options.colors.ColorDescriptor
import com.intellij.openapi.options.colors.ColorSettingsPage
import org.inklang.intellij.file.InkFileType
import javax.swing.Icon

/**
 * Color settings page for configuring Ink syntax highlighting colors.
 */
class InkColorSettingsPage : ColorSettingsPage {

    companion object {
        private val DESCRIPTORS = arrayOf(
            AttributesDescriptor("Keyword", InkSyntaxHighlighter.KEYWORD),
            AttributesDescriptor("String", InkSyntaxHighlighter.STRING),
            AttributesDescriptor("Number", InkSyntaxHighlighter.NUMBER),
            AttributesDescriptor("Boolean", InkSyntaxHighlighter.BOOLEAN),
            AttributesDescriptor("Null", InkSyntaxHighlighter.NULL),
            AttributesDescriptor("Identifier", InkSyntaxHighlighter.IDENTIFIER),
            AttributesDescriptor("Operator", InkSyntaxHighlighter.OPERATOR),
            AttributesDescriptor("Brackets", InkSyntaxHighlighter.BRACKET),
            AttributesDescriptor("Parentheses", InkSyntaxHighlighter.PAREN),
            AttributesDescriptor("Braces", InkSyntaxHighlighter.BRACE),
            AttributesDescriptor("Comment", InkSyntaxHighlighter.COMMENT),
            AttributesDescriptor("Bad character", InkSyntaxHighlighter.BAD_CHARACTER),
        )

        private val DEMO_TEXT = """
// This is a line comment
/* This is a block comment */

// Variable declarations
let count = 0
const PI = 3.14159
let name = "Ink"

// Function declaration
fn factorial(n) {
    if (n <= 1) {
        return 1
    }
    return n * factorial(n - 1)
}

// Class declaration
class Person {
    fn greet() {
        print("Hello")
    }
}

// Control flow
if (count > 0) {
    print("Positive")
} else {
    print("Non-positive")
}

// Loops
for i in 0..10 {
    print(i)
}

while (count < 100) {
    count = count + 1
}

// Operators
let sum = 1 + 2 * 3
let power = 2 ** 10
let range = 0..100
let isEqual = a == b
let logical = (a and b) or (not c)

// Data structures
let numbers = [1, 2, 3, 4, 5]
        """.trimIndent()
    }

    override fun getIcon(): Icon = InkFileType.icon

    override fun getHighlighter(): SyntaxHighlighter = InkSyntaxHighlighter()

    override fun getDemoText(): String = DEMO_TEXT

    override fun getAdditionalHighlightingTagToDescriptorMap(): Map<String, TextAttributesKey> = emptyMap()

    override fun getAttributeDescriptors(): Array<AttributesDescriptor> = DESCRIPTORS

    override fun getColorDescriptors(): Array<ColorDescriptor> = ColorDescriptor.EMPTY_ARRAY

    override fun getDisplayName(): String = "Ink"
}
