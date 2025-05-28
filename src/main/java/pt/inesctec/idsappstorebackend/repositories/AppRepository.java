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

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pt.inesctec.idsappstorebackend.entities.App;

import java.util.List;

@Repository
public interface AppRepository extends JpaRepository<App, String> {

    App findByAppId(String appId);

    List<App> findByFkAppStoreId(String fkAppStoreId);

    @Query(value = "select * from app a where a.fk_owner_user_account= :userID",nativeQuery = true)
    List<App> findMyApps(@Param("userID") String userID);

    @Transactional
    @Modifying
    @Query(value = "delete from app a where a.app_id = :appId", nativeQuery = true)
    void deleteById(@NotNull @Param("appId") String appId);

    @Query(value = "SELECT * FROM app a WHERE a.name = :appName", nativeQuery = true)
    App findByName(@Param("appName") String appName);

    List<App> findByAppDownloads_FkUser(String fkUser);


}
