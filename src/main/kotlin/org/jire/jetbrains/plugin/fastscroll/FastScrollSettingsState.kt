package org.jire.jetbrains.plugin.fastscroll

import java.awt.event.MouseWheelEvent

data class FastScrollSettingsState(
    @Volatile var useBlockIncrement: Boolean = true,

    @Volatile var blockIncrementMultiplier: Double = 1.0,
    @Volatile var unitIncrementMultiplier: Double = 20.0,

    @Volatile var requireCtrl: Boolean = true,
    @Volatile var requireAlt: Boolean = false,
    @Volatile var requireShift: Boolean = false,
) {

    fun modifiersMatch(e: MouseWheelEvent): Boolean {
        // All selected modifiers must be held; unselected modifiers are ignored.
        if (requireCtrl && !e.isControlDown) return false
        if (requireAlt && !e.isAltDown) return false
        if (requireShift && !e.isShiftDown) return false

        // If user unchecked all boxes, treat as "no modifier required".
        return true
    }

}
