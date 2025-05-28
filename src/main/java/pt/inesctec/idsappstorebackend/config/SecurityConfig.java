/*
 *
 *  * Copyright (C) [2025], INESC TEC
 *  *
 *  * This software is authored by:
 *  * Fábio André Castanheira Luís Coelho
 *  *
 *  * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *  * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU Affero General Public License for more details.
 *  * You should have received a copy of the GNU Affero General Public License along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *  *
 *
 */

package pt.inesctec.idsappstorebackend.config;

// Spring security confif

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.oauth2.server.resource.authentication.DelegatingJwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;
import pt.inesctec.idsappstorebackend.utils.KeycloakJwtRolesConverter;

@Configuration
@EnableWebSecurity
@EnableWebMvc
public class SecurityConfig {

    public static final String BASE_PATH = "/api/v1";
    private static final String USER_ROLE = "ROLE_realm_user";

    @Bean
    @Order(1)
    public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http, HandlerMappingIntrospector introspect) throws Exception {
        DelegatingJwtGrantedAuthoritiesConverter authoritiesConverter =
                new DelegatingJwtGrantedAuthoritiesConverter(
                        new JwtGrantedAuthoritiesConverter(),
                        new KeycloakJwtRolesConverter());

        MvcRequestMatcher.Builder mvcMatcherBuilder = new MvcRequestMatcher.Builder(introspect);

        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers(mvcMatcherBuilder.pattern(HttpMethod.GET,BASE_PATH+"/store/78ed171b-ad2f-4f2d-9f93-38b47bf7936f/app/**")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/api-docs/**")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/swagger-ui/**")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/forgot-password")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/reset-password")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/verification")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/login")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/signup")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/change-password")).hasAuthority(USER_ROLE)
                        //.requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/**")).hasAuthority(USER_ROLE)

                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(j -> new JwtAuthenticationToken(j, authoritiesConverter.convert(j))))
                );

        return http.build();
    }

}
