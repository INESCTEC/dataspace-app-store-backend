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
import org.springframework.transaction.annotation.Transactional;
import pt.inesctec.idsappstorebackend.entities.Notification;

import java.util.List;
import java.util.UUID;

public interface NotificationRepository extends JpaRepository<Notification, UUID> {

    List<Notification> findByFkUser(String user);

    List<Notification> findByFkUserAndIsReadIsFalse(String user);

    Notification findByNotificationId(UUID id);

    //@Query(value = "select distinct fk_user from notification where notification.is_read=false",nativeQuery = true)
    //List<String> distinctUserwihUnreadNotifications();

    @Transactional
    @Modifying
    @Query(value="delete from notification a where a.notification_Id = :notificationId", nativeQuery = true)
    void deleteByNotificationId(@Param("notificationId") String notificationId);
}
