package com.example.diseobienchido.models

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AttachMoney
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.PriceCheck
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.diseobienchido.navegation.NavScreen

sealed class items_bottom_nav (
    val icon: ImageVector,
    val title:String,
    val ruta:String
){
    object item_bottom_nav1:items_bottom_nav(
        Icons.Outlined.AttachMoney,
        title = "Transferencias",
        NavScreen.Transferencias.name
        )
    object item_bottom_nav2:items_bottom_nav(
        Icons.Outlined.PriceCheck,
        title = "Services",
        NavScreen.PagarServicios.name
    )
    object item_bottom_nav3:items_bottom_nav(
        Icons.Outlined.CreditCard,
        title = "Tarjetas",
        NavScreen.PagarTargetas.name
    )
    }