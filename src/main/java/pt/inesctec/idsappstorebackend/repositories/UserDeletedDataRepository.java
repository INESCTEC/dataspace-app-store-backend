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

package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pt.inesctec.idsappstorebackend.entities.UserDeletedData;

import java.time.LocalDateTime;
import java.util.UUID;

@Repository
public interface UserDeletedDataRepository extends JpaRepository<UserDeletedData, UUID> {

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM user_deleted_data u WHERE u.email = :email", nativeQuery = true)
    void deleteByEmail(@Param("email") String email);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM user_deleted_data u WHERE u.created_date < :date", nativeQuery = true)
    void deletePermanently(@Param("date") LocalDateTime date);
}
