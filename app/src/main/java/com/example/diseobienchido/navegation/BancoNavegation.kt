package com.example.diseobienchido.navegation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import screens.*

@Composable
fun nevegationBank(
    navController: NavHostController
){
    NavHost(
        navController = navController,
        startDestination = NavScreen.homeScreen.name
    ){
        composable (NavScreen.homeScreen.name){
            HomeScreen()
        }
        composable(NavScreen.Transferencias.name){
            Transferencias()
        }
        composable(NavScreen.PagarServicios.name){
            Servicios()
        }
        composable(NavScreen.PagarTargetas.name){
            Tarjetas()
        }
    }
}