package com.hugodev.calculadorabasica.Calculadora.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hugodev.calculadorabasica.Calculadora.presentation.viewModel.CalculatorViewModel

import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun Calculadora(viewModel: CalculatorViewModel) {
    val resultado = viewModel.resultado.observeAsState("0")
    val ecuacion = viewModel.ecuacion.observeAsState("")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(bottom = 24.dp)
    ) {
        Column(
            modifier  = Modifier.weight(0.1f)
        ) {
            Text(
                text = "Calculadora, aquí pondre funcionalidades a guturo",
                color = Color.White,
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.9f)
                .padding(horizontal = 24.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = ecuacion.value,
                color = Color.Gray,
                fontSize = 28.sp,
                maxLines = 2,
                lineHeight = 34.sp,
                textAlign = TextAlign.End
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = resultado.value,
                color = Color.White,
                fontSize = 72.sp,
                fontWeight = FontWeight.Light,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val buttonRows = listOf(
                listOf("C", "<+", "%", "/"),
                listOf("7", "8", "9", "*"),
                listOf("4", "5", "6", "-"),
                listOf("1", "2", "3", "+"),
                listOf("±", "0", ".", "=")
            )

            buttonRows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    row.forEach { char ->
                        CalculatorButton(
                            text = char,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                when (char) {
                                    "C" -> viewModel.limpiar()
                                    "=" -> viewModel.calcular()
                                    "<+" -> viewModel.borrarUltimo()
                                    in listOf("+", "-", "*", "/") -> viewModel.presionarOperacion(char)
                                    else -> if(char != "±" && char != "%") viewModel.presionarNumero(char)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isOperator = text in listOf("/", "*", "-", "+", "=")
    val isSpecial = text in listOf("C", "<+", "%")

    val contentColor = when {
        isOperator || isSpecial -> Color(0xFFE47025)
        else -> Color.White
    }

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (text == "=") {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFE47025), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = text, color = Color.White, fontSize = 32.sp)
            }
        } else {
            Text(
                text = when(text) {
                    "*" -> "×"
                    "/" -> "÷"
                    "<+" -> "⌫"
                    else -> text
                },
                color = contentColor,
                fontSize = 30.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ContadorPreview() {
    Calculadora(viewModel = CalculatorViewModel())
}