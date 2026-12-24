package com.fiap.mecanica.cadastro.application.command;

import com.fiap.mecanica.cadastro.domain.Endereco;
import lombok.Builder;

@Builder
public record AtualizarClienteCommand(
        String nome,
        String documento,
        String email,
        String telefone,
        Endereco endereco
) {
}
