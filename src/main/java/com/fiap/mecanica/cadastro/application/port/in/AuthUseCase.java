package com.fiap.mecanica.cadastro.application.port.in;

import com.fiap.mecanica.cadastro.domain.Token;

public interface AuthUseCase {

    Token autenticar(String email, String senha);
}
