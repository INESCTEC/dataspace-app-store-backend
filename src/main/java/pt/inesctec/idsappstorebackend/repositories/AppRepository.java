package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pt.inesctec.idsappstorebackend.entities.App;

import java.util.UUID;

@Repository
public interface AppRepository extends JpaRepository<App, UUID> {

    App findByAppId(UUID appId);

    @Transactional
    @Modifying
    @Query(value = "delete from app a where a.app_id = :appId", nativeQuery = true)
    void deleteById(@Param("appId") String appId);
}
