package com.pizzaria.entregadorpizzars

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pizzaria.entregadorpizzars.model.Pedido
import com.pizzaria.entregadorpizzars.model.StatusPedido
import com.pizzaria.entregadorpizzars.ui.TelaNotificacoes
import java.util.Calendar

private val FundoTela = Color(0xFFECECEC)
private val VermelhoHeader = Color(0xFF7A0C0C)
private val AzulBotaoStatus = Color(0xFF0A5C75)
private val BadgeAmarelo = Color(0xFFFFB703)
private val BadgeAzul = Color(0xFF1D4ED8)

private enum class RotaApp {
    PRINCIPAL,
    NOTIFICACOES
}

fun saudacaoPorHorario(
    hora: Int = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
): String = when (hora) {
    in 5..11 -> "Bom dia"
    in 12..17 -> "Boa tarde"
    else -> "Boa noite"
}

data class SituacaoEntregador(
    val idPedido: String = "0",
    val aviso: String = "nulo",
    val statusPedido: StatusPedido = StatusPedido.NENHUMA_ENTREGA,
    val textoDisponibilidade: String = "disponível"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var rotaAtual by remember { mutableStateOf(RotaApp.PRINCIPAL) }

            var situacao by remember {
                mutableStateOf(
                    SituacaoEntregador(
                        idPedido = "0",
                        aviso = "nulo",
                        statusPedido = StatusPedido.NENHUMA_ENTREGA,
                        textoDisponibilidade = "disponível"
                    )
                )
            }

            var pedidosNotificados by remember { mutableStateOf(emptyList<Pedido>()) }

            when (rotaAtual) {
                RotaApp.PRINCIPAL -> {
                    TelaPrincipal(
                        situacao = situacao,
                        onAbrirAtualizacao = {
                            // Aqui entra a ação para atualizar o status quando montares essa tela/modal
                        },
                        onAbrirNotificacoes = {
                            rotaAtual = RotaApp.NOTIFICACOES
                        }
                    )
                }

                RotaApp.NOTIFICACOES -> {
                    TelaNotificacoes(
                        pedidos = pedidosNotificados,
                        onVoltar = {
                            rotaAtual = RotaApp.PRINCIPAL
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TelaPrincipal(
    nomeEntregador: String = "João",
    situacao: SituacaoEntregador = SituacaoEntregador(),
    onAbrirAtualizacao: () -> Unit = {},
    onAbrirNotificacoes: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FundoTela)
    ) {
        // Cabeçalho vermelho com borda inferior arredondada e sino
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                .background(VermelhoHeader)
                .padding(horizontal = 20.dp, vertical = 24.dp)
        ) {
            IconButton(
                onClick = onAbrirNotificacoes,
                modifier = Modifier.align(Alignment.TopEnd)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.sino),
                    contentDescription = "Notificações",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 12.dp)
            ) {
                Text(
                    text = "${saudacaoPorHorario()},",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 34.sp
                )
                Text(
                    text = "$nomeEntregador! 👋",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 34.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Botão azul "atualizar status"
        Box(
            modifier = Modifier
                .padding(start = 24.dp)
                .size(width = 100.dp, height = 88.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(AzulBotaoStatus)
                .clickable(onClick = onAbrirAtualizacao)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_atualizar),
                    contentDescription = "Atualizar status",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "atualizar\nstatus",
                    color = Color.White,
                    fontSize = 12.sp,
                    lineHeight = 14.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Aviso lateral escuro/vinho de notificação
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Box(
                modifier = Modifier
                    .width(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(VermelhoHeader)
                    .clickable(onClick = onAbrirNotificacoes)
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                Text(
                    text = "um cliente usou o\nseu id para entregar",
                    color = Color.White,
                    fontSize = 12.sp,
                    lineHeight = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Card "Seu status:" na parte inferior
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, top = 16.dp, bottom = 79.dp),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Seu status:",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF222222)
                )
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = VermelhoHeader)) {
                            append("IdPedido: ")
                        }
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))) {
                            append(situacao.idPedido)
                        }
                    },
                    fontSize = 13.sp
                )
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = VermelhoHeader)) {
                            append("aviso: ")
                        }
                        withStyle(SpanStyle(color = Color.Gray)) {
                            append(situacao.aviso)
                        }
                    },
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(BadgeAmarelo)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = situacao.statusPedido.exibicao,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF222222)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(BadgeAzul)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = situacao.textoDisponibilidade,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TelaPrincipalPreview() {
    TelaPrincipal()
}