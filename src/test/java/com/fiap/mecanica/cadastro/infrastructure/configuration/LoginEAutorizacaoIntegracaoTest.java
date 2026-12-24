package com.fiap.mecanica.cadastro.infrastructure.configuration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static com.jayway.jsonpath.JsonPath.read;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class LoginEAutorizacaoIntegracaoTest {

    private static final String NOVO_FUNCIONARIO = """
            {"email":"%s","nome":"João Silva","senha":"%s","funcao":"%s"}""";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void devePermitirLoginDeFuncionarioCadastradoPeloAdministrador() throws Exception {
        String admin = login("admin@mecanica.com", "admin123");

        mockMvc.perform(post("/funcionarios").header("Authorization", "Bearer " + admin)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(NOVO_FUNCIONARIO.formatted("joao@mecanica.com", "senha123", "MECANICO")))
                .andExpect(status().isOk());
        String mecanico = login("joao@mecanica.com", "senha123");

        mockMvc.perform(get("/funcionarios").header("Authorization", "Bearer " + admin)).andExpect(status().isOk());
        mockMvc.perform(get("/funcionarios").header("Authorization", "Bearer " + mecanico)).andExpect(status().isForbidden());
    }

    @Test
    void deveRecusarLoginComSenhaIncorreta() throws Exception {
        mockMvc.perform(post("/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(credenciais("admin@mecanica.com", "errada")))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void deveResponderComErroDoClienteQuandoARequisicaoForInvalida() throws Exception {
        String admin = login("admin@mecanica.com", "admin123");

        mockMvc.perform(get("/rota-inexistente").header("Authorization", "Bearer " + admin))
                .andExpect(status().isNotFound());
        mockMvc.perform(get("/veiculos/abc")).andExpect(status().isBadRequest());
        mockMvc.perform(post("/auth/login").contentType(MediaType.APPLICATION_JSON).content("{"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void naoDevePermitirQueOutrosPerfisAcessemFuncionarios() throws Exception {
        String corpo = NOVO_FUNCIONARIO.formatted("invasor@mecanica.com", "senha123", "ADMIN");

        for (String role : new String[]{"ROLE_CLIENTE", "ROLE_ATENDENTE", "ROLE_MECANICO"}) {
            var token = jwt().authorities(() -> role);
            mockMvc.perform(post("/funcionarios").with(token).contentType(MediaType.APPLICATION_JSON).content(corpo))
                    .andExpect(status().isForbidden());
            mockMvc.perform(patch("/funcionarios/1").with(token).contentType(MediaType.APPLICATION_JSON).content("{}"))
                    .andExpect(status().isForbidden());
            mockMvc.perform(delete("/funcionarios/1").with(token)).andExpect(status().isForbidden());
            mockMvc.perform(put("/funcionarios/1/reativar").with(token)).andExpect(status().isForbidden());
            mockMvc.perform(get("/funcionarios").with(token)).andExpect(status().isForbidden());
        }
    }

    @Test
    void devePermitirQueApenasAdministradorEAtendenteAlteremServicos() throws Exception {
        String corpo = """
                {"nome":"Troca de óleo","descricao":"Troca de óleo e filtro","valor":100}""";

        for (String role : new String[]{"ROLE_CLIENTE", "ROLE_MECANICO"}) {
            var token = jwt().authorities(() -> role);
            mockMvc.perform(post("/servicos").with(token).contentType(MediaType.APPLICATION_JSON).content(corpo))
                    .andExpect(status().isForbidden());
            mockMvc.perform(patch("/servicos/1").with(token).contentType(MediaType.APPLICATION_JSON).content("{\"valor\":1}"))
                    .andExpect(status().isForbidden());
            mockMvc.perform(delete("/servicos/1").with(token)).andExpect(status().isForbidden());
            mockMvc.perform(put("/servicos/1/reativar").with(token)).andExpect(status().isForbidden());
        }
        for (String role : new String[]{"ROLE_ADMIN", "ROLE_ATENDENTE"}) {
            mockMvc.perform(post("/servicos").with(jwt().authorities(() -> role))
                            .contentType(MediaType.APPLICATION_JSON).content(corpo))
                    .andExpect(status().isOk());
        }
    }

    @Test
    void deveExigirTokenForaDasConsultasPublicas() throws Exception {
        mockMvc.perform(get("/veiculos")).andExpect(status().isOk());
        mockMvc.perform(get("/servicos")).andExpect(status().isOk());
        mockMvc.perform(get("/cliente")).andExpect(status().isUnauthorized());
        mockMvc.perform(get("/funcionarios")).andExpect(status().isUnauthorized());
        mockMvc.perform(post("/servicos").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isUnauthorized());
    }

    private String login(String email, String senha) throws Exception {
        String resposta = mockMvc.perform(post("/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(credenciais(email, senha)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return read(resposta, "$.access_token");
    }

    private String credenciais(String email, String senha) {
        return """
                {"email":"%s","senha":"%s"}""".formatted(email, senha);
    }
}
