package br.com.oopisani.astro_mapa.security;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.servlet.HandlerInterceptor;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Component
public class AdminSecurityInterceptor implements HandlerInterceptor {

    // Lê a variável de ambiente mapeada no YML
    @Value("${app.security.admin-key}")
    private String adminKey;


    @PostConstruct
    void validateConfig() {
        if (adminKey == null || adminKey.isBlank()) {
            throw new IllegalStateException("app.security.admin-key não configurada");
        }
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        String method = request.getMethod().toUpperCase();


        if (!method.equals("DELETE") && !method.equals("PUT") && !method.equals("PATCH")) {
            return true;
        }

        String providedApiKey = request.getHeader("X-API-KEY");

        // Adaptado para rejeitar se a chave configurada no servidor ou a enviada na requisição estiver vazia
        if (adminKey == null || adminKey.isBlank() || providedApiKey == null || providedApiKey.isBlank()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        // Comparação em tempo constante: evita >>timing attack<<.
        // o MessageDigest.isEqual sempre percorre a chave inteira e demora o mesmo tempo, acertando ou errando,
        // enquanto o equals para na primeira letra diferente.
        // Isso impede que alguém descubra a chave medindo o tempo de resposta.
        boolean valid = MessageDigest.isEqual(
                providedApiKey.getBytes(StandardCharsets.UTF_8),
                adminKey.getBytes(StandardCharsets.UTF_8));

        // Se false,
        if (!valid) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        return true;
    }
}