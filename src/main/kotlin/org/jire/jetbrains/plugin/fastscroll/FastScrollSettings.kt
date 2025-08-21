package org.jire.jetbrains.plugin.fastscroll

import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.Service
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.components.service

@State(
    name = "FastScrollSettings",
    storages = [
        Storage("fast-scroll.xml")
    ]
)
@Service(Service.Level.APP)
class FastScrollSettings : PersistentStateComponent<FastScrollSettingsState> {

    @Volatile
    private var state = FastScrollSettingsState()

    override fun getState(): FastScrollSettingsState =
        state

    override fun loadState(s: FastScrollSettingsState) {
        state = s
    }

    companion object {

        val state: FastScrollSettingsState
            get() = service<FastScrollSettings>().state

    }

}
