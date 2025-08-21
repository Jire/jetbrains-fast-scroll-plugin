package org.jire.jetbrains.plugin.fastscroll

import com.intellij.ide.IdeEventQueue
import com.intellij.util.ui.UIUtil
import java.awt.AWTEvent
import java.awt.Component
import java.awt.event.MouseWheelEvent
import javax.swing.JScrollBar
import javax.swing.JScrollPane
import javax.swing.JViewport
import javax.swing.SwingUtilities

object FastScrollEventDispatcher : IdeEventQueue.EventDispatcher {

    override fun dispatch(e: AWTEvent): Boolean {
        if (e !is MouseWheelEvent) return false
        if (e.isConsumed) return false

        val state = FastScrollSettings.state
        if (!state.modifiersMatch(e)) return false

        val preciseWheelRotation = e.preciseWheelRotation
        val rotation =
            if (preciseWheelRotation == 0.0)
                e.wheelRotation.toDouble()
            else
                preciseWheelRotation
        if (rotation == 0.0) return false // no scroll

        val component = e.component ?: return false

        val target = UIUtil.getDeepestComponentAt(component, e.x, e.y) ?: return false

        val scrollBar = target.findScrollBar(e.isShiftDown) ?: return false

        e.consume()

        val useBlockIncrement = state.useBlockIncrement
        val direction = if (rotation < 0) -1 else 1
        val increment =
            if (useBlockIncrement) scrollBar.getBlockIncrement(direction)
            else scrollBar.getUnitIncrement(direction)
        val multiplier =
            if (useBlockIncrement) state.blockIncrementMultiplier
            else state.unitIncrementMultiplier
        val valueIncrement = increment * rotation * multiplier
        scrollBar.value += valueIncrement.toInt()
        return true
    }

    private inline fun <reified T : Component> Component.ancestor(): T? =
        SwingUtilities.getAncestorOfClass(T::class.java, this) as? T

    private fun Component.nearestScrollPane(): JScrollPane? =
        when (this) {
            is JScrollPane -> this
            is JViewport -> ancestor<JScrollPane>()
            else -> ancestor<JScrollPane>()
        }

    private fun Component.findScrollBar(preferHorizontal: Boolean = false): JScrollBar? {
        val sp = nearestScrollPane() ?: return null
        val v = sp.verticalScrollBar
        val h = sp.horizontalScrollBar
        return if (preferHorizontal)
            (h?.takeIf { it.isVisible } ?: v)
        else
            (v?.takeIf { it.isVisible } ?: h)
    }

}
