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
import sheridan.morenas.nicole_assignment4.ui.uistate.TraUiState
import java.net.URL
import javax.inject.Inject

@HiltViewModel
class TraViewModel @Inject constructor() : ViewModel() {
    private val _traUiState: MutableStateFlow<TraUiState> = MutableStateFlow(TraUiState.Loaded)
    val traUiState: StateFlow<TraUiState> get() = _traUiState

    fun getData() {
        viewModelScope.launch {
            _traUiState.value = TraUiState.Loading

            val latitude = "43.4675"
            val longitude = "-79.6877"
            val apiKey = "59421e94658293927edeb413e5f6df3c"

            val apiUrl =
                "https://api.openweathermap.org/data/2.5/weather?lat=$latitude&lon=$longitude&appid=$apiKey&units=imperial"

            val json = withContext(Dispatchers.IO) {
                URL(apiUrl).readText()
            }

            val temperature = getTraData(json, "temp")
            val pressure = getTraData(json, "pressure")
            val humidity = getTraData(json, "humidity")
            val feelsLike = getTraData(json, "feels_like")

            _traUiState.value = TraUiState.DataLoad(temperature, pressure, humidity, feelsLike)
        }
    }
    private fun getTraData(json: String, key: String): String {
        val data = JSONObject(json)
        val main = data.getJSONObject("main")
        return main.optDouble(key, Double.NaN).toString()
    }
}
