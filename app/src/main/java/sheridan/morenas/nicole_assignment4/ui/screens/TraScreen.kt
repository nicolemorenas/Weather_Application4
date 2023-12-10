package sheridan.morenas.nicole_assignment4.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sheridan.morenas.nicole_assignment4.ui.common.WeatherBottomBar
import sheridan.morenas.nicole_assignment4.ui.common.WeatherTopBar
import sheridan.morenas.nicole_assignment4.ui.navigation.TraDestination
import sheridan.morenas.nicole_assignment4.ui.uistate.TraUiState
import sheridan.morenas.nicole_assignment4.ui.viewmodels.TraViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TraScreen(
    viewModel: TraViewModel = TraViewModel(),
    onTabPressed: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val traUiState by viewModel.traUiState.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.getData()
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            WeatherTopBar(
                title = stringResource(TraDestination.titleRes),

                canNavigateBack = false,
                scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
            )
        },
        bottomBar = {
            WeatherBottomBar(
                currentRoute = TraDestination.route,
                onTabPressed = onTabPressed
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color.Magenta,
                    modifier = Modifier
                        .size(70.dp)
                )

                Spacer(modifier = Modifier.height(14.dp))

                when (traUiState) {
                    is TraUiState.DataLoad -> {
                        val state = traUiState as TraUiState.DataLoad
                        TraInfoText("Temperature", state.temperature)
                        TraInfoText("Humidity", state.humidity)
                        TraInfoText("Pressure", state.pressure)
                        TraInfoText("Feels Like", state.feelsLike)
                    }

                    is TraUiState.Loading -> {
                        Text("Loading")
                    }

                    else -> {
                        Text("Error")
                    }
                }


            }
        }
    }
}

@Composable
private fun TraInfoText(label: String, value: String) {
    Text(
        text = "$label : $value",
        style = TextStyle(
            color = Color.Magenta,
            fontSize = 20.sp,
            fontFamily = FontFamily.Serif,
        ),
        textAlign = TextAlign.Center
    )
}



