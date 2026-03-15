package com.example.cars.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.example.cars.data.SampleData
import com.example.cars.navigation.Route
import com.example.cars.ui.screens.BottomHomeScreen
import com.example.cars.ui.screens.CarDetailScreen
import com.example.cars.ui.screens.CarListScreen
import com.example.cars.ui.screens.DynamicScreen
import com.example.cars.ui.screens.FormScreen
import com.example.cars.ui.screens.GridScreen
import com.example.cars.ui.screens.MoreScreen
import com.example.cars.ui.screens.ProfileScreen
import com.example.cars.ui.screens.SheetScreen

data class BottomItem(
    val label: String,
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot() {
    val navController = rememberNavController()

    var showDialog by rememberSaveable { mutableStateOf(false) }
    var showSheet by rememberSaveable { mutableStateOf(false) }

    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route

    val showBottomBar = when (currentRoute) {
        Route.BottomHome.route,
        Route.BottomCatalog.route,
        Route.BottomProfile.route,
        Route.BottomMore.route -> true
        else -> false
    }

    val title = when (currentRoute) {
        Route.BottomHome.route -> "Главная"
        Route.BottomCatalog.route -> "Каталог"
        Route.BottomProfile.route -> "Профиль"
        Route.BottomMore.route -> "Ещё"
        Route.Form.route -> "Форма заявки"
        Route.Grid.route -> "Сетка машин"
        Route.Dynamic.route -> "Настройки"
        else -> "Автосалон"
    }

    val bottomItems = listOf(
        BottomItem("Главная", Route.BottomHome.route, Icons.Default.Home),
        BottomItem("Каталог", Route.BottomCatalog.route, Icons.Default.DirectionsCar),
        BottomItem("Профиль", Route.BottomProfile.route, Icons.Default.Person),
        BottomItem("Ещё", Route.BottomMore.route, Icons.Default.Settings)
    )

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("OK")
                }
            },
            title = { Text("Информация") },
            text = { Text("Добро пожаловать в приложение автосалона.") }
        )
    }

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false }
        ) {
            SheetScreen(
                text = "Здесь можно разместить дополнительную информацию об автосалоне, акциях или контактах.",
                onClose = { showSheet = false }
            )
        }
    }

    MainContent(
        navController = navController,
        title = title,
        showBottomBar = showBottomBar,
        bottomItems = bottomItems,
        currentRoute = currentRoute,
        onOpenDialog = { showDialog = true },
        onOpenSheet = { showSheet = true }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContent(
    navController: NavHostController,
    title: String,
    showBottomBar: Boolean,
    bottomItems: List<BottomItem>,
    currentRoute: String?,
    onOpenDialog: () -> Unit,
    onOpenSheet: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (navController.previousBackStackEntry != null) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                        }
                    }
                },
                actions = {
                    IconButton(onClick = onOpenDialog) {
                        Icon(Icons.Default.Info, contentDescription = "Информация")
                    }
                    IconButton(onClick = onOpenSheet) {
                        Icon(Icons.Default.Menu, contentDescription = "Меню")
                    }
                }
            )
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomItems.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.BottomHome.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Route.BottomHome.route) {
                BottomHomeScreen()
            }

            composable(Route.BottomCatalog.route) {
                CarListScreen(
                    cars = SampleData.cars,
                    onCarClick = { carId ->
                        navController.navigate(Route.CarDetail.create(carId))
                    }
                )
            }

            composable(Route.BottomProfile.route) {
                ProfileScreen()
            }

            composable(Route.BottomMore.route) {
                MoreScreen(
                    onFormClick = { navController.navigate(Route.Form.route) },
                    onGridClick = { navController.navigate(Route.Grid.route) },
                    onDynamicClick = { navController.navigate(Route.Dynamic.route) },
                    onResetToStart = {
                        navController.navigate(Route.BottomHome.route) {
                            popUpTo(Route.BottomHome.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(
                route = Route.CarDetail.route,
                arguments = listOf(navArgument("carId") { type = NavType.IntType }),
                deepLinks = listOf(
                    navDeepLink {
                        uriPattern = "myapp://car/{carId}"
                    }
                )
            ) { backStackEntry ->
                val carId = backStackEntry.arguments?.getInt("carId") ?: 1
                val car = SampleData.cars.first { it.id == carId }

                val isLandscape =
                    LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

                CarDetailScreen(
                    car = car,
                    isLandscape = isLandscape
                )
            }

            composable(Route.Form.route) {
                FormScreen()
            }

            composable(Route.Grid.route) {
                GridScreen(cars = SampleData.cars)
            }

            composable(Route.Dynamic.route) {
                DynamicScreen()
            }
        }
    }
}