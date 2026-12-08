package com.example.ternakku.uicontroller.route

import com.example.ternakku.R

interface DestinasiNavigasi {
    val route: String
    val titleRes: Int
}

object DestinasiLogin : DestinasiNavigasi {
    override val route = "login"
    override val titleRes = R.string.login
}

object DestinasiRegister : DestinasiNavigasi {
    override val route = "register"
    override val titleRes = R.string.register
}

object DestinasiHome : DestinasiNavigasi {
    override val route = "home"
    override val titleRes = R.string.daftar_ternak
}

object DestinasiEntry : DestinasiNavigasi {
    override val route = "entry"
    override val titleRes = R.string.tambah_ternak
}

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    override val titleRes = R.string.detail_ternak
    val routeWithArgs = "$route/{id}"
}

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    override val titleRes = R.string.edit_ternak
    val routeWithArgs = "$route/{id}"
}