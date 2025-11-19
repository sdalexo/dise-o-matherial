package com.example.diseobienchido.models

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AttachMoney
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.RealEstateAgent
import com.example.diseobienchido.navegation.NavScreen
sealed class items_menu_lateral(
    val icon: ImageVector,
    val title:String,
    val ruta:String
) {
    object item_menu_lateral1: items_menu_lateral(
        Icons.Outlined.RealEstateAgent,
        "consulta saldos",
        NavScreen.homeScreen.name
        )
    object item_menu_lateral2: items_menu_lateral(
        Icons.Outlined.CreditCard,
        "pagar tarjetas",
        NavScreen.PagarTargetas.name
    )
    object item_menu_lateral3: items_menu_lateral(
        Icons.Outlined.RealEstateAgent,
        "pagar servicios",
        NavScreen.PagarServicios.name
    )
    object item_menu_lateral4: items_menu_lateral(
        Icons.Outlined.AttachMoney,
        "Transferencias",
        NavScreen.Transferencias.name
    )
}