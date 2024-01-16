package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pt.inesctec.idsappstorebackend.entities.App;

import java.util.UUID;

@Repository
public interface AppRepository extends JpaRepository<App, UUID> {


}
