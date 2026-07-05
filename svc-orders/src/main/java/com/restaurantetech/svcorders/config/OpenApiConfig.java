package com.restaurantetech.svcorders.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI svcOrdersOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("svc-orders API")
                        .description("Microservicio de gestion de pedidos de RestauranteTech")
                        .version("1.0.0")
                        .contact(new Contact().name("RestauranteTech").email("soporte@restaurantetech.com")));
    }
}
