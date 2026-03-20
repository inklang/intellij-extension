package org.inklang.intellij.file

import com.intellij.openapi.util.IconLoader
import javax.swing.Icon

/**
 * Icons used in the Ink plugin.
 */
object InkIcons {
    @JvmField
    val FILE: Icon = IconLoader.getIcon("/icons/ink.svg", InkIcons::class.java)

    @JvmField
    val FUNCTION: Icon = IconLoader.getIcon("/icons/function.svg", InkIcons::class.java)

    @JvmField
    val CLASS: Icon = IconLoader.getIcon("/icons/class.svg", InkIcons::class.java)

    @JvmField
    val VARIABLE: Icon = IconLoader.getIcon("/icons/variable.svg", InkIcons::class.java)

    @JvmField
    val CONSTANT: Icon = IconLoader.getIcon("/icons/constant.svg", InkIcons::class.java)
}
