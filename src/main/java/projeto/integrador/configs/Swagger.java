package projeto.integrador.configs;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Brilha Aí",
        version = "1.0",
        description = "API para o projeto Brilha Aí"
    )
)

public class Swagger {

}
