/*
 * H2020 InterConnect - Wattchr
 * Copyright (C) 2023  INESC TEC
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 * A commercial license is also available for use in industrial projects and collaborations that do not wish to use the AGPL v3 license.
 * To obtain the commercial license please contact the INESC TEC Technology Licensing Office (TLO) at info.sal@inesctec.pt
 *
 *
 */

package pt.inesctec.idsappstorebackend.config;

// Spring security confif
/*
import pt.inesctec.interconnect.idsappstorebackend.utils.KeycloakJwtRolesConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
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

@Configuration
@EnableWebSecurity
@EnableWebMvc
public class SecurityConfig {

    public static final String BASE_PATH = "/api/v1";
    private static final String USER_ROLE = "ROLE_realm_user";

    @Bean
    @Order(4)
    public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http, HandlerMappingIntrospector introspect) throws Exception {
        DelegatingJwtGrantedAuthoritiesConverter authoritiesConverter =
                new DelegatingJwtGrantedAuthoritiesConverter(
                        new JwtGrantedAuthoritiesConverter(),
                        new KeycloakJwtRolesConverter());

        MvcRequestMatcher.Builder mvcMatcherBuilder = new MvcRequestMatcher.Builder(introspect);

        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/api-docs/**")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/swagger-ui/**")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/forgot-password")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/reset-password")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/verification")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/signup")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/login")).permitAll()
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/change-password")).hasAuthority(USER_ROLE)
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/user-eco-tips")).hasAuthority(USER_ROLE)
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/**")).hasAuthority(USER_ROLE)
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/user-recommendations/**")).hasAuthority(USER_ROLE)
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(j -> new JwtAuthenticationToken(j, authoritiesConverter.convert(j))))
                );

        return http.build();
    }

    @Bean
    @Order(1)
    public SecurityFilterChain recommenderSecurityFilterChain(HttpSecurity http, HandlerMappingIntrospector introspect) throws Exception {
        MvcRequestMatcher.Builder mvcMatcherBuilder = new MvcRequestMatcher.Builder(introspect);

        http
                .csrf(AbstractHttpConfigurer::disable)
                .securityMatcher(BASE_PATH + "/recommendations")
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/recommendations")).permitAll()
                );

        return http.build();
    }

    @Bean
    @Order(2)
    public SecurityFilterChain zipCodesSecurityFilterChain(HttpSecurity http, HandlerMappingIntrospector introspect) throws Exception {
        MvcRequestMatcher.Builder mvcMatcherBuilder = new MvcRequestMatcher.Builder(introspect);

        http
                .csrf(AbstractHttpConfigurer::disable)
                .securityMatcher(BASE_PATH + "/users/zip-codes")
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/users/zip-codes")).permitAll()
                );

        return http.build();
    }

    @Bean
    @Order(3)
    public SecurityFilterChain ecoTipsSecurityFilterChain(HttpSecurity http, HandlerMappingIntrospector introspect) throws Exception {
        MvcRequestMatcher.Builder mvcMatcherBuilder = new MvcRequestMatcher.Builder(introspect);

        http
                .csrf(AbstractHttpConfigurer::disable)
                .securityMatcher(BASE_PATH + "/eco-tips")
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers(mvcMatcherBuilder.pattern(BASE_PATH + "/eco-tips")).permitAll()
                );

        return http.build();
    }
}
*/