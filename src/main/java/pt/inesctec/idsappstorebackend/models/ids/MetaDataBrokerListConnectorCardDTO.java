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

package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.ArrayList;

@Builder
@AllArgsConstructor
public class MetaDataBrokerListConnectorCardDTO {
    private String ids_hasEndpoint;

    @JsonProperty("ids_maintainer")
    public IdsMaintainer getIds_maintainer() { 
		 return this.ids_maintainer; } 
    public void setIds_maintainer(IdsMaintainer ids_maintainer) { 
		 this.ids_maintainer = ids_maintainer; } 
    IdsMaintainer ids_maintainer;
    @JsonProperty("ids_outboundModelVersion")
    public String getIds_outboundModelVersion() { 
		 return this.ids_outboundModelVersion; } 
    public void setIds_outboundModelVersion(String ids_outboundModelVersion) { 
		 this.ids_outboundModelVersion = ids_outboundModelVersion; } 
    String ids_outboundModelVersion;

    @JsonProperty("type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;

    @JsonProperty("ids_hasEndpoint")
    public String getIds_hasEndpoint() {
        return this.ids_hasEndpoint; }

    @JsonProperty("ids_curator")
    public IdsCurator getIds_curator() { 
		 return this.ids_curator; } 
    public void setIds_curator(IdsCurator ids_curator) { 
		 this.ids_curator = ids_curator; } 
    IdsCurator ids_curator;

    @JsonProperty("id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
}
