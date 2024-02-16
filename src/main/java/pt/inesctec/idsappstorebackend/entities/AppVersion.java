package pt.inesctec.idsappstorebackend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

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



}
