package com.baozi.store.dto;

import java.math.BigDecimal;

public record PedidoResponse(
    Long id,
    Long clienteId,
    String nomeCliente,
    Long produtoId,
    String nomeProduto,
    BigDecimal precoUnitario,
    Integer quantidade
) {}
