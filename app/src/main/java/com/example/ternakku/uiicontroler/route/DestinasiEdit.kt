import com.example.ternakku.R
import com.example.ternakku.uicontroller.route.DestinasiNavigasi

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    override val titleRes = R.string.edit_ternak
    val routeWithArgs = "$route/{id}"
}