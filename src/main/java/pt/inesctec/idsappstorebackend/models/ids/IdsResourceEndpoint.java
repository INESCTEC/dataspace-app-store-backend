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

import java.util.ArrayList;

public class IdsResourceEndpoint{
    @JsonProperty("ids:endpointDocumentation")
    public ArrayList<IdsEndpointDocumentation> getIds_endpointDocumentation() { 
		 return this.ids_endpointDocumentation; } 
    public void setIds_endpointDocumentation(ArrayList<IdsEndpointDocumentation> ids_endpointDocumentation) { 
		 this.ids_endpointDocumentation = ids_endpointDocumentation; } 
    ArrayList<IdsEndpointDocumentation> ids_endpointDocumentation;
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
    @JsonProperty("ids:accessURL")
    public IdsAccessURL getIds_accessURL() { 
		 return this.ids_accessURL; } 
    public void setIds_accessURL(IdsAccessURL ids_accessURL) { 
		 this.ids_accessURL = ids_accessURL; } 
    IdsAccessURL ids_accessURL;
    @JsonProperty("ids:path")
    public String getIds_path() { 
		 return this.ids_path; } 
    public void setIds_path(String ids_path) { 
		 this.ids_path = ids_path; } 
    String ids_path;
    @JsonProperty("@id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
}
