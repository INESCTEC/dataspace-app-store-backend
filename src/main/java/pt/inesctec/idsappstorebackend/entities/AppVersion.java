package pt.inesctec.idsappstorebackend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.util.Objects;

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

    @Column
    private String versionComments;

    @Column
    private String fkAppId;

    @Column
    private String digest;

    private String version;

    //Certification status / level of one app
    @Column
    private String certificationStatus;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AppVersion that)) return false;
        return Objects.equals(getAppVersionId(), that.getAppVersionId()) && Objects.equals(getVersionComments(), that.getVersionComments()) && Objects.equals(getFkAppId(), that.getFkAppId()) && Objects.equals(getDigest(), that.getDigest()) && Objects.equals(getVersion(), that.getVersion()) && Objects.equals(getCertificationStatus(), that.getCertificationStatus());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getAppVersionId(), getVersionComments(), getFkAppId(), getDigest(), getVersion(), getCertificationStatus());
    }
}
