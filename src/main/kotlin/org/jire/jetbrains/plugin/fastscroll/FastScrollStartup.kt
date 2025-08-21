package org.jire.jetbrains.plugin.fastscroll

import com.intellij.ide.IdeEventQueue
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.ProjectActivity

class FastScrollStartup : ProjectActivity {

    override suspend fun execute(project: Project) {
        val service = service<FastScrollService>()

        val ideEventQueue = IdeEventQueue.getInstance()
        ideEventQueue.addDispatcher(FastScrollEventDispatcher, service)
    }

}
