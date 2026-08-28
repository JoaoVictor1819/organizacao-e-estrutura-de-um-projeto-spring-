package com.orgnizacao.contruindo.swagger;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ItemSwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI(){

        return new OpenAPI().info(new Info()
                .title("Itens API")
                .version("1.0")
                .description("Documentacao de Itens API para Desenvolvimento"));
    }

}
