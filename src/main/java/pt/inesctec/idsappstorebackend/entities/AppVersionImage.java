package pt.inesctec.idsappstorebackend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class AppVersionImage {

    @Id
    @UuidGenerator
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(length = 10, columnDefinition = "varchar", nullable = false, updatable = false)
    private String versionImageId;

    @Column
    private String fkAppVersionId;

    @Column
    private String componentName;
    @Column
    //docker or exe
    private String imageType;
    @Column
    private String componentVersion;
    @Column
    private String registryImageURLName;


}
