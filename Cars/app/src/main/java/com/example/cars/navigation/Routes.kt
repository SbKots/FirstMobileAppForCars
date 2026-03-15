package com.example.cars.navigation

sealed class Route(val route: String) {
    object CarDetail : Route("car_detail/{carId}") {
        fun create(carId: Int): String = "car_detail/$carId"
    }

    object Form : Route("form")
    object Grid : Route("grid")
    object Dynamic : Route("dynamic")

    object BottomHome : Route("bottom_home")
    object BottomCatalog : Route("bottom_catalog")
    object BottomProfile : Route("bottom_profile")
    object BottomMore : Route("bottom_more")
}