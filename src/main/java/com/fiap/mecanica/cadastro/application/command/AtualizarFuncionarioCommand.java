package com.fiap.mecanica.cadastro.application.command;

import com.fiap.mecanica.cadastro.domain.Funcao;
import lombok.Builder;

@Builder
public record AtualizarFuncionarioCommand(
        String email,
        String nome,
        String senha,
        Funcao funcao
) {
}
