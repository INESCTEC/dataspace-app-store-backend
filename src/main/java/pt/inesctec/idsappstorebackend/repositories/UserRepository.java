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

    UserAccount findById(String userId);

    @Query(value = "SELECT email FROM user_account u WHERE u.id = :id", nativeQuery = true)
    String getEmail(@Param("id") String id);

    Collection<UserAccount> findByLoginDateLessThan(LocalDateTime date);

}
