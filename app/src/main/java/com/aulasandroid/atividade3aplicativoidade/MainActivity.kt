package com.aulasandroid.atividade3aplicativoidade

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.atividade3aplicativoidade.ui.theme.Atividade3AplicativoIdadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Atividade3AplicativoIdadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        Idades(
                            modifier = Modifier.padding()
                        )
                }
            }
        }
    }
}




@Composable
fun Idades(modifier: Modifier = Modifier) {
    var numero by remember { mutableStateOf(0) }

    var medirIdade = when {
        numero !in 0..99 -> "Idade inválida"
        numero >= 18     -> "Você é maior de idade"
        else             -> "Você é menor de idade"
    }

    Column(
        modifier = modifier.
        fillMaxSize()

    ) {
        Spacer(modifier = Modifier.height(152.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
        ) {
            Text(
                modifier = Modifier.align(Alignment.TopCenter),
                text = "Qual sua idade?",
                fontSize = 30.sp,
                color = Color.Blue
            )
            Text(
                modifier = Modifier.align(Alignment.BottomCenter),
                text = "aperte os botões para informar a sua idade"
            )
        }

        Spacer(modifier = Modifier.height(50.dp))

       Box(
           modifier = Modifier.fillMaxWidth(),
           contentAlignment = Alignment.Center
       ){
           Text(
               text = "$numero",
               fontSize = 30.sp,
               color = Color.Blue
           )
       }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp)

        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { if (numero > 0)numero-- },
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue
                    ),
                    modifier = Modifier
                        .size(75.dp)
                        .align(Alignment.Top)
                ) {
                    Text("-", fontSize = 24.sp)
                }

                Button(
                    onClick = { if (numero < 180) numero++ },
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue
                    ),
                    modifier = Modifier
                        .size(75.dp)
                        .align(Alignment.Bottom),



                    ) {
                    Text("+", fontSize = 24.sp)
                }
            }



        }
        Spacer(modifier = Modifier.height(100.dp))
        Box(
            modifier = Modifier.fillMaxWidth().height(80.dp)
        ){
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "$medirIdade",
                    fontSize = 30.sp,
                    color = Color.Blue
                )
            }
        }
    }

}