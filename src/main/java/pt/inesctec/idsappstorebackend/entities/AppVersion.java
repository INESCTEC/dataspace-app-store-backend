/*
 *
 *  * Copyright (C) [2025], INESC TEC
 *  *
 *  * This software is authored by:
 *  * Fábio André Castanheira Luís Coelho
 *  *
 *  * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *  * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU Affero General Public License for more details.
 *  * You should have received a copy of the GNU Affero General Public License along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *  *
 *
 */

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
