import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculadoraPenalScreen() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
        // Bloco Esquerdo: Dias -> Anos e Meses
        Column(
            modifier = Modifier.weight(1f).border(1.dp, Color.DarkGray.copy(alpha = 0.2f), RoundedCornerShape(8.dp)).padding(20.dp)
        ) {
            var totalDiasStr by remember { mutableStateOf("21") }
            val totalDias = totalDiasStr.toIntOrNull() ?: 0
            val anos = totalDias / DIAS_ANO
            val restoAnos = totalDias % DIAS_ANO
            val meses = restoAnos / DIAS_MES
            val dias = restoAnos % DIAS_MES

            Text("👉 Dias → Anos e Meses", color = AppCores.ColorLaranjaDestaque, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Total de dias:", color = AppCores.ColorTextoClaro, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = totalDiasStr,
                onValueChange = { totalDiasStr = it.filter { c -> c.isDigit() } },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, focusedBorderColor = AppCores.ColorLaranjaDestaque, unfocusedBorderColor = Color.DarkGray),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(24.dp))
            Column(modifier = Modifier.fillMaxWidth().background(AppCores.ColorFundoResultado, RoundedCornerShape(6.dp)).border(1.dp, AppCores.ColorBordaResultado, RoundedCornerShape(6.dp)).padding(16.dp)) {
                Text("RESULTADO:", color = AppCores.ColorLaranjaDestaque, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "$anos anos, $meses meses, $dias dias", color = AppCores.ColorTextoClaro, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Bloco Direito: Anos e Meses -> Dias
        Column(
            modifier = Modifier.weight(1f).border(1.dp, Color.DarkGray.copy(alpha = 0.2f), RoundedCornerShape(8.dp)).padding(20.dp)
        ) {
            var anosStr by remember { mutableStateOf("342") }
            var mesesStr by remember { mutableStateOf("353") }
            val anos = anosStr.toLongOrNull() ?: 0L
            val meses = mesesStr.toLongOrNull() ?: 0L
            val resultadoDias = (anos * DIAS_ANO) + (meses * DIAS_MES)

            Text("👉 Anos e Meses → Dias", color = AppCores.ColorLaranjaDestaque, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Anos:", color = AppCores.ColorTextoClaro, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = anosStr,
                onValueChange = { anosStr = it.filter { c -> c.isDigit() } },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, focusedBorderColor = AppCores.ColorLaranjaDestaque, unfocusedBorderColor = Color.DarkGray),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text("Meses:", color = AppCores.ColorTextoClaro, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = mesesStr,
                onValueChange = { mesesStr = it.filter { c -> c.isDigit() } },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, focusedBorderColor = AppCores.ColorLaranjaDestaque, unfocusedBorderColor = Color.DarkGray),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(24.dp))
            Column(modifier = Modifier.fillMaxWidth().background(AppCores.ColorFundoResultado, RoundedCornerShape(6.dp)).border(1.dp, AppCores.ColorBordaResultado, RoundedCornerShape(6.dp)).padding(16.dp)) {
                Text("RESULTADO:", color = AppCores.ColorLaranjaDestaque, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "$resultadoDias dias", color = AppCores.ColorTextoClaro, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}