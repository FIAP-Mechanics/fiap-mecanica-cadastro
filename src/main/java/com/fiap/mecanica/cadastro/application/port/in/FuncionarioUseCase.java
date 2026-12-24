package com.fiap.mecanica.cadastro.application.port.in;

import com.fiap.mecanica.cadastro.application.command.AtualizarFuncionarioCommand;
import com.fiap.mecanica.cadastro.domain.Funcionario;

import java.util.List;

public interface FuncionarioUseCase {

    List<Funcionario> buscarTodos();

    Funcionario cadastrarFuncionario(Funcionario funcionario);

    Funcionario buscarFuncionarioPorId(Long id);

    Funcionario buscarPorEmail(String email);

    Funcionario atualizarFuncionario(Long id, AtualizarFuncionarioCommand command);

    Funcionario excluirFuncionario(Long id);

    Funcionario reativarFuncionario(Long id);
}
