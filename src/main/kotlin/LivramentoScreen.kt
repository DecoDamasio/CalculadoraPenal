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
fun LivramentoCondicionalScreen() {
    var penaDiasStr by remember { mutableStateOf("") }
    var perfilReu by remember { mutableStateOf("Primário com bons antecedentes (1/3)") }
    var expandidoPerfil by remember { mutableStateOf(false) }

    val opcoesPerfil = mapOf(
        "Primário com bons antecedentes (1/3)" to (1.0 / 3.0),
        "Reincidente em crime comum (1/2)" to (1.0 / 2.0),
        "Crime Hediondo / Tráfico / Terrorismo (2/3)" to (2.0 / 3.0)
    )

    val penaTotalDias = penaDiasStr.toIntOrNull() ?: 0
    val fracao = opcoesPerfil[perfilReu] ?: (1.0 / 3.0)
    val diasNecessarios = (penaTotalDias * fracao).toInt()

    Column(modifier = Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("🔓", fontSize = 24.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Cálculo de Livramento Condicional", color = AppCores.ColorLaranjaDestaque, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(32.dp)) {
            Column(modifier = Modifier.weight(1.2f)) {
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

                Text("Requisitos/Perfil do Apenado:", color = AppCores.ColorTextoClaro, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = perfilReu,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth().clickable { expandidoPerfil = true },
                        colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, unfocusedBorderColor = Color.DarkGray),
                        trailingIcon = { IconButton(onClick = { expandidoPerfil = !expandidoPerfil }) { Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = AppCores.ColorLaranjaDestaque) } }
                    )
                    DropdownMenu(expanded = expandidoPerfil, onDismissRequest = { expandidoPerfil = false }, modifier = Modifier.fillMaxWidth(0.5f).background(AppCores.ColorMenuSuspenso)) {
                        opcoesPerfil.keys.forEach { opcao -> DropdownMenuItem(onClick = { perfilReu = opcao; expandidoPerfil = false }) { Text(opcao, color = AppCores.ColorTextoClaro) } }
                    }
                }

                if (penaTotalDias > 0) {
                    Spacer(modifier = Modifier.height(24.dp))
                    Column(modifier = Modifier.fillMaxWidth().background(AppCores.ColorFundoResultado, RoundedCornerShape(6.dp)).border(1.dp, AppCores.ColorBordaResultado, RoundedCornerShape(6.dp)).padding(16.dp)) {
                        Text("TEMPO MÍNIMO PARA PEDIR O LIVRAMENTO:", color = AppCores.ColorLaranjaDestaque, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Falta cumprir $diasNecessarios dias de pena", color = AppCores.ColorTextoClaro, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Painel informativo lateral
            Column(modifier = Modifier.weight(0.8f).border(1.dp, AppCores.ColorAvisoBorda, RoundedCornerShape(8.dp)).background(AppCores.ColorFundoResultado.copy(alpha = 0.5f)).padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = AppCores.ColorLaranjaDestaque, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Regras do Art. 83 do CP", color = AppCores.ColorLaranjaDestaque, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("• Não cabe livramento para reincidentes específicos em crimes hediondos com resultado morte.\n\n• Exige bom comportamento, desempenho no trabalho atribuído e aptidão para prover à própria subsistência.", color = AppCores.ColorTextoClaro, fontSize = 12.sp, lineHeight = 18.sp)
            }
        }
    }
}