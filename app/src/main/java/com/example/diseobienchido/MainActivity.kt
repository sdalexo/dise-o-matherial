package com.example.diseobienchido
/*import de otras cossilas*/
import screens.splashscreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.diseobienchido.components.MenuLateral
import com.example.diseobienchido.components.NAvegacionInferior
import com.example.diseobienchido.components.TopBar
import com.example.diseobienchido.ui.theme.DiseñoBienChidoTheme
import screens.HomeScreen
import com.example.diseobienchido.navegation.nevegationBank
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiseñoBienChidoTheme {
               // HomeScreen()
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen(){
    val navController = rememberNavController( )
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    MenuLateral(
        navController = navController,
        drawerState=drawerState
    ) {
        Contenido(navController=navController,
            drawerState=drawerState)
    }
}

@Composable
fun Contenido(
    drawerState: DrawerState,
    navController: NavHostController
){
    Scaffold (
        topBar = {
            TopBar(drawerState)
        },
        bottomBar = {
            NAvegacionInferior(navController)
        }
    ){
            padding->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ){
            nevegationBank(navController = navController)
        }
    }
}

