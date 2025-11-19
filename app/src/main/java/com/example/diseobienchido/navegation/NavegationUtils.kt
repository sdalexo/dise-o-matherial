package com.example.diseobienchido.navegation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun currentRoute(navController: NavController):String?{
   return navController.currentBackStackEntryAsState().value?.destination?.route
}