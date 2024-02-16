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
