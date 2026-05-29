package com.github.johnnysc.practicetdd

sealed interface ReviveUiState {
    data object Initial : ReviveUiState
    data class Secondary(val text: String) : ReviveUiState
}