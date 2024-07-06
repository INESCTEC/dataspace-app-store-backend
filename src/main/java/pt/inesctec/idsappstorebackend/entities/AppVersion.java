package pt.inesctec.idsappstorebackend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.sql.Timestamp;
import java.util.List;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class AppVersion {

    @Id
    @UuidGenerator
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(length = 10, columnDefinition = "varchar", nullable = false, updatable = false)
    private String appVersionId;

    @CreationTimestamp
    private Timestamp registrationDate;

    @Column
    private String versionComments;

    @Column
    private String fkAppId;

    private String version;

    //Certification status / level of one app
    @Column
    private String certificationStatus;

    @Column
    private boolean hasComposeFile;

    @Column
    private boolean hasConnectroDeployYaml

            ;

    @OneToMany(mappedBy = "fkAppVersionId",cascade = CascadeType.ALL)
    private List<AppVersionImage> appVersionImageList;


}
