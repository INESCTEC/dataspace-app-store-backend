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

package pt.inesctec.idsappstorebackend.controllers;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import pt.inesctec.idsappstorebackend.entities.Notification;
import pt.inesctec.idsappstorebackend.models.NotificationInputDTO;
import pt.inesctec.idsappstorebackend.services.IDPService;
import pt.inesctec.idsappstorebackend.services.NotificationService;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;

import java.util.List;
import java.util.UUID;

@CrossOrigin
@RequiredArgsConstructor
@RestController
public class NotificationController {

    @Autowired
    private NotificationService notificationService;
    private final IDPService idp;

    private static final Logger LOG = LoggerFactory.getLogger(AppController.class);

    @PostMapping(AppStorePaths.NOTIFICATION_PATH+ "/create")
    public ResponseEntity<?> createNotification(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @RequestParam("userAccount") String userAccount, @RequestBody NotificationInputDTO notificationInputDTO){
        //String userAccount = idp.getUserIdByAuthenticationPrincipal(principal);
        this.notificationService.createUserNotification(userAccount,notificationInputDTO);
        return ResponseEntity.ok("Notification created for user "+userAccount);
    }

    @GetMapping(AppStorePaths.NOTIFICATION_PATH+ "/list_all")
    public ResponseEntity<?> listAllNotifications(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        List<Notification> notificationList = this.notificationService.getAllNotificationsfromUser(userAccount);
        if(notificationList.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        else {
            return ResponseEntity.ok(notificationList);
        }
    }

    @PutMapping(AppStorePaths.NOTIFICATION_ID + "/mark_as_read")
    public ResponseEntity<?> markAsRead(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @RequestParam("notificationId") UUID notificationId){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        int ret = this.notificationService.markAsReadUserNotification(userAccount,notificationId);
        if(ret==200){
            return ResponseEntity.ok().build();
        }
        if(ret==404){
            return ResponseEntity.notFound().build();
        }
        else{
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping(AppStorePaths.NOTIFICATION_ID)
    public ResponseEntity<?> deleteNotification(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @RequestParam("notificationId") String notificationId){
        this.notificationService.removeUserNotification(notificationId);
        return ResponseEntity.ok().build();

    }



}
