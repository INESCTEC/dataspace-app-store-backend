package pt.inesctec.idsappstorebackend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;


import java.time.LocalDateTime;
import java.util.List;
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
    private String appId;

    //if this app is active
    @Column
    private boolean active;

    //if this app is visible in the dashboard
    @Column
    private boolean visible;

    @CreationTimestamp
    private LocalDateTime registrationDate;

    //Description of the app characteristics - intentions.
    @Column
    private String description;

    //name of the App
    @Column
    private String name;

    //the name of the provider - company - partner that owns the app
    @Column
    private String provider;

    //to which connector was the App assembled
    @Column
    private String builtForConnector;

    //target version for the connector reference implementation
    @Column
    private double connectorVersion;

    //the URL where the public specification will be available
    @Column
    private String openAPIURL;

    //the base URL that will be provided for an APP to be pushed to the registry
    @Column
    private String registryBaseURL;

    //Certification status / level of one app
    @Column
    private String certificationStatus;

    //user that owns this app
    @Column
    private String fkOwnerUserAccount;

    //App store instance where this app belongs
    private String fkAppStoreId;
    @Version
    private Integer version;

    @OneToMany(mappedBy = "fkAppId", cascade = CascadeType.ALL)
    private List<AppVersion> appList;

}
