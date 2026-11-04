package br.com.oopisani.astro_mapa.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AdminSecurityInterceptor implements HandlerInterceptor {

    // Lê a variável de ambiente mapeada no YML
    @Value("${app.security.admin-key}")
    private String adminKey;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        String method = request.getMethod().toUpperCase();


        if (!method.equals("DELETE") && !method.equals("PUT") && !method.equals("PATCH")) {
            return true;
        }

        String providedApiKey = request.getHeader("X-API-KEY");

        if (providedApiKey == null || !providedApiKey.equals(adminKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        return true;
    }
}