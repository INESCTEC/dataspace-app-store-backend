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

package pt.inesctec.idsappstorebackend.services;

import org.keycloak.admin.client.resource.*;
import org.keycloak.representations.idm.*;
import pt.inesctec.idsappstorebackend.exceptions.AuthException;
import pt.inesctec.idsappstorebackend.utils.Hash;
import lombok.RequiredArgsConstructor;
import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.authorization.client.AuthzClient;
import org.keycloak.authorization.client.Configuration;
import org.keycloak.representations.AccessTokenResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class KeycloakService implements IDPService {

    private static final String SECRET_CREDENTIALS = "secret";
    private static final String PROVIDER_CREDENTIALS = "provider";

    @Value("${keycloak.auth-server-url}")
    private String authServerUrl;

    @Value("${keycloak.energy-realm}")
    private String energyRealm;

    @Value("${keycloak.backend-client}")
    private String backendClient;

    @Value("${keycloak.backend-secret}")
    private String backendSecret;

    @Value("${keycloak.user-role}")
    private String userRole;

    @Value("${keycloak.restricted-scope}")
    private String restrictedScope;

    private final Keycloak keycloak;

    @Override
    public void createUser(String email, String password) throws Exception {
        try {
            UserRepresentation userRepresentation = new UserRepresentation();
            userRepresentation.setUsername(email);
            userRepresentation.setEmail(email);
            userRepresentation.setEnabled(false);

            RealmResource realmResource = keycloak.realm(energyRealm);
            UsersResource usersResource = realmResource.users();
            jakarta.ws.rs.core.Response response = usersResource.create(userRepresentation);

            String userId = CreatedResponseUtil.getCreatedId(response);
            CredentialRepresentation passwordCred = new CredentialRepresentation();

            passwordCred.setTemporary(false);
            passwordCred.setType(CredentialRepresentation.PASSWORD);
            passwordCred.setValue(password);

            UserResource userResource = usersResource.get(userId);
            userResource.resetPassword(passwordCred);

            RoleRepresentation role = realmResource.roles().get(userRole).toRepresentation();
            userResource.roles().realmLevel().add(Collections.singletonList(role));
        } catch (Exception e) {
            throw new AuthException();
        }
    }

    @Override
    public void verifyEmail(String token, String email) throws Exception {
        if (!Hash.sha512(email).equals(token)) {
            throw new AuthException();
        }

        try {
            RealmResource realmResource = keycloak.realm(energyRealm);
            UsersResource usersResource = realmResource.users();
            UserRepresentation userRepresentation = usersResource.search(email).get(0);
            UserResource userResource = usersResource.get(userRepresentation.getId());

            userRepresentation.setEnabled(true);
            userRepresentation.setEmailVerified(true);
            userResource.update(userRepresentation);
        } catch (Exception e) {
            throw new AuthException();
        }
    }

    @Override
    public void resetPassword(String token, String email, String password) throws Exception {
        if (!Hash.sha512(email).equals(token)) {
            throw new AuthException();
        }

        changePassword(email, password);
    }

    @Override
    public void changePassword(String email, String password) throws Exception {
        try {
            RealmResource realmResource = keycloak.realm(energyRealm);
            UsersResource usersResource = realmResource.users();
            UserRepresentation userRepresentation = usersResource.search(email).get(0);
            UserResource userResource = usersResource.get(userRepresentation.getId());
            CredentialRepresentation credentialRepresentation = new CredentialRepresentation();

            credentialRepresentation.setType(CredentialRepresentation.PASSWORD);
            credentialRepresentation.setValue(password);
            credentialRepresentation.setTemporary(false);
            userResource.resetPassword(credentialRepresentation);
        } catch (Exception e) {
            throw new AuthException();
        }
    }

    @Override
    public String login(String email, String password) throws AuthException {
        try {
            Map<String, Object> clientCredentials = new HashMap<>();
            clientCredentials.put(SECRET_CREDENTIALS, backendSecret);
            clientCredentials.put(PROVIDER_CREDENTIALS, SECRET_CREDENTIALS);

            Configuration configuration = new Configuration(authServerUrl, energyRealm, backendClient, clientCredentials, null);
            AuthzClient authzClient = AuthzClient.create(configuration);
            AccessTokenResponse response = authzClient.obtainAccessToken(email, password);
            return response.getToken();
        } catch (Exception e) {
            throw new AuthException();
        }
    }

    @Override
    public void validateClient(String token, boolean restricted) throws AuthException {
        boolean validClient = false;
        RealmResource realmResource = keycloak.realm(energyRealm);
        ClientsResource clientsResource = realmResource.clients();

        for (ClientRepresentation clientRepresentation : clientsResource.findAll()) {
            String client = clientRepresentation.getClientId();
            validClient = validateClient(client, token, restricted);

            if (validClient) {
                break;
            }
        }

        if (!validClient) {
            throw new AuthException();
        }
    }

    private boolean validateClient(String clientId, String token, boolean restricted) {
        try (Keycloak recommenderKeycloak = KeycloakBuilder.builder()
                .serverUrl(authServerUrl)
                .grantType(OAuth2Constants.CLIENT_CREDENTIALS)
                .realm(energyRealm)
                .clientId(clientId)
                .clientSecret(token.split(" ")[1])
                .build()) {
            String ignored = recommenderKeycloak.tokenManager().getAccessTokenString();

            if (restricted) {
                RealmResource realmResource = keycloak.realm(energyRealm);
                ClientsResource clientsResource = realmResource.clients();
                ClientRepresentation representation = clientsResource.findByClientId(clientId).get(0);
                List<String> clientScopes = representation.getDefaultClientScopes();
                return clientScopes.contains(restrictedScope);
            }

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void deleteByUsername(String username) throws AuthException {
        try {
            RealmResource realmResource = keycloak.realm(energyRealm);
            UsersResource usersResource = realmResource.users();
            UserRepresentation userRepresentation = usersResource.search(username).get(0);
            UserResource userResource = usersResource.get(userRepresentation.getId());
            userResource.remove();
        } catch (Exception e) {
            throw new AuthException();
        }
    }
}
