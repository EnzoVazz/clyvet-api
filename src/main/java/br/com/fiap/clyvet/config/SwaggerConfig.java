package br.com.fiap.clyvet.config; 

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("🐾 CLYVET - Infraestrutura de Medicina Veterinária Digital 🏥")
                        .version("v1.0")
                        .description("API RESTful desenvolvida para gerenciar a jornada contínua e preventiva de saúde dos pets. "
                                   + "Gerencia o fluxo integrado entre Tutores, Animais, Clínicas, Veterinários, Agendamentos de Consultas e Prontuários Históricos.")
                        .contact(new Contact()
                                .name("Equipe de Engenharia ClyVet")));
    }
}