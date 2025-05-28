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
import org.hibernate.validator.constraints.Length;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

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
    private Timestamp registrationDate;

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
    private String connectorVersion;

    //the URL where the public specification will be available
    @Column
    private String openAPIURL;

    //the URL where the public app is available
    @Column
    private String deployURL;

    @Column
    private String dockerRunCmd;

    //the base URL that will be provided for an APP to be pushed to the registry
    @Column
    private String registryBaseURL;

    @Column
    private String uiUrl;

    //user that owns this app
    @Column
    private String fkOwnerUserAccount;

    //overall certification based on the highest certification level for all versions.
    @Column
    private String certificationStatus;

    @Column
    private double price;

    //App type
    @Column
    private String type;

    @Column
    private String sellerWallet;

    //If this app is to be bought or is for free. i.e., billable --> is to be bought.
    @Column
    private boolean billable;

    //App store instance where this app belongs
    private String fkAppStoreId;

    @OneToMany(mappedBy = "fkAppId", cascade = CascadeType.ALL)
    private List<AppVersion> appVersionList;

    @OneToMany(mappedBy = "fkAppId", cascade = CascadeType.ALL)
    private List<AppPurchase> appDownloads;

    public void addAppVersion(AppVersion appVersion){
        this.appVersionList.add(appVersion);
    }

    @Column(length = 65000)
    public String readme;

}