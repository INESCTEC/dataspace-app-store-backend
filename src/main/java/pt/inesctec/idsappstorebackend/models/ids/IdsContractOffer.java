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

public class IdsContractOffer{
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
    @JsonProperty("ids:permission")
    public ArrayList<IdsPermission> getIds_permission() {
		 return this.ids_permission; } 
    public void setIds_permission(ArrayList<IdsPermission> ids_permission) { 
		 this.ids_permission = ids_permission; } 
    ArrayList<IdsPermission> ids_permission;
    @JsonProperty("@id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
    @JsonProperty("ids:contractEnd")
    public IdsContractEnd getIds_contractEnd() { 
		 return this.ids_contractEnd; } 
    public void setIds_contractEnd(IdsContractEnd ids_contractEnd) { 
		 this.ids_contractEnd = ids_contractEnd; } 
    IdsContractEnd ids_contractEnd;
    @JsonProperty("ids:contractStart")
    public IdsContractStart getIds_contractStart() { 
		 return this.ids_contractStart; } 
    public void setIds_contractStart(IdsContractStart ids_contractStart) { 
		 this.ids_contractStart = ids_contractStart; } 
    IdsContractStart ids_contractStart;
}
