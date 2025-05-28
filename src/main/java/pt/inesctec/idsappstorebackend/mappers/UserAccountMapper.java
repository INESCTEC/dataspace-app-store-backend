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

package pt.inesctec.idsappstorebackend.mappers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.models.AuthDTO;
import pt.inesctec.idsappstorebackend.models.UserAccountDTO;

@Component
@RequiredArgsConstructor
public class UserAccountMapper {

    public UserAccountDTO userAccountToUserAccountDto(UserAccount userAccount) {

        return UserAccountDTO.builder()
                .id(userAccount.getId())
                .email(userAccount.getEmail())
                .version(userAccount.getVersion())
                .createdDate(userAccount.getCreatedDate())
                .updateDate(userAccount.getUpdateDate())
                .build();
    }

    public UserAccount authDtoToUserAccount(AuthDTO auth) {
        return UserAccount.builder()
                .email(auth.getEmail())
                .build();
    }
}
