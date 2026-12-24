package com.fiap.mecanica.cadastro.application.port.out;

import com.fiap.mecanica.cadastro.domain.Funcionario;

import java.util.List;
import java.util.Optional;

public interface FuncionarioGateway {

    List<Funcionario> buscarTodos();

    Optional<Funcionario> buscarPorId(Long id);

    Optional<Funcionario> buscarPorEmail(String email);

    boolean existePorEmail(String email);

    Funcionario salvar(Funcionario funcionario);
}
