package com.web.franquiciasrest.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI franquiciasOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión de Franquicias")
                        .description("""
                                API REST reactiva para la gestión de franquicias,
                                sucursales y productos.

                                Permite crear y actualizar franquicias,
                                administrar sucursales, gestionar productos,
                                modificar existencias y consultar los productos
                                con mayor stock por sucursal.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Sebastián Vergara")
                                .email("sverter91@gmail.com")));
    }

}
