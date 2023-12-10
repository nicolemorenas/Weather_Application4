import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import sheridan.morenas.nicole_assignment4.ui.navigation.DavDestination
import sheridan.morenas.nicole_assignment4.ui.navigation.HmcDestination
import sheridan.morenas.nicole_assignment4.ui.navigation.TraDestination
import sheridan.morenas.nicole_assignment4.ui.screens.DavScreen
import sheridan.morenas.nicole_assignment4.ui.screens.HmcScreen
import sheridan.morenas.nicole_assignment4.ui.screens.TraScreen
import sheridan.morenas.nicole_assignment4.ui.viewmodels.DavViewModel
import sheridan.morenas.nicole_assignment4.ui.viewmodels.HmcViewModel
import sheridan.morenas.nicole_assignment4.ui.viewmodels.TraViewModel

@Composable
fun TraNavHost(navController: NavHostController) {
    NavHost(navController, startDestination = TraDestination.route) {
        composable(route = TraDestination.route) {
            val viewModel: TraViewModel = hiltViewModel()
            TraScreen(
                viewModel = viewModel,
                onTabPressed = tabNavigate(navController),
            )
        }
        composable(route = HmcDestination.route) {
            val viewModel: HmcViewModel = hiltViewModel()
            HmcScreen(
                viewModel = viewModel,
                onTabPressed = tabNavigate(navController),
            )
        }
        composable(route = DavDestination.route) {
            val viewModel: DavViewModel = hiltViewModel()
            DavScreen(
                viewModel = viewModel,
                onTabPressed = tabNavigate(navController),
            )
        }
    }
}

@Composable
private fun tabNavigate(navController: NavHostController): (String) -> Unit = { route: String ->
    if (route == TraDestination.route) {
        navController.popBackStack(
            route = TraDestination.route, inclusive = false
        )
    } else {
        navController.navigate(route)
    }
}