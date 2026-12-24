package com.fiap.mecanica.cadastro.exception;

public class VeiculoInativoException extends ValidacaoException {
    public VeiculoInativoException(Long id) {
        super("Veículo inativo com ID: " + id);
    }
}
