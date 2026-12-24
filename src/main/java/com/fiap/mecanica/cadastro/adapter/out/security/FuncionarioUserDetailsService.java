package com.fiap.mecanica.cadastro.adapter.out.security;

import com.fiap.mecanica.cadastro.application.port.out.FuncionarioGateway;
import com.fiap.mecanica.cadastro.domain.Funcionario;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class FuncionarioUserDetailsService implements UserDetailsService {

    private final FuncionarioGateway funcionarioGateway;

    @Override
    public UserDetails loadUserByUsername(String email) {
        Funcionario funcionario = funcionarioGateway.buscarPorEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Funcionario nao encontrado: " + email));

        return User.withUsername(funcionario.getEmail())
                .password(funcionario.getSenha())
                .authorities("ROLE_" + funcionario.getFuncao().name())
                .disabled(!funcionario.isAtivo())
                .build();
    }
}
