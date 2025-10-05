package com.example.aquaticsportsestonia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aquaticsportsestonia.ui.overview.OverViewScreen
import com.example.aquaticsportsestonia.ui.singlecity.SingleCityScreen
import com.example.aquaticsportsestonia.ui.singlecity.SingleCityViewModel
import com.example.aquaticsportsestonia.ui.theme.AquaticSportsEstoniaTheme
import dagger.hilt.android.AndroidEntryPoint
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AquaticSportsEstoniaApp()
        }
    }
}

@Composable
fun AquaticSportsEstoniaNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Overview.route,
        modifier = modifier
    ) {
        composable(route = Overview.route) {
            OverViewScreen(
                onCityClick = { city ->
                    navController.navigateToSingleCity(
                        cityName = city.city,
                        cityImageUrl = city.image_url,
                        listOfSports = city.sport_ids
                    )
                }
            )
        }
        composable(
            route = SingleCity.routeWithArgs,
            arguments = SingleCity.arguments
        ) { navBackStackEntry ->
            val singleCityViewModel: SingleCityViewModel = hiltViewModel(navBackStackEntry)
            val cityName = navBackStackEntry.arguments?.getString(SingleCity.ARG_CITY_NAME)
            val cityImageUrl = navBackStackEntry.arguments?.getString(SingleCity.ARG_CITY_IMAGE_URL)

            val sportIdsArray: IntArray? = navBackStackEntry.arguments?.getIntArray(SingleCity.ARG_SPORT_IDS)


            val listOfSports: List<Int> = sportIdsArray?.toList() ?: emptyList()


            SingleCityScreen(
                cityName = cityName,
                cityImageUrl = cityImageUrl,
                listOfSports = listOfSports,
                modifier = modifier,
                viewModel = singleCityViewModel
            )
        }
    }
}

fun NavHostController.navigateSingleTopTo(route: String) =
    this.navigate(route) {
        popUpTo(
            this@navigateSingleTopTo.graph.findStartDestination().id
        ) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }


private fun NavHostController.navigateToSingleCity(
    cityName: String,
    cityImageUrl: String,
    listOfSports: List<Int>
) {
    val encodedUrl = URLEncoder.encode(cityImageUrl, StandardCharsets.UTF_8.toString())

    val sportsQuery = listOfSports.joinToString("&") { "${SingleCity.ARG_SPORT_IDS}=$it" }
    val route = "${SingleCity.route}/$cityName/$encodedUrl?$sportsQuery"

    this.navigateSingleTopTo(route)
}


@Composable
fun AquaticSportsEstoniaApp() {
    AquaticSportsEstoniaTheme {
        val navController = rememberNavController()
        Scaffold { innerPadding ->
            AquaticSportsEstoniaNavHost(
                navController = navController,
                modifier = Modifier
                    .padding(innerPadding)
            )
        }
    }
}