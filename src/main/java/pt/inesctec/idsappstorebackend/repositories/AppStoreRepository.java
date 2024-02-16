package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pt.inesctec.idsappstorebackend.entities.AppStore;

import java.util.UUID;

@Repository
public interface AppStoreRepository extends JpaRepository<AppStore, String> {

    AppStore findByAppStoreId(String storeId);

    @Transactional
    @Modifying
    @Query(value = "delete from app_store a where a.app_store_id = :uuid", nativeQuery = true)
    void deleteById(@Param("uuid") String uuid);

}
