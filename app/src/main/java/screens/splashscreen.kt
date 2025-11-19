package screens

import android.content.Intent
import android.util.Log
import android.view.animation.OvershootInterpolator
import androidx.compose.animation.Animatable
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.estimateAnimationDurationMillis
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.example.diseobienchido.MainActivity
import com.example.diseobienchido.R
import kotlinx.coroutines.delay

@Composable
fun splashscreen(){
    val context = LocalContext.current
    val scale = remember { Animatable(0f) }
    LaunchedEffect(true){
    scale.animateTo(
        targetValue = 0.9f,
        animationSpec = tween (
            durationMillis = (800),
            easing={
                OvershootInterpolator(8f)
                    .getInterpolation(it)
            }
    )
    )
        delay(1000L)
        val intent = Intent(
            context,
            MainActivity::class.java
        )
        context.startActivity(intent)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .scale(scale.value),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Image(
            painter = painterResource(R.drawable.helluvabos),
            contentDescription="logo bien chidote"
        )
        Text("Bienvenido",
        style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onError)
        OutlinedButton(onClick = {

          //  Log.d("SplashScreen","click en continuar")
        })
        {
            Text(text = "Continuar",
            style = MaterialTheme.typography.bodyLarge)
        }
    }

}