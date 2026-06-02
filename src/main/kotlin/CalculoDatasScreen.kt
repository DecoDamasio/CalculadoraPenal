import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

@Composable
fun CalculoDatasScreen() {
    var dataInicioStr by remember { mutableStateOf("") }
    var prazoDiasStr by remember { mutableStateOf("") }

    // Formato de exibição brasileiro
    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

    // Tenta calcular a data final dinamicamente se os dados forem válidos
    val dataFinalCalculada = remember(dataInicioStr, prazoDiasStr) {
        try {
            val dias = prazoDiasStr.toLongOrNull()
            if (dataInicioStr.length == 10 && dias != null) {
                val dataValida = LocalDate.parse(dataInicioStr, formatter)
                dataValida.plusDays(dias).format(formatter)
            } else null
        } catch (e: DateTimeParseException) {
            null
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("📅", fontSize = 24.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Cálculo de Datas e Prazos", color = AppCores.ColorLaranjaDestaque, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(32.dp)) {
            // --- Formulário de Inputs (Esquerda) ---
            Column(modifier = Modifier.weight(1.2f)) {
                Text("Data de início:", color = AppCores.ColorTextoClaro, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = dataInicioStr,
                    onValueChange = { input ->
                        // Máscara simples para auto-completar dd/mm/aaaa
                        val limpo = input.filter { it.isDigit() }
                        dataInicioStr = when {
                            limpo.length >= 8 -> "${limpo.substring(0, 2)}/${limpo.substring(2, 4)}/${limpo.substring(4, 8)}"
                            limpo.length >= 4 -> "${limpo.substring(0, 2)}/${limpo.substring(2, 4)}/${limpo.substring(4)}"
                            limpo.length >= 2 -> "${limpo.substring(0, 2)}/${limpo.substring(2)}"
                            else -> limpo
                        }
                    },
                    placeholder = { Text("dd/mm/aaaa", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = AppCores.ColorTextoClaro,
                        focusedBorderColor = AppCores.ColorLaranjaDestaque,
                        unfocusedBorderColor = Color.DarkGray
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text("Prazo (em dias):", color = AppCores.ColorTextoClaro, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = prazoDiasStr,
                    onValueChange = { prazoDiasStr = it.filter { c -> c.isDigit() } },
                    placeholder = { Text("Ex: 365", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = AppCores.ColorTextoClaro,
                        focusedBorderColor = AppCores.ColorLaranjaDestaque,
                        unfocusedBorderColor = Color.DarkGray
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )

                // Bloco Dinâmico de Resultado
                if (dataFinalCalculada != null) {
                    Spacer(modifier = Modifier.height(24.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(AppCores.ColorFundoResultado, RoundedCornerShape(6.dp))
                            .border(1.dp, AppCores.ColorBordaResultado, RoundedCornerShape(6.dp))
                            .padding(16.dp)
                    ) {
                        Text("DATA FINAL PREVISTA:", color = AppCores.ColorLaranjaDestaque, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = dataFinalCalculada, color = AppCores.ColorTextoClaro, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // --- Painel Lateral de Prazos Processuais (Direita) ---
            Column(
                modifier = Modifier
                    .weight(0.8f)
                    .border(1.dp, AppCores.ColorAvisoBorda, RoundedCornerShape(8.dp))
                    .background(AppCores.ColorFundoResultado.copy(alpha = 0.5f))
                    .padding(20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = AppCores.ColorLaranjaDestaque, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Prazos Processuais Comuns", color = AppCores.ColorLaranjaDestaque, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(16.dp))

                val prazosInfo = listOf(
                    "Recurso em sentido estrito:" to "5 dias",
                    "Apelação:" to "5 dias",
                    "Embargos de declaração:" to "2 dias",
                    "Carta testemunhável:" to "48 horas",
                    "Prisão temporária:" to "5 dias (prorrogável por mais 5)",
                    "Prisão preventiva:" to "Sem prazo fixo (necessita revisão periódica)"
                )

                prazosInfo.forEach { (titulo, tempo) ->
                    Column(modifier = Modifier.padding(vertical = 6.dp)) {
                        Row {
                            Text(text = titulo, color = AppCores.ColorLaranjaDestaque, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = tempo, color = AppCores.ColorTextoClaro, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}