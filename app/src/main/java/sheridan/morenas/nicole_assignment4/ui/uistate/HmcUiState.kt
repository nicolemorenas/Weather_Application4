package sheridan.morenas.nicole_assignment4.ui.uistate

sealed interface HmcUiState {
    object Loaded : HmcUiState

    data class DataLoad (
        val temperature: String,
        val pressure: String,
        val humidity: String,
        val feelsLike: String,
    ) : HmcUiState

    object Loading : HmcUiState
}