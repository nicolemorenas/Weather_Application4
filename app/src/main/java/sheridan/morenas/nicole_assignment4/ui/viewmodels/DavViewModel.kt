package sheridan.morenas.nicole_assignment4.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import sheridan.morenas.nicole_assignment4.ui.uistate.DavUiState
import java.net.URL
import javax.inject.Inject

@HiltViewModel
class DavViewModel @Inject constructor() : ViewModel() {
    private val _davUiState : MutableStateFlow<DavUiState> = MutableStateFlow(DavUiState.Loaded)
    val davUiState : StateFlow<DavUiState> get() = _davUiState

    fun getData() {
        viewModelScope.launch {
            _davUiState.value = DavUiState.Loading

            val latitude = "43.7315"
            val longitude = "-79.7624"
            val apiKey = "59421e94658293927edeb413e5f6df3c"

            val apiUrl =
                "https://api.openweathermap.org/data/2.5/weather?lat=$latitude&lon=$longitude&appid=$apiKey&units=imperial"

            val json = withContext(Dispatchers.IO) {
                URL(apiUrl).readText()
            }
            val temperature = getDavData(json, "temp")
            val pressure = getDavData(json, "pressure")
            val humidity = getDavData(json, "humidity")
            val feelsLike = getDavData(json, "feels_like")

            _davUiState.value = DavUiState.DataLoad(temperature, pressure, humidity, feelsLike)
        }
    }

    private fun getDavData(json: String, key: String): String {
        val data = JSONObject(json)
        val main = data.getJSONObject("main")
        return main.optDouble(key, Double.NaN).toString()
    }
}