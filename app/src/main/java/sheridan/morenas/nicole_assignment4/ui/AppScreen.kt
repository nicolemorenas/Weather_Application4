import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController


@Composable
fun AppScreen(navController: NavHostController = rememberNavController()) {
    TraNavHost(navController = navController)
}