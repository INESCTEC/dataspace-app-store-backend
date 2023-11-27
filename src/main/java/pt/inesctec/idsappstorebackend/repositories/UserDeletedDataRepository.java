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
