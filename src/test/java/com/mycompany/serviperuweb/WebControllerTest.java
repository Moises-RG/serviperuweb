package com.mycompany.serviperuweb;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(classes = ServiperuwebApplication.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class WebControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void paginasPrincipalesRespondenCorrectamente() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk());
        mvc.perform(get("/tecnicos")).andExpect(status().isOk());
        mvc.perform(get("/tarifas")).andExpect(status().isOk());
        mvc.perform(get("/solicitud")).andExpect(status().isOk());
        mvc.perform(get("/login")).andExpect(status().isOk());
    }

    @Test
    void registraSolicitudValida() throws Exception {
        mvc.perform(post("/solicitud").with(csrf())
                        .param("fecha", java.time.LocalDate.now().toString())
                        .param("remitente", "Cliente de prueba")
                        .param("distrito", "Ate")
                        .param("tipoServicio", "Gasfitería")
                        .param("asunto", "Revisión de fuga"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("modalConfirmacionSolicitud")));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void administradorPuedeAbrirElPanel() throws Exception {
        mvc.perform(get("/admin/solicitudes")).andExpect(status().isOk());
    }

    @Test
    void usuarioAnonimoEsEnviadoAlLoginAlAbrirElPanel() throws Exception {
        mvc.perform(get("/admin/solicitudes"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    @WithMockUser(roles = "CLIENTE")
    void usuarioSinRolAdminRecibe403() throws Exception {
        mvc.perform(get("/admin/solicitudes")).andExpect(status().isForbidden());
    }

    @Test
    void loginApiDevuelveJwtYPermiteConsultarSolicitudes() throws Exception {
        String body = "{\"username\":\"admin\",\"password\":\"TestAdmin123!\"}";
        String response = mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tokenType").value("Bearer"))
                .andExpect(jsonPath("$.expiresInMs").value(900000))
                .andReturn().getResponse().getContentAsString();
        JsonNode json = objectMapper.readTree(response);
        String token = json.get("accessToken").asText();
        mvc.perform(get("/api/solicitudes").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void apiRechazaSolicitudSinToken() throws Exception {
        mvc.perform(get("/api/solicitudes")).andExpect(status().isUnauthorized());
    }

    @Test
    void seguridadWebConservaProteccionCsrf() throws Exception {
        mvc.perform(post("/solicitud")).andExpect(status().isForbidden());
    }
}
