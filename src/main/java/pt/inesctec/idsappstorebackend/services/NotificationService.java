package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.entities.Notification;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.models.NotificationInputDTO;

import java.util.List;
import java.util.UUID;

public interface NotificationService {
    public void createUserNotification(String userAccount, NotificationInputDTO notificationInputDTO);

    public int markAsReadUserNotification(String userAccount, UUID notificationId) ;

    public void removeUserNotification(String notificationId);

    public List<Notification> getAllNotificationsfromUser(String userAccount);



}
