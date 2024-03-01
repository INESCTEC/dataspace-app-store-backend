package pt.inesctec.idsappstorebackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.inesctec.idsappstorebackend.entities.AppPurchase;

import java.util.List;

public interface AppPurchaseRepository extends JpaRepository<AppPurchase,String> {
    List<AppPurchase> findByFkUser(String fkUser);

    AppPurchase findByFkAppIdAndFkUser(String fkAppId, String fkUser);



}
