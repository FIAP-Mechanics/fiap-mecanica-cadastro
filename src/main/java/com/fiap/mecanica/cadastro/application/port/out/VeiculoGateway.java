package com.fiap.mecanica.cadastro.application.port.out;

import com.fiap.mecanica.cadastro.domain.Veiculo;

import java.util.List;
import java.util.Optional;

public interface VeiculoGateway {

    List<Veiculo> buscarTodos();

    Optional<Veiculo> buscarPorId(Long id);

    Optional<Veiculo> buscarPorPlaca(String placa);

    boolean existsByPlaca(String placa);

    Veiculo salvar(Veiculo veiculo);
}
