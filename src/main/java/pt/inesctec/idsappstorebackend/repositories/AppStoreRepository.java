package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pt.inesctec.idsappstorebackend.entities.AppStore;

import java.util.UUID;

@Repository
public interface AppStoreRepository extends JpaRepository<AppStore, UUID> {

}
