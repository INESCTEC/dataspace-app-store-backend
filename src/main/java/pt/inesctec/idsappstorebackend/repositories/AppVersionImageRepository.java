package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import pt.inesctec.idsappstorebackend.entities.AppStore;
import pt.inesctec.idsappstorebackend.entities.AppVersionImage;

public interface AppVersionImageRepository extends JpaRepository<AppVersionImage, String> {



    @Transactional
    @Modifying
    @Query(value = "delete from app_version_image a where a.version_image_id = :appVersionImageId", nativeQuery = true)
    void deleteByAppVersionImageId(@Param("appVersionImageId") String appVersionImageId);

    AppVersionImage findByVersionImageId(String versionImageId);

    AppVersionImage findByComponentNameAndComponentVersion(String componentName,String componentVersion);
}
