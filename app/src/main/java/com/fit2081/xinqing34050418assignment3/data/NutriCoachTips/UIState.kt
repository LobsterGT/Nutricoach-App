package com.fit2081.xinqing34050418assignment3.data.NutriCoachTips

/**
 * A sealed hierarchy describing the state of the text generation.
 */
sealed interface UiState {

    /**
     * Empty state when the screen is first shown
     */
    object Initial : UiState

    /**
     * Still loading
     */
    object Loading : UiState

    /**
     * Text has been generated
     */
    data class Success(val outputText: String) : UiState

    data class SuccessList(val outputList: List<String>) : UiState

    /**
     * There was an error generating text
     */
    data class Error(val errorMessage: String) : UiState
}