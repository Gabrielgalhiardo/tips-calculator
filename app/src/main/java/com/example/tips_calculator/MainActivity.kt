package com.example.tips_calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.sp
import com.example.tips_calculator.ui.theme.TipscalculatorTheme
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipscalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Image(
                        painter = painterResource(id = R.drawable.aranha),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )

                    CalculateTips(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.3f))
                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun CalculateTips(modifier: Modifier = Modifier) {
    var valorTextField by remember{mutableStateOf("")}
    var porcentagemField by remember{ mutableStateOf("") }
    Column(
        modifier = modifier
            .padding(horizontal = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        TipText(text = stringResource(R.string.calcular_gorjeta))

        TextFildEdited(
            value = valorTextField,
            onValueChange = {valorTextField = it},
            label = stringResource(R.string.total_da_conta),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        TextFildEdited(
            value = porcentagemField,
            onValueChange = {porcentagemField = it},
            label = stringResource(R.string.valor_da_taxa),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )
        PriceTipText(
            text = (stringResource(R.string.valor_da_gorjeta, calculateTip(valorTextField.toDoubleOrNull() ?: 0.0, porcentagemField.toDoubleOrNull() ?: 0.0)))
        )


    }

}

@Composable
fun TextFildEdited(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String,
    keyboardOptions: KeyboardOptions
){
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth(),
        label = {Text(label)},
        singleLine = true,
        keyboardOptions = keyboardOptions


    )
}

@Composable
fun TipText(text: String) {
    Column{
        Text(
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 35.sp,
            textAlign = TextAlign.Left,
            modifier = Modifier
                .padding(bottom = 20.dp)
                .fillMaxWidth(),
            color = Color(0xFFB60000),
            text = text
        )
    }
}

@Composable
fun PriceTipText(text: String) {
    Column{
        Text(
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 35.sp,
            color = Color(0xFFFB8C00),
            text = text
        )
    }
}

private fun calculateTip(valorDaConta: Double, porcentagem: Double = 15.0):String{
    val gorjeta = valorDaConta * (porcentagem / 100)
    return NumberFormat.getCurrencyInstance().format(gorjeta)
}
