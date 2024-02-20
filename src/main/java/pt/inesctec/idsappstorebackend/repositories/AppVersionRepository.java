package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import pt.inesctec.idsappstorebackend.entities.AppVersion;

public interface AppVersionRepository extends JpaRepository<AppVersion, String> {
    @Transactional
    void deleteByVersionAndFkAppId(String version, String fkAppId);



}
