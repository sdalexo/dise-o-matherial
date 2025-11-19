package screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.diseobienchido.models.*


@Composable
fun HomeScreen(
){
    val lista_items_principal = listOf(
        items_principal.item_principal1,
        items_principal.item_principal2,
        items_principal.item_principal3,
        items_principal.item_principal4,
        items_principal.item_principal5
    )
    LazyColumn (modifier = Modifier.statusBarsPadding()
        .padding(16.dp)){
        items(lista_items_principal){
            item->
                ListItemRow(item)
            HorizontalDivider()
        }
    }
}
@Composable
fun ListItemRow(item:items_principal){
    var masInfo by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier.padding(vertical = 10.dp)
            .animateContentSize(
                animationSpec = tween ( 120,0,LinearEasing )
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Text(text = item.title,
                style= MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f))
            IconButton(onClick = {
                masInfo = !masInfo
            })
            {
                Icon(if(masInfo)Icons.Default.Remove else Icons.Default.Add,
                    contentDescription = "masinformacion")
            }
        }
        if(masInfo){
            Row(){
                Text(text = item.details)
            }
        }
    }

}