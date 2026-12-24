package com.fiap.mecanica.cadastro.application.port.in;

import com.fiap.mecanica.cadastro.application.command.AtualizarClienteCommand;
import com.fiap.mecanica.cadastro.domain.Cliente;

import java.util.List;

public interface ClienteUseCase {

    List<Cliente> buscarClientes();

    Cliente buscarClientePorId(Long id);

    Cliente buscarClientePorDocumento(String documento);

    Cliente cadastrarCliente(Cliente cliente);

    Cliente atualizarCliente(Long id, AtualizarClienteCommand command);

    Cliente excluirCliente(Long id);

    Cliente reativarCliente(Long id);
}
