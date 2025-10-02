package com.example.authservice.infrastructure.config;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Trabalho de TAPR API")
                .version("1.0.0")
                .description("Serviço de Autenticação com JWT e Refresh Token, alinhado aos contextos DDD da loja de automóveis."));
    }
}