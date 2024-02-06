package pt.inesctec.idsappstorebackend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;


import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class App {


    @Id
    @UuidGenerator
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(length = 36, columnDefinition = "varchar", nullable = false, updatable = false)
    private UUID appId;

    //if this app is active
    private boolean active;

    //if this app is visible in the dashboard
    private boolean visible;

    @CreationTimestamp
    private LocalDateTime registrationDate;

    //Description of the app characteristics - intentions.
    private String description;

    //name of the App
    private String name;

    //the name of the provider - company - partner that owns the app
    private String provider;

    //to which connector was the App assembled
    private String builtForConnector;

    //target version for the connector reference implementation
    private double connectorVersion;

    //the URL where the public specification will be available
    private String openAPIURL;

    //Certification status / level of one app
    private String certificationStatus;

    //user that owns this app
    private String fkOwnerUserAccount;

    //App store instance where this app belongs
    private UUID fkAppStoreId;

    @Version
    private Integer version;

}
