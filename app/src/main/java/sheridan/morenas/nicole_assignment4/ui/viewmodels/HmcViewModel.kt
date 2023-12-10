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
import sheridan.morenas.nicole_assignment4.ui.uistate.HmcUiState
import java.net.URL
import javax.inject.Inject

@HiltViewModel
class HmcViewModel @Inject constructor() : ViewModel() {
    private val _hmcUiState : MutableStateFlow<HmcUiState> = MutableStateFlow(HmcUiState.Loaded)
    val hmcUiState : StateFlow<HmcUiState> get() = _hmcUiState

    fun getData() {
        viewModelScope.launch {
            _hmcUiState.value = HmcUiState.Loading

            val latitude = "43.5890"
            val longitude = "-79.6441"
            val apiKey = "59421e94658293927edeb413e5f6df3c"

            val apiUrl =
                "https://api.openweathermap.org/data/2.5/weather?lat=$latitude&lon=$longitude&appid=$apiKey&units=imperial"

            val json = withContext(Dispatchers.IO) {
                URL(apiUrl).readText()
            }
            val temperature = getHmcData(json, "temp")
            val pressure = getHmcData(json, "pressure")
            val humidity = getHmcData(json, "humidity")
            val feelsLike = getHmcData(json, "feels_like")

            _hmcUiState.value = HmcUiState.DataLoad(temperature, pressure, humidity, feelsLike)
        }
    }
    private fun getHmcData(json: String, key: String): String {
        val data = JSONObject(json)
        val main = data.getJSONObject("main")
        return main.optDouble(key, Double.NaN).toString()
    }
}