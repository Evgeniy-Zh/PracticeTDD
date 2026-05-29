package com.github.johnnysc.practicetdd

class ReviveViewModel(
    private val communication: ReviveCommunication
) {

    init {
        communication.map(ReviveUiState.Initial)
    }

    fun restore(bundle: SaveAndRestore) {
        if (bundle.isEmpty()) return
        communication.map(bundle.restore())
    }

    fun show(text: String) {
        communication.map(ReviveUiState.Secondary(text))
    }

    fun save(bundle: SaveAndRestore) {
        communication.save(bundle)
    }
}