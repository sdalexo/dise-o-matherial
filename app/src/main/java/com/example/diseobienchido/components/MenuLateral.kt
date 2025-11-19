package com.example.diseobienchido.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.diseobienchido.models.items_menu_lateral
import com.example.diseobienchido.navegation.currentRoute
import kotlinx.coroutines.launch
import com.example.diseobienchido.R

@Composable
fun MenuLateral(
    navController: NavHostController,
    drawerState: DrawerState,
    contenido:@Composable ()-> Unit
){
    val scope = rememberCoroutineScope()
    val menu_items = listOf(
        items_menu_lateral.item_menu_lateral1,
        items_menu_lateral.item_menu_lateral2,
        items_menu_lateral.item_menu_lateral3,
        items_menu_lateral.item_menu_lateral4,
    )
    ModalNavigationDrawer(
        drawerState =drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Image(
                    modifier = Modifier.fillMaxWidth(),
                    painter = painterResource(R.drawable.pagartar),
                    contentDescription = null
                )
                menu_items.forEach { element->
                    NavigationDrawerItem(
                        modifier = Modifier
                            .padding(10.dp),
                        icon={
                            Icon(element.icon,null )
                        },
                        label = { Text(element.title) },
                        selected =  currentRoute(navController)==element.ruta,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(element.ruta )

                        }
                    )
                }
            }
        }
    ) {
        contenido()
    }
}