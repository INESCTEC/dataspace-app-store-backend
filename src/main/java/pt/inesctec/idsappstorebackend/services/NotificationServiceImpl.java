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

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.entities.Notification;
import pt.inesctec.idsappstorebackend.models.NotificationInputDTO;
import pt.inesctec.idsappstorebackend.repositories.NotificationRepository;
import pt.inesctec.idsappstorebackend.repositories.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    NotificationRepository notificationRepository;

    @Autowired
    UserRepository userRepository;

    UserService userService;
    EmailService emailService;

    @Override
    public void createUserNotification(String userAccount, NotificationInputDTO notificationInputDTO) {
        if(userAccount !=null){
            Notification notification = new Notification();
            notification.setMessage(notificationInputDTO.getMessage());
            notification.setType(notificationInputDTO.getType());
            notification.setRead(false);
            notification.setRegDate(LocalDateTime.now());
            notification.setFkUser(userAccount);
            notification.setAppId(notificationInputDTO.getAppId());
            this.notificationRepository.save(notification);
        }
    }

    @Override
    public int markAsReadUserNotification(String userAccount, UUID notificationId) {
        Notification notification = this.notificationRepository.findByNotificationId(notificationId);
        if(notification!= null && notification.getFkUser().equals(userAccount)){
            notification.setRead(true);
            this.notificationRepository.save(notification);
            return 200;
        }
        else{
            return 404;
        }

    }

    @Override
    public void removeUserNotification(String notificationId) {
        this.notificationRepository.deleteByNotificationId(notificationId);

    }

    @Override
    public List<Notification> getAllNotificationsfromUser(String userAccount) {
        return this.notificationRepository.findByFkUser(userAccount);
    }
}
