import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.awt.Desktop
import java.net.URI

@Composable
fun CaptacaoScreen(resultadosSimulados: String) {
    var nome by remember { mutableStateOf("") }
    var whatsapp by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var numeroProcesso by remember { mutableStateOf("") }
    var erroMensagem by remember { mutableStateOf("") }

    // URL oficial de captação fornecida no PDF da Cespedes & Lourenço
    val whatsappUrlBase = "https://api.whatsapp.com/send/?phone=5511989498044&text="

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("🤝", fontSize = 24.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Salvar Resultados e Consultar Especialista",
                color = AppCores.ColorDouradoDestaque,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Para enviar os cálculos gerados para o seu e-mail ou falar diretamente com a banca de advogados, preencha os dados abaixo:",
            color = AppCores.ColorTextoMutado,
            fontSize = 13.sp
        )

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            // --- COLUNA DO FORMULÁRIO ---
            Column(modifier = Modifier.weight(1.2f), verticalArrangement = Arrangement.spacedBy(12.dp)) {

                // Campo Nome
                Text("Nome Completo *", color = AppCores.ColorTextoClaro, fontSize = 12.sp)
                OutlinedTextField(
                    value = nome,
                    onValueChange = { nome = it },
                    placeholder = { Text("Ex: João da Silva", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, unfocusedBorderColor = Color.DarkGray)
                )

                // Campo WhatsApp
                Text("WhatsApp (com DDD) *", color = AppCores.ColorTextoClaro, fontSize = 12.sp)
                OutlinedTextField(
                    value = whatsapp,
                    onValueChange = { whatsapp = it.filter { c -> c.isDigit() } },
                    placeholder = { Text("Ex: 11999998888", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, unfocusedBorderColor = Color.DarkGray)
                )

                // Campo E-mail
                Text("E-mail (Opcional)", color = AppCores.ColorTextoClaro, fontSize = 12.sp)
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = { Text("Ex: nome@provedor.com", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, unfocusedBorderColor = Color.DarkGray)
                )

                // Campo Número do Processo
                Text("Número do Processo (Opcional)", color = AppCores.ColorTextoClaro, fontSize = 12.sp)
                OutlinedTextField(
                    value = numeroProcesso,
                    onValueChange = { input ->
                        if (input.length <= 25) numeroProcesso = input
                    },
                    placeholder = { Text("NNNNNNN-DD.AAAA.J.TR.OOOO", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(textColor = AppCores.ColorTextoClaro, unfocusedBorderColor = Color.DarkGray)
                )

                if (erroMensagem.isNotEmpty()) {
                    Text(erroMensagem, color = Color.Red, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // BOTÃO PRINCIPAL DE CALL-TO-ACTION (CTA) VIA WHATSAPP
                Button(
                    onClick = {
                        if (nome.isBlank() || whatsapp.isBlank()) {
                            erroMensagem = "Por favor, preencha os campos obrigatórios (*) para prosseguir."
                        } else {
                            erroMensagem = ""
                            val mensagemSuporte = "Olá, me chamo $nome (WhatsApp: $whatsapp). " +
                                    "Utilizei a Calculadora Penal e gostaria de uma consulta jurídica especializada. " +
                                    "Número do Processo: ${if(numeroProcesso.isBlank()) "Não informado" else numeroProcesso}. " +
                                    "Resultados obtidos: $resultadosSimulados"

                            val urlCodificada = whatsappUrlBase + java.net.URLEncoder.encode(mensagemSuporte, "UTF-8")

                            if (Desktop.isDesktopSupported()) {
                                Desktop.getDesktop().browse(URI(urlCodificada))
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    colors = ButtonDefaults.buttonColors(backgroundColor = AppCores.ColorDouradoDestaque),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    // Usando emoji de texto em vez de objeto Icon para evitar erros de importação!
                    Text("Quero Falar com um Advogado  ➔", color = AppCores.ColorFundoJanela, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
            }

            // --- PAINEL INFORMATIVO LATERAL DE SUPORTE ---
            Column(
                modifier = Modifier
                    .weight(0.8f)
                    .border(1.dp, AppCores.ColorAvisoBorda, RoundedCornerShape(8.dp))
                    .background(AppCores.ColorFundoResultado.copy(alpha = 0.5f))
                    .padding(16.dp)
            ) {
                Text(
                    text = "Por que preencher?",
                    color = AppCores.ColorDouradoDestaque,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Correção do Text: Removido o lineHeight problemático e estruturado o style de forma limpa
                Text(
                    text = "• Atendimento Prioritário: Os dados inseridos criam uma ficha de triagem instantânea na Cespedes & Lourenço Advogados.\n\n" +
                            "• Análise do Processo: Informar o número do processo permite ao especialista realizar uma busca prévia nos sistemas eletrônicos (TJ/SEEU) antes do contato.",
                    color = AppCores.ColorTextoClaro,
                    fontSize = 12.sp,
                    style = MaterialTheme.typography.body2.copy(lineHeight = 18.sp) // Formato correto aceito pelo Compose Desktop
                )
            }
        }
    }
}