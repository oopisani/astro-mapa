package br.com.oopisani.astro_mapa.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.ContentNegotiationConfigurer;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import br.com.oopisani.astro_mapa.security.AdminSecurityInterceptor; // ajuste o pacote do interceptor se necessário

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // Evita que a aplicação quebre na inicialização caso a propriedade de CORS
    // não esteja definida no application.yml (fallback de segurança)
    @Value("${cors.allowed-origins:default}")
    private String corsAllowedOrigins = "";

    private final AdminSecurityInterceptor adminInterceptor;

    public WebConfig(AdminSecurityInterceptor adminInterceptor) {
        this.adminInterceptor = adminInterceptor;
    }

    @Override
    public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
        // não usar parâmetro da URL para decidir o formato (?mediaType=json, por exemplo)
        configurer.favorParameter(false)
                // considerar o header Accept antes de aplicar o defaultContentType
                .ignoreAcceptHeader(false)
                .useRegisteredExtensionsOnly(false)
                // se nenhuma preferência for informada, usar JSON
                .defaultContentType(MediaType.APPLICATION_JSON)
                // registra json como application/json
                .mediaType("json", MediaType.APPLICATION_JSON)
                // registra xml como application/xml
                .mediaType("xml", MediaType.APPLICATION_XML);
    }

    // Roda na camada de filtros (ordem 0) antes do Bucket4j (filter-order: 10),
    // garantindo que respostas 429 também recebam os cabeçalhos de CORS
    @Bean
    @Order(0)
    public CorsFilter corsFilter() {
        List<String> allowedOrigins = Arrays.stream(corsAllowedOrigins.split(","))
                .map(String::trim)
                .toList();

        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(allowedOrigins);
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
        config.setAllowedHeaders(List.of("*"));
        config.setExposedHeaders(List.of("X-Rate-Limit-Remaining", "X-Rate-Limit-Retry-After-Seconds"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }

    // Avisa o Spring para usar o interceptor de segurança nas rotas de pins
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(adminInterceptor)
                .addPathPatterns("/api/v1/pins", "/api/v1/pins/**");
    }
}