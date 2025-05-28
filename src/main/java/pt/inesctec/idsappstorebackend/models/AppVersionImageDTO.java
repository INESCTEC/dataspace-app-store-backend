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

package pt.inesctec.idsappstorebackend.models;

import jakarta.persistence.Column;
import lombok.*;
import lombok.extern.jackson.Jacksonized;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
public class AppVersionImageDTO {

    private String versionImageId;
    private String componentName;
    private String componentVersion;
    private Date pushDate;
    private String registry_url;
    private String imageType;

    public AppVersionImageDTO() {
    }
}


