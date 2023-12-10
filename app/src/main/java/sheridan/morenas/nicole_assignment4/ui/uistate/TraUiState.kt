package sheridan.morenas.nicole_assignment4.ui.uistate

sealed interface TraUiState {
    object Loaded : TraUiState

    data class DataLoad (
        val temperature: String,
        val pressure: String,
        val humidity: String,
        val feelsLike: String,
    ) : TraUiState

    object Loading : TraUiState
}