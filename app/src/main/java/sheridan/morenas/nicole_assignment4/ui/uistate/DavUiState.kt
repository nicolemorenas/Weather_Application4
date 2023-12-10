package sheridan.morenas.nicole_assignment4.ui.uistate

sealed interface DavUiState {
    object Loaded : DavUiState

    data class DataLoad (
        val temperature: String,
        val pressure: String,
        val humidity: String,
        val feelsLike: String,
    ) : DavUiState

    object Loading : DavUiState
}