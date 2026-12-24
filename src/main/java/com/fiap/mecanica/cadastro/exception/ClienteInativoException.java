package com.fiap.mecanica.cadastro.exception;

public class ClienteInativoException extends ValidacaoException {
    public ClienteInativoException(Long id) {
        super("O Cliente com ID " + id + " encontra-se inativo");
    }
}
