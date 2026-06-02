import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

const val DIAS_ANO = 360
const val DIAS_MES = 30

// NOVA PALETA DE CORES EXTRAÍDA DE "fundo.png" E "favicon.jpg"
object AppCores {
    val ColorFundoJanela = Color(0xFF000D33)     // Azul-marinho profundo do fundo.png
    val ColorFundoCard = Color(0xFF001347)       // Azul para destacar os cards
    val ColorDouradoDestaque = Color(0xFFC68E4F) // Dourado corporativo da logo favicon.jpg
    val ColorTextoClaro = Color(0xFFFFFFFF)      // Branco puro
    val ColorTextoMutado = Color(0xFF8FA3CC)     // Azul acinzentado para textos secundários
    val ColorBordaResultado = Color(0xFF47361F)   // Borda sutil dourada/marrom
    val ColorFundoResultado = Color(0xFF1A140C)   // Fundo para destacar resultados
    val ColorAvisoBorda = Color(0xFF2B3A66)       // Borda para o aviso de atenção
    val ColorAvisoFundo = Color(0xFF00195C)       // Fundo do card de aviso
    val ColorMenuSuspenso = Color(0xFF000A26)     // Fundo escuro para os menus dropdown

    // 🔄 LINHA DE COMPATIBILIDADE (ADICIONE ESTA LINHA):
    // Isso faz com que todas as telas que usavam o laranja antigo passem a usar o dourado novo automaticamente!
    val ColorLaranjaDestaque = ColorDouradoDestaque
}

enum class AbaSelecionada {
    CONVERSAO, PROGRESSAO, DATAS,CONTATO
}

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Advocacia & Justiça - Calculadora Penal Profissional",
        state = rememberWindowState(width = 1200.dp, height = 850.dp)
    ) {
        MaterialTheme(
            colors = darkColors(
                background = AppCores.ColorFundoJanela,
                surface = AppCores.ColorFundoCard,
                primary = AppCores.ColorDouradoDestaque
            )
        ) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = AppCores.ColorFundoJanela
            ) {
                AppEstruturaPrincipal()
            }
        }
    }
}

@Composable
fun AppEstruturaPrincipal() {
    var abaAtual by remember { mutableStateOf(AbaSelecionada.PROGRESSAO) }

    Column(modifier = Modifier.fillMaxSize()) {
        // --- CABEÇALHO SUPERIOR ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppCores.ColorFundoCard)
                .padding(horizontal = 32.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Substituído o emoji antigo pela Logo Oficial favicon.jpg
                Card(
                    modifier = Modifier.size(45.dp),
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, AppCores.ColorDouradoDestaque)
                ) {
                    Image(
                        painter = painterResource("favicon.jpg"),
                        contentDescription = "Logo Advocacia",
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "Advocacia & Justiça",
                        color = AppCores.ColorDouradoDestaque,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Calculadora Penal Profissional",
                        color = AppCores.ColorTextoMutado,
                        fontSize = 11.sp
                    )
                }
            }
            Text(
                text = "🌐 Sistema de Cálculos Jurídicos",
                color = AppCores.ColorDouradoDestaque,
                fontSize = 12.sp,
            )
        }

        // --- CONTEÚDO CENTRAL ---
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 20.dp)
        ) {
            // Bloco de Aviso Adaptado
            Card(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = AppCores.ColorAvisoFundo,
                border = BorderStroke(1.dp, AppCores.ColorAvisoBorda),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                    Icon(
                        Icons.Default.Info,
                        contentDescription = null,
                        tint = AppCores.ColorDouradoDestaque,
                        modifier = Modifier.size(24.dp).padding(end = 8.dp)
                    )
                    Column {
                        Text("Aviso Importante", color = AppCores.ColorDouradoDestaque, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Esta calculadora fornece apenas estimativas para fins informativos. Os cálculos não substituem a análise jurídica profissional.", color = AppCores.ColorTextoMutado, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- NAVEGAÇÃO DE ABAS ---
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ItemAbaNav("Conversão de Tempo", Icons.Default.Refresh, abaAtual == AbaSelecionada.CONVERSAO) { abaAtual = AbaSelecionada.CONVERSAO }
                ItemAbaNav("Progressão de Regime", Icons.Default.Info, abaAtual == AbaSelecionada.PROGRESSAO) { abaAtual = AbaSelecionada.PROGRESSAO }
                ItemAbaNav("Cálculo de Datas", Icons.Default.DateRange, abaAtual == AbaSelecionada.DATAS) { abaAtual = AbaSelecionada.DATAS }
                ItemAbaNav("Falar com Advogado", Icons.Default.Info, abaAtual == AbaSelecionada.CONTATO) { abaAtual = AbaSelecionada.CONTATO }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- CONTAINER DO CONTEÚDO DINÂMICO ---
            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                backgroundColor = AppCores.ColorFundoCard,
                border = BorderStroke(1.dp, AppCores.ColorAvisoBorda.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(modifier = Modifier.padding(24.dp)) {
                    when (abaAtual) {
                        AbaSelecionada.CONVERSAO -> CalculadoraPenalScreen()
                        AbaSelecionada.PROGRESSAO -> ProgressaoRegimeScreen()
                        AbaSelecionada.DATAS -> CalculoDatasScreen()
                        AbaSelecionada.CONTATO -> CaptacaoScreen(resultadosSimulados = "Simulação realizada via app desktop.")
                    }
                }
            }
        }
    }
}

@Composable
fun ItemAbaNav(titulo: String, icone: androidx.compose.ui.graphics.vector.ImageVector, selecionado: Boolean, onClick: () -> Unit) {
    if (selecionado) {
        Button(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(backgroundColor = AppCores.ColorDouradoDestaque),
            shape = RoundedCornerShape(6.dp)
        ) {
            Icon(icone, contentDescription = null, tint = AppCores.ColorFundoJanela)
            Spacer(modifier = Modifier.width(6.dp))
            Text(titulo, color = AppCores.ColorFundoJanela, fontWeight = FontWeight.Bold)
        }
    } else {
        OutlinedButton(
            onClick = onClick,
            colors = ButtonDefaults.outlinedButtonColors(contentColor = AppCores.ColorTextoMutado),
            border = BorderStroke(1.dp, AppCores.ColorAvisoBorda),
            shape = RoundedCornerShape(6.dp)
        ) {
            Icon(icone, contentDescription = null, tint = AppCores.ColorTextoMutado)
            Spacer(modifier = Modifier.width(6.dp))
            Text(titulo, color = AppCores.ColorTextoMutado)
        }
    }
}