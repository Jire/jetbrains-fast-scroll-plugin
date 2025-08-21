package org.jire.jetbrains.plugin.fastscroll

import com.intellij.openapi.options.BoundConfigurable
import com.intellij.openapi.ui.DialogPanel
import com.intellij.ui.components.JBCheckBox
import com.intellij.ui.dsl.builder.BottomGap
import com.intellij.ui.dsl.builder.Cell
import com.intellij.ui.dsl.builder.bindSelected
import com.intellij.ui.dsl.builder.bindValue
import com.intellij.ui.dsl.builder.panel
import com.intellij.ui.dsl.builder.selected
import com.intellij.ui.layout.not
import org.jire.jetbrains.plugin.fastscroll.FastScrollSettings.Companion.state

class FastScrollConfigurable : BoundConfigurable("Fast-Scroll") {

    override fun createPanel(): DialogPanel = panel {
        panel {
            group("Increment", false) {
                lateinit var useBlockIncrement: Cell<JBCheckBox>
                row {
                    useBlockIncrement = checkBox("Use block increment")
                        .applyToComponent {
                            toolTipText = "Enable to match Eclipse."
                        }
                        .bindSelected(state::useBlockIncrement)
                    rowComment("Scrolls by the block increment instead of the unit increment.")
                    bottomGap(BottomGap.SMALL)
                }

                row {
                    spinner(1.0..20.0, 0.1)
                        .applyToComponent {
                            toolTipText = "Set to 1 to match Eclipse."
                        }
                        .bindValue(state::blockIncrementMultiplier)
                    comment("The block increment multiplier.")
                }.visibleIf(useBlockIncrement.selected)
                row {
                    spinner(1.0..100.0, 1.0)
                        .bindValue(state::unitIncrementMultiplier)
                    comment("The unit increment multiplier.")
                }.visibleIf(useBlockIncrement.selected.not())
            }

            @Suppress("DialogTitleCapitalization")
            group("Required Modifier(s) to Trigger", false) {
                row {
                    checkBox("Ctrl")
                        .bindSelected(state::requireCtrl)
                    checkBox("Alt")
                        .bindSelected(state::requireAlt)
                    checkBox("Shift")
                        .bindSelected(state::requireShift)

                    rowComment("If no modifiers are selected, it will always be enabled.")
                }
            }
        }
    }

}
