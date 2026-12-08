package com.example.ternakku.uicontroller

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ternakku.R
import com.example.ternakku.uicontroller.route.*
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
                onTambah = { },
                onDetail = { },
                onLogout = { navController.navigate(DestinasiLogin.route) { popUpTo(DestinasiHome.route) { inclusive = true } }
                }
            )
        }
    }
}