package com.arch.web.infrastructure.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenAPIConfig {

    @Value("${server.port:8080}")
    private String serverPort;

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Backend con servicios RESTful\n" +
                                "CRUD sobre base de datos\n" +
                                "usando un framework")
                        .version("1.0")
                        .description("Para esta actividad se ha implementado esta app hecha con el Framework Spring Webflux")
                        .contact(new Contact()
                                .name("Desarrollador: Kevin Rodriguez")
                                .email("karodriguez3@poligran.edu.co"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:" + serverPort)
                                .description("Servidor local")
                ));
    }
}
