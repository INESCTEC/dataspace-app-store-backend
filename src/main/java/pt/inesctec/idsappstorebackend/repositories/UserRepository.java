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

package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserAccount, UUID> {

    UserAccount findByEmail(String email);

    Collection<UserAccount> findAllByCountryAndNotificationTokenIsNotNull(String country);

    @Query(value = "SELECT * FROM user_account u WHERE u.country = :country AND u.notification_token IS NOT NULL AND " +
            "(u.zip_code LIKE :zipCode% OR :zipCode LIKE CONCAT(u.zip_code, '%'))", nativeQuery = true)
    Collection<UserAccount> findAllByCountryAndZipCode(@Param("country") String country, @Param("zipCode") String zipCode);

    @Query(value = "SELECT email FROM user_account u WHERE u.id = :id", nativeQuery = true)
    String getEmail(@Param("id") String id);

    Collection<UserAccount> findByLoginDateLessThan(LocalDateTime date);

    @Query(value = "SELECT u.zip_code FROM user_account u WHERE u.zip_code IS NOT null", nativeQuery = true)
    Collection<String> findAllZipCodes();

    @Query(value = "SELECT u.zip_code FROM user_account u WHERE u.country_code = :countryCode AND u.zip_code IS NOT null", nativeQuery = true)
    Collection<String> findAllZipCodesByCountryCode(@Param("countryCode") String countryCode);
}
