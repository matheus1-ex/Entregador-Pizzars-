package com.pizzaria.entregadorpizzars.model

enum class StatusPedido(val exibicao: String) {
    NENHUMA_ENTREGA("Nenhuma Entrega"),
    SAIU_PARA_ENTREGAAR("Saiu para entregar"),
    ENTREGUE("Entregue"),
    CANCELADO("Cancelado")
}