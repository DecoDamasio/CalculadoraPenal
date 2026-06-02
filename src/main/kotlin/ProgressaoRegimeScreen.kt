import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProgressaoRegimeScreen() {
    var penaDiasStr by remember { mutableStateOf("") }
    var regimeInicial by remember { mutableStateOf("Regime Fechado") }
    var percentualStr by remember { mutableStateOf("40% - Crimes comuns (primário)") }
    var perfilLivramentoStr by remember { mutableStateOf("Primário com bons antecedentes (1/3)") }

    var expandidoRegime by remember { mutableStateOf(false) }
    var expandidoPercentual by remember { mutableStateOf(false) }
    var expandidoLivramento by remember { mutableStateOf(false) }

    val listaRegimes = listOf("Regime Fechado", "Regime Semiaberto", "Regime Aberto")
    val opcoesPercentuais = mapOf(
        "16% - Crime hediondo (primário)" to 0.16,
        "20% - Crime hediondo (reincidente)" to 0.20,
        "40% - Crimes comuns (primário)" to 0.40,
        "50% - Crimes comuns (reincidente)" to 0.50,
        "60% - Reincidente específico" to 0.60
    )

    val opcoesLivramento = mapOf(
        "Primário com bons antecedentes (1/3)" to (1.0 / 3.0),
        "Reincidente em crime comum (1/2)" to (1.0 / 2.0),
        "Crime Hediondo / Tráfico (2/3)" to (2.0 / 3.0)
    )

    val penaTotalDias = penaDiasStr.toIntOrNull() ?: 0

    // Cálculos dinâmicos
    val multiplicadorProgressao = opcoesPercentuais[percentualStr] ?: 0.40
    val diasProgressao = (penaTotalDias * multiplicadorProgressao).toInt()

    val fracaoLivramento = opcoesLivramento[perfilLivramentoStr] ?: (1.0 / 3.0)
    val diasLivramento = (penaTotalDias * fracaoLivramento).toInt()

    Column(modifier = Modifier.fillMaxSize()) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Text("⚖️", fontSize = 24.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Benefícios da Execução Penal", color = AppCores.ColorLaranjaDestaque, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(32.dp)) {

            // --- COLUNA DA ESQUERDA: ENTRADAS E PROGRESSÃO ---
            Column(modifier = Modifier.weight(1.1f)) {
                Text("Pena total (em dias):", color = AppCores.ColorTextoClaro, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = penaDiasStr,
                    onValueChange = { penaDiasStr = it.filter { c -> c.isDigit() } },
                    placeholder = { Text("Ex: 1825", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, focusedBorderColor = AppCores.ColorLaranjaDestaque, unfocusedBorderColor = Color.DarkGray),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))
                Text("Cálculo 1: Progressão de Regime", color = AppCores.ColorLaranjaDestaque, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Divider(color = Color.DarkGray.copy(alpha = 0.5f), modifier = Modifier.padding(vertical = 6.dp))

                Text("Regime inicial:", color = AppCores.ColorTextoClaro, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = regimeInicial,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth().clickable { expandidoRegime = true },
                        colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, unfocusedBorderColor = Color.DarkGray),
                        trailingIcon = { IconButton(onClick = { expandidoRegime = !expandidoRegime }) { Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = AppCores.ColorLaranjaDestaque) } }
                    )
                    DropdownMenu(expanded = expandidoRegime, onDismissRequest = { expandidoRegime = false }, modifier = Modifier.fillMaxWidth(0.5f).background(AppCores.ColorMenuSuspenso)) {
                        listaRegimes.forEach { regime -> DropdownMenuItem(onClick = { regimeInicial = regime; expandidoRegime = false }) { Text(regime, color = AppCores.ColorTextoClaro) } }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text("Percentual requerido:", color = AppCores.ColorTextoClaro, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = percentualStr,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth().clickable { expandidoPercentual = true },
                        colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, unfocusedBorderColor = Color.DarkGray),
                        trailingIcon = { IconButton(onClick = { expandidoPercentual = !expandidoPercentual }) { Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = AppCores.ColorLaranjaDestaque) } }
                    )
                    DropdownMenu(expanded = expandidoPercentual, onDismissRequest = { expandidoPercentual = false }, modifier = Modifier.fillMaxWidth(0.5f).background(AppCores.ColorMenuSuspenso)) {
                        opcoesPercentuais.keys.forEach { opcao -> DropdownMenuItem(onClick = { percentualStr = opcao; expandidoPercentual = false }) { Text(opcao, color = AppCores.ColorTextoClaro) } }
                    }
                }

                if (penaTotalDias > 0) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Column(modifier = Modifier.fillMaxWidth().background(AppCores.ColorFundoResultado, RoundedCornerShape(6.dp)).border(1.dp, AppCores.ColorBordaResultado, RoundedCornerShape(6.dp)).padding(12.dp)) {
                        Text("TEMPO PARA PROGRESSÃO:", color = AppCores.ColorLaranjaDestaque, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text(text = "$diasProgressao dias cumpridos", color = AppCores.ColorTextoClaro, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // --- COLUNA DA DIREITA: LIVRAMENTO CONDICIONAL ---
            Column(modifier = Modifier.weight(0.9f).border(1.dp, Color.DarkGray.copy(alpha = 0.3f), RoundedCornerShape(8.dp)).background(AppCores.ColorFundoCard).padding(16.dp)) {
                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    Text("🔓", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Cálculo 2: Livramento Condicional", color = AppCores.ColorLaranjaDestaque, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text("Perfil do Apenado (Art. 83 CP):", color = AppCores.ColorTextoClaro, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = perfilLivramentoStr,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth().clickable { expandidoLivramento = true },
                        colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, unfocusedBorderColor = Color.DarkGray),
                        trailingIcon = { IconButton(onClick = { expandidoLivramento = !expandidoLivramento }) { Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = AppCores.ColorLaranjaDestaque) } }
                    )
                    DropdownMenu(expanded = expandidoLivramento, onDismissRequest = { expandidoLivramento = false }, modifier = Modifier.fillMaxWidth(0.4f).background(AppCores.ColorMenuSuspenso)) {
                        opcoesLivramento.keys.forEach { opcao -> DropdownMenuItem(onClick = { perfilLivramentoStr = opcao; expandidoLivramento = false }) { Text(opcao, color = AppCores.ColorTextoClaro) } }
                    }
                }

                if (penaTotalDias > 0) {
                    Spacer(modifier = Modifier.height(24.dp))
                    Column(modifier = Modifier.fillMaxWidth().background(AppCores.ColorFundoResultado, RoundedCornerShape(6.dp)).border(1.dp, AppCores.ColorBordaResultado, RoundedCornerShape(6.dp)).padding(12.dp)) {
                        Text("TEMPO REQUERIDO PARA LIVRAMENTO:", color = AppCores.ColorLaranjaDestaque, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "$diasLivramento dias cumpridos", color = AppCores.ColorTextoClaro, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        "Insira a quantidade de dias da pena no campo ao lado para simular o livramento condicional simultaneamente.",
                        color = AppCores.ColorTextoMutado,
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    )
                }
            }
        }
    }
}