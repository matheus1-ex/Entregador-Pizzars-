package com.pizzaria.entregadorpizzars.data.local

import androidx.room.TypeConverter
import com.pizzaria.entregadorpizzars.model.Disponivel
import com.pizzaria.entregadorpizzars.model.StatusPedido
import com.pizzaria.entregadorpizzars.model.TipoVeiculo

class Converters {

    @TypeConverter
    fun deDisponivel(valor: Disponivel): String = valor.name

    @TypeConverter
    fun paraDisponivel(nome: String): Disponivel =
        runCatching { Disponivel.valueOf(nome) }.getOrDefault(Disponivel.DISPONIVEL)

    @TypeConverter
    fun deTipoVeiculo(valor: TipoVeiculo): String = valor.name

    @TypeConverter
    fun paraTipoVeiculo(nome: String): TipoVeiculo =
        runCatching { TipoVeiculo.valueOf(nome) }.getOrDefault(TipoVeiculo.MOTO)

    @TypeConverter
    fun deStatusPedido(valor: StatusPedido): String = valor.name

    @TypeConverter
    fun paraStatusPedido(nome: String): StatusPedido =
        runCatching { StatusPedido.valueOf(nome) }.getOrDefault(StatusPedido.NENHUMA_ENTREGA)
}