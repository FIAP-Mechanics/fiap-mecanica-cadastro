package com.fiap.mecanica.cadastro.exception;

public class VinculoJaExistente extends ConflitoException {
    public VinculoJaExistente(Long clienteId, Long veiculoId) {
        super("Veículo " + veiculoId + " já está vinculado ao cliente " + clienteId);
    }
}
