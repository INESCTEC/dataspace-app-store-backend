package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import pt.inesctec.idsappstorebackend.entities.AppVersion;


public interface AppVersionRepository extends JpaRepository<AppVersion, String> {
    AppVersion findByAppVersionIdAndFkAppId(String appVersionId, String fkAppId);

    @Transactional
    @Modifying
    @Query(value = "delete from app_version a where a.app_version_id = :appVersionId", nativeQuery = true)
    void deleteByAppVersion(@Param("appVersionId") String appVersionId);

}
