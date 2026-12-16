package com.biblioteca.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de la documentación Swagger / OpenAPI 3.
 * Disponible en: http://localhost:8080/swagger-ui/index.html
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Gestión de Biblioteca")
                        .description("""
                                API REST para la gestión de una biblioteca.
                                
                                Aplica los 4 pilares de la POO:
                                - **Abstracción**: clase abstracta ItemBiblioteca e interfaces Catalogable/Prestable
                                - **Encapsulamiento**: atributos privados con getters/setters en todas las entidades
                                - **Herencia**: Libro, Revista y DVD extienden ItemBiblioteca
                                - **Polimorfismo**: cada subclase implementa obtenerDescripcionCatalogo() y getDiasMaximoPrestamo() de forma diferente
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Sistema Biblioteca")
                                .email("admin@biblioteca.com"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
