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

import org.springframework.security.oauth2.jwt.Jwt;
import pt.inesctec.idsappstorebackend.models.*;

import java.util.UUID;

public interface UserService {

    UserAccountDTO loginUser(AuthDTO auth) throws Exception;

    UUID createUser(AuthDTO auth) throws Exception;

    void verifyEmail(String token, String email) throws Exception;

    void forgotPassword(String email) throws Exception;

    void resetPassword(ResetPasswordDTO resetPasswordDTO) throws Exception;

    public void changePassword(Jwt principal, AuthDTO auth) throws Exception;

    void deleteUnusedAccounts();

    void deleteById(UUID userId) throws Exception;

    void deletePermanently();

    NamedUserAccountDTO userInfo(Jwt principal);

    public void patchUserIDSInfo(Jwt principal, String idsid, String curator, String maintainer);

    public UserAccountIDSInfoDTO getUserIDSInfo(Jwt principal);

    public void patchUserInfo(Jwt principal, String givenName, String familyName, String provider,String sellerWallet);

}
