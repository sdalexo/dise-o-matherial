package com.example.diseobienchido.components

import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import com.example.diseobienchido.models.items_bottom_nav
import com.example.diseobienchido.models.items_bottom_nav.*
import com.example.diseobienchido.navegation.currentRoute
@Composable
fun NAvegacionInferior(
    navController: NavHostController
){
    val menu_items = listOf(
        item_bottom_nav1,
        item_bottom_nav2,
        item_bottom_nav3
    )
    BottomAppBar{
        NavigationBar (
            containerColor = MaterialTheme.colorScheme.outlineVariant
        ){
            menu_items.forEach { item->
                val selected = currentRoute(navController) == item.ruta
                NavigationBarItem(
                    selected = selected,
                    onClick = { navController.navigate(item.ruta)},
                    icon={
                        Icon(imageVector = item.icon,
                            contentDescription = item.title)
                    },
                    label = {
                        Text(text = item.title)
                    }
                )
            }
        }
    }
}