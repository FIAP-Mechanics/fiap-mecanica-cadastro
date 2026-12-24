package com.fiap.mecanica.cadastro.application.port.out;

import com.fiap.mecanica.cadastro.domain.Token;

import java.util.List;

public interface TokenGateway {

    Token gerarToken(String subject, List<String> roles);
}
