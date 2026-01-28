package com.example.tarotapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tarotapp.ui.theme.TarotAppTheme
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TarotAppTheme {
                    TarotApp()
                }
            }
        }
    }


@Preview(showBackground = true)
@Composable
fun TarotApp(){
    TarotButtonAndImage(modifier = Modifier.fillMaxSize()
        .wrapContentSize(Alignment.Center))
}

@Composable
fun TarotButtonAndImage(modifier: Modifier = Modifier){
    var resultado by remember { mutableStateOf(1) }

    var imagenTarot = when(resultado){
        1 -> R.drawable.i1
        2 -> R.drawable.i2
        3 -> R.drawable.i3
        4 -> R.drawable.i4
        else -> R.drawable.i5
    }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(imagenTarot),
            contentDescription = "Resultado del tarot"
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {resultado = (1 .. 5).random()}){
            Text(text = "MIRA TU FUTURO")
        }
    }

}