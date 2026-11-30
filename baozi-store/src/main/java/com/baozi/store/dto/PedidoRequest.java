package com.baozi.store.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PedidoRequest(
    @NotNull(message = "Informe o ID do cliente.")
    Long clienteId,
    @NotNull(message = "Informe o ID do produto.")
    Long produtoId,
    @NotNull(message = "Informe a quantidade.")
    @Min(value = 1, message = "A quantidade deve ser pelo menos 1.")
    Integer quantidade
) {}
