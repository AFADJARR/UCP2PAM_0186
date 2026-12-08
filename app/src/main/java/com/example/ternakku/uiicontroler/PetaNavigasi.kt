package com.example.ternakku.uicontroller
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.uiicontroler.route.DestinasiDetail
import com.example.ternakku.uiicontroler.route.DestinasiEntry
import com.example.ternakku.uiicontroler.route.DestinasiHome
import com.example.ternakku.uiicontroler.route.DestinasiLogin
import com.example.ternakku.uiicontroler.route.DestinasiRegister
import com.example.ternakku.view.HalamanDetail
import com.example.ternakku.view.HalamanEdit
import com.example.ternakku.view.HalamanEntry
import com.example.ternakku.view.HalamanHome
import com.example.ternakku.view.HalamanLogin
import com.example.ternakku.view.HalamanRegister

@Composable
fun PetaNavigasi() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = DestinasiLogin.route) {
        composable(DestinasiLogin.route) {
            HalamanLogin(
                onSukses = {
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiLogin.route) { inclusive = true }
                    }
                },
                onRegister = { navController.navigate(DestinasiRegister.route) }
            )
        }
        composable(DestinasiRegister.route) {
            HalamanRegister(
                onSukses = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }
        composable(DestinasiHome.route) {
            HalamanHome(
                onTambah = { navController.navigate(DestinasiEntry.route) },
                onDetail = { id -> navController.navigate("${DestinasiDetail.route}/$id") },
                onLogout = { navController.navigate(DestinasiLogin.route) { popUpTo(DestinasiHome.route) { inclusive = true } }
                }
            )
        }
        composable(DestinasiEntry.route) {
            HalamanEntry(onBack = { navController.popBackStack() })
        }
        composable(
            DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            HalamanDetail(
                onBack = { navController.popBackStack() },
                onEdit = { id -> navController.navigate("${DestinasiEdit.route}/$id") }
            )
        }
        composable(
            DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            HalamanEdit(onBack = { navController.popBackStack() })
        }
    }
}