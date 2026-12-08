package com.example.ternakku.uiicontroler.route
import com.example.ternakku.R
import com.example.ternakku.uicontroller.route.DestinasiNavigasi

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    override val titleRes = R.string.detail_ternak
    val routeWithArgs = "$route/{id}"
}