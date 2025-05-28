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

public class IdsRepresentation{
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
    @JsonProperty("@id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
    @JsonProperty("ids:mediaType")
    public IdsMediaType getIds_mediaType() { 
		 return this.ids_mediaType; } 
    public void setIds_mediaType(IdsMediaType ids_mediaType) { 
		 this.ids_mediaType = ids_mediaType; } 
    IdsMediaType ids_mediaType;
    @JsonProperty("ids:instance")
    public ArrayList<IdsInstance> getIds_instance() {
		 return this.ids_instance; } 
    public void setIds_instance(ArrayList<IdsInstance> ids_instance) { 
		 this.ids_instance = ids_instance; } 
    ArrayList<IdsInstance> ids_instance;
}
