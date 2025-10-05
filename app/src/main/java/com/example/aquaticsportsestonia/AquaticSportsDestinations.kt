package com.example.aquaticsportsestonia

import androidx.navigation.NavType
import androidx.navigation.navArgument

interface AquaticSportsDestinations {
    val route : String
}

object Overview : AquaticSportsDestinations {
    override val route = "overview"
}

object SingleCity : AquaticSportsDestinations {
    override val route = "single_city"

    const val ARG_CITY_NAME = "cityName"
    const val ARG_CITY_IMAGE_URL = "cityImageUrl"
    const val ARG_SPORT_IDS = "listOfSports"

    val routeWithArgs = "${route}/{${ARG_CITY_NAME}}/{${ARG_CITY_IMAGE_URL}}?${ARG_SPORT_IDS}={${ARG_SPORT_IDS}}"
//    val routeWithArgs = "${route}/{${ARG_CITY_NAME}}/{${ARG_CITY_IMAGE_URL}}/{${ARG_SPORT_IDS}}"

    val arguments = listOf(
        navArgument("cityName"){
            type = NavType.StringType
        },
        navArgument("cityImageUrl"){
            type = NavType.StringType
        },
        navArgument("listOfSports"){
            type = NavType.IntListType
        }
    )
}