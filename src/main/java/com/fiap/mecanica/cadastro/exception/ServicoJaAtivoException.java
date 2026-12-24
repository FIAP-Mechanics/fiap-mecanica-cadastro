package com.fiap.mecanica.cadastro.exception;

public class ServicoJaAtivoException extends ValidacaoException {
    public ServicoJaAtivoException(Long id) {
        super("O Serviço com ID " + id + " já se encontra ativo.");
    }
}
