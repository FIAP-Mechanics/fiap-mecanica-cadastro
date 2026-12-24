package com.fiap.mecanica.cadastro.infrastructure.configuration;

import com.fiap.mecanica.cadastro.application.port.in.AuthUseCase;
import com.fiap.mecanica.cadastro.application.port.in.ClienteUseCase;
import com.fiap.mecanica.cadastro.application.port.in.FuncionarioUseCase;
import com.fiap.mecanica.cadastro.application.port.in.ServicoUseCase;
import com.fiap.mecanica.cadastro.application.port.in.VeiculoUseCase;
import com.fiap.mecanica.cadastro.application.port.in.VinculoVeiculoUseCase;
import com.fiap.mecanica.cadastro.application.port.out.AuthenticationGateway;
import com.fiap.mecanica.cadastro.application.port.out.ClienteGateway;
import com.fiap.mecanica.cadastro.application.port.out.ClienteVeiculoGateway;
import com.fiap.mecanica.cadastro.application.port.out.FuncionarioGateway;
import com.fiap.mecanica.cadastro.application.port.out.PasswordEncoderGateway;
import com.fiap.mecanica.cadastro.application.port.out.ServicoGateway;
import com.fiap.mecanica.cadastro.application.port.out.TokenGateway;
import com.fiap.mecanica.cadastro.application.port.out.VeiculoGateway;
import com.fiap.mecanica.cadastro.application.usecase.AuthInteractor;
import com.fiap.mecanica.cadastro.application.usecase.ClienteInteractor;
import com.fiap.mecanica.cadastro.application.usecase.FuncionarioInteractor;
import com.fiap.mecanica.cadastro.application.usecase.ServicoInteractor;
import com.fiap.mecanica.cadastro.application.usecase.VeiculoInteractor;
import com.fiap.mecanica.cadastro.application.usecase.VinculoVeiculoInteractor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfiguration {

    @Bean
    public AuthUseCase authUseCase(AuthenticationGateway authenticationGateway, TokenGateway tokenGateway) {
        return new AuthInteractor(authenticationGateway, tokenGateway);
    }

    @Bean
    public ClienteUseCase clienteUseCase(ClienteGateway clienteGateway) {
        return new ClienteInteractor(clienteGateway);
    }

    @Bean
    public VinculoVeiculoUseCase vinculoVeiculoUseCase(ClienteGateway clienteGateway, ClienteVeiculoGateway clienteVeiculoGateway) {
        return new VinculoVeiculoInteractor(clienteGateway, clienteVeiculoGateway);
    }

    @Bean
    public VeiculoUseCase veiculoUseCase(VeiculoGateway veiculoGateway) {
        return new VeiculoInteractor(veiculoGateway);
    }

    @Bean
    public ServicoUseCase servicoUseCase(ServicoGateway servicoGateway) {
        return new ServicoInteractor(servicoGateway);
    }

    @Bean
    public FuncionarioUseCase funcionarioUseCase(FuncionarioGateway funcionarioGateway, PasswordEncoderGateway passwordEncoderGateway) {
        return new FuncionarioInteractor(funcionarioGateway, passwordEncoderGateway);
    }
}
