package com.fiap.mecanica.cadastro.application.command;

import lombok.Builder;

@Builder
public record AtualizarVeiculoCommand(
        String marca,
        String modelo,
        String placa,
        Integer ano
) {
}
