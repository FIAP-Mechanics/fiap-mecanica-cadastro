package com.fiap.mecanica.cadastro.application.port.in;

import com.fiap.mecanica.cadastro.application.command.AtualizarServicoCommand;
import com.fiap.mecanica.cadastro.domain.Servico;

import java.util.List;

public interface ServicoUseCase {

    List<Servico> buscarTodos();

    Servico cadastrarServico(Servico servico);

    Servico buscarServicoPorId(Long idServico);

    Servico atualizarServico(Long idServico, AtualizarServicoCommand command);

    Servico excluirServico(Long idServico);

    Servico reativarServico(Long idServico);
}
