

package pt.inesctec.idsappstorebackend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI usersMicroserviceOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("ids-app-store-backend")
                        .description("IDS app store that manages and holds Data Apps." +
                                "Data Apps are independent code blocks that run aside to an IDS connector." +
                                "This version was developed to cope with TNO's TSG connector")
                        .version("1.0"));
    }
}