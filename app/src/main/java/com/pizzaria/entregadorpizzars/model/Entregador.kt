package com.pizzaria.entregadorpizzars.model
import com.pizzaria.entregadorpizzars.model.TipoVeiculo
data class Entregador(
    val Nome: String,
    val Email: String,
    val Telefone: String,
    val Observacao: String,
    var TipoVeiculo: TipoVeiculo,
) {
    fun exibir(): String {
        return "$Nome \n${TipoVeiculo.exibicao}"
    }
}