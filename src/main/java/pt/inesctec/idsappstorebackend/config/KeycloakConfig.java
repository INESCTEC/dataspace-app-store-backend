package pt.inesctec.idsappstorebackend.config;

import org.keycloak.admin.client.Keycloak;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KeycloakConfig {

    @Value("${keycloak.auth-server-url}")
    private String authServerUrl;

    @Value("${keycloak.master-realm}")
    private String masterRealm;

    @Value("${keycloak.admin-client}")
    private String adminClient;

    @Value("${keycloak.username}")
    private String username;

    @Value("${keycloak.password}")
    private String keycloakPassword;

    @Bean
    public Keycloak keycloak() {
        return Keycloak.getInstance(
                authServerUrl,
                masterRealm,
                username,
                keycloakPassword,
                adminClient
        );
    }
}
