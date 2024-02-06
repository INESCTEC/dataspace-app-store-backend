package pt.inesctec.idsappstorebackend.models;

import jakarta.persistence.Version;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Jacksonized
@Builder
@Data
public class AppCreateDTO {

    //Description of the app characteristics - intentions.
    private String description;

    //name of the App
    private String name;

    //the name of the provider - company - partner that owns the app
    private String provider;

    //to which connector was the App assembled
    private String builtForConnector;

    private double connectorVersion;

    //the URL where the public specification will be available
    private String openAPIURL;

    @Version
    private Integer version;

}
