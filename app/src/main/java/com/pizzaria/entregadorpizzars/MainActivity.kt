package com.pizzaria.entregadorpizzars

import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps3d.model.Spacer
import com.pizzaria.entregadorpizzars.model.Entregador
import com.pizzaria.entregadorpizzars.model.Pedido
import com.pizzaria.entregadorpizzars.model.StatusPedido
import com.pizzaria.entregadorpizzars.model.TipoPagamento
import com.pizzaria.entregadorpizzars.model.TipoVeiculo
import com.pizzaria.entregadorpizzars.ui.theme.EntregadorPizzarsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EntregadorPizzarsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

    val pedido = Pedido(
        IdPedido = 1,
        nomeCliente = "Matheus",
        TipoPagamento = TipoPagamento.PIX,
        endereco = "rua pernanbuco",
        observacao = "rua da 14"
    )
    
    val mostrarObservacao = remember { 
        mutableStateOf(false)
    }

    //Organiza os componentes
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp), 
        Arrangement.Center
    ) {
        //titulo
        Text(text = "Painel do Entregador")
        
        //Espaço entre os elementos
        Spacer(modifier = Modifier.height(20.dp))

        //Mostrar o resumo do pedido
        Text(text= pedido.mostrar())

        if (mostrarObservacao.value){
            Text(text = pedido.observacao)
        }
    }
}

private fun ColumnScope.Text(text: Any) {}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EntregadorPizzarsTheme {
        Greeting("Matheus")
    }
}