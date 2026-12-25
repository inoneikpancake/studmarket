package ru.studmarket.app.navigation

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.studmarket.app.data.FakeListingRepository
import ru.studmarket.app.data.ListingRepository
import ru.studmarket.app.ui.components.Tab
import ru.studmarket.app.ui.screens.FeedScreen
import ru.studmarket.app.ui.screens.ListingScreen
import ru.studmarket.app.ui.screens.LoginScreen
import ru.studmarket.app.ui.screens.OnboardingScreen
import ru.studmarket.app.ui.screens.ProfileScreen

@Composable
fun AppNavGraph(
    repository: ListingRepository = FakeListingRepository,
    navController: NavHostController = rememberNavController(),
) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("studmarket", Context.MODE_PRIVATE) }

    val start = remember { if (prefs.getBoolean("onboarded", false)) Routes.LOGIN else Routes.ONBOARDING }

    val favorites = remember { mutableStateListOf<String>() }
    val toggleFavorite: (String) -> Unit = { id -> if (id in favorites) favorites.remove(id) else favorites.add(id) }

    val onTab: (Tab) -> Unit = { tab ->
        when (tab) {
            Tab.FEED -> navController.navigate(Routes.FEED) { popUpTo(Routes.FEED) { inclusive = true }; launchSingleTop = true }
            Tab.PROFILE -> navController.navigate(Routes.PROFILE) { popUpTo(Routes.FEED); launchSingleTop = true }
            Tab.SEARCH -> toast(context, "Поиск с фильтрами — этап 3.6. Сейчас ищи в строке на ленте")
            Tab.CREATE -> toast(context, "Размещение объявления — этап 3.6")
            Tab.FAVORITES -> toast(context, "В избранном: ${favorites.size}. Отдельный экран — этап 3.6")
        }
    }

    NavHost(navController = navController, startDestination = start) {
        composable(Routes.ONBOARDING) {
            OnboardingScreen(onFinish = {
                prefs.edit().putBoolean("onboarded", true).apply()

                navController.navigate(Routes.LOGIN) { popUpTo(Routes.ONBOARDING) { inclusive = true } }
            })
        }
        composable(Routes.LOGIN) {
            LoginScreen(onLogin = {
                navController.navigate(Routes.FEED) { popUpTo(Routes.LOGIN) { inclusive = true } }
            })
        }
        composable(Routes.FEED) {
            FeedScreen(
                listings = repository.getListings(),
                categories = repository.getCategories(),
                favorites = favorites,
                onListingClick = { id -> navController.navigate(Routes.listing(id)) },
                onFavoriteClick = toggleFavorite,
                onTab = onTab,
            )
        }
        composable(
            route = Routes.LISTING,
            arguments = listOf(navArgument("id") { type = NavType.StringType }),
        ) { entry ->
            val id = entry.arguments?.getString("id") ?: ""
            ListingScreen(
                listing = repository.getListing(id),
                isFavorite = id in favorites,
                onFavoriteClick = { toggleFavorite(id) },
                onBack = { navController.popBackStack() },
            )
        }
        composable(Routes.PROFILE) {
            ProfileScreen(
                favoritesCount = favorites.size,
                onTab = onTab,
                onLogout = {
                    navController.navigate(Routes.LOGIN) { popUpTo(0) }
                },
            )
        }
    }
}

private fun toast(context: Context, text: String) = Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
