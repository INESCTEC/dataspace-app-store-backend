package pt.inesctec.idsappstorebackend.services;

public interface NotificationService {

    void sendNotification(String pushNotificationsToken, String title, String body);
}
