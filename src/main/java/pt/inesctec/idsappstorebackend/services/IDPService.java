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

package pt.inesctec.idsappstorebackend.services;

import org.keycloak.representations.idm.RoleRepresentation;
import org.springframework.security.oauth2.jwt.Jwt;
import pt.inesctec.idsappstorebackend.exceptions.AuthException;
import pt.inesctec.idsappstorebackend.models.NamedUserAccountDTO;

import java.util.List;

public interface IDPService {

    void createUser(String email, String password, String givenname,String surname) throws Exception;

    void verifyEmail(String token, String email) throws Exception;

    void resetPassword(String token, String email, String password) throws Exception;

    void changePassword(String email, String password) throws Exception;

    String login(String email, String password) throws AuthException;

    void validateClient(String token, boolean restricted) throws AuthException;

    void deleteByUsername(String username) throws AuthException;

     String getUserIdByAuthenticationPrincipal(Jwt principal);

    NamedUserAccountDTO getUserInfo(Jwt principal);

    public String getUserEmailByAuthenticationPrincipal(Jwt principal);

    public List<String> getUserRoles(String email) throws Exception;

    public void patchUserInfo(Jwt principal,String firstName,String lastName);

    public boolean clientExists(String email);

    public boolean isUserAdmin(String email);

}
