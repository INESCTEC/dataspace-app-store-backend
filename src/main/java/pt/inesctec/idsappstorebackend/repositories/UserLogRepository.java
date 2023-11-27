package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pt.inesctec.idsappstorebackend.entities.UserLog;

import java.util.UUID;

@Repository
public interface UserLogRepository extends JpaRepository<UserLog, UUID> {
}
