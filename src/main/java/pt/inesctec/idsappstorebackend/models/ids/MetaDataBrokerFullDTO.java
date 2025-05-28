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

public class MetaDataBrokerFullDTO {
    @JsonProperty("ids:maintainer")
    public IdsMaintainer getIds_maintainer() { 
		 return this.ids_maintainer; } 
    public void setIds_maintainer(IdsMaintainer ids_maintainer) { 
		 this.ids_maintainer = ids_maintainer; } 
    IdsMaintainer ids_maintainer;
    @JsonProperty("ids:outboundModelVersion")
    public String getIds_outboundModelVersion() { 
		 return this.ids_outboundModelVersion; } 
    public void setIds_outboundModelVersion(String ids_outboundModelVersion) { 
		 this.ids_outboundModelVersion = ids_outboundModelVersion; } 
    String ids_outboundModelVersion;
    @JsonProperty("ids:inboundModelVersion")
    public ArrayList<String> getIds_inboundModelVersion() { 
		 return this.ids_inboundModelVersion; } 
    public void setIds_inboundModelVersion(ArrayList<String> ids_inboundModelVersion) { 
		 this.ids_inboundModelVersion = ids_inboundModelVersion; } 
    ArrayList<String> ids_inboundModelVersion;
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
    @JsonProperty("ids:description")
    public ArrayList<IdsDescription> getIds_description() { 
		 return this.ids_description; } 
    public void setIds_description(ArrayList<IdsDescription> ids_description) { 
		 this.ids_description = ids_description; } 
    ArrayList<IdsDescription> ids_description;
    @JsonProperty("@context")
    public Context getcontext() { 
		 return this.context; } 
    public void setcontext(Context context) { 
		 this.context = context; } 
    Context context;
    @JsonProperty("ids:securityProfile")
    public IdsSecurityProfile getIds_securityProfile() { 
		 return this.ids_securityProfile; } 
    public void setIds_securityProfile(IdsSecurityProfile ids_securityProfile) { 
		 this.ids_securityProfile = ids_securityProfile; } 
    IdsSecurityProfile ids_securityProfile;
    @JsonProperty("ids:publicKey")
    public IdsPublicKey getIds_publicKey() { 
		 return this.ids_publicKey; } 
    public void setIds_publicKey(IdsPublicKey ids_publicKey) { 
		 this.ids_publicKey = ids_publicKey; } 
    IdsPublicKey ids_publicKey;
    @JsonProperty("ids:hasEndpoint")
    public ArrayList<IdsHasEndpoint> getIds_hasEndpoint() { 
		 return this.ids_hasEndpoint; } 
    public void setIds_hasEndpoint(ArrayList<IdsHasEndpoint> ids_hasEndpoint) { 
		 this.ids_hasEndpoint = ids_hasEndpoint; } 
    ArrayList<IdsHasEndpoint> ids_hasEndpoint;
    @JsonProperty("ids:title")
    public ArrayList<IdsTitle> getIds_title() { 
		 return this.ids_title; } 
    public void setIds_title(ArrayList<IdsTitle> ids_title) { 
		 this.ids_title = ids_title; } 
    ArrayList<IdsTitle> ids_title;
    @JsonProperty("ids:curator")
    public IdsCurator getIds_curator() { 
		 return this.ids_curator; } 
    public void setIds_curator(IdsCurator ids_curator) { 
		 this.ids_curator = ids_curator; } 
    IdsCurator ids_curator;
    @JsonProperty("ids:resourceCatalog")
    public ArrayList<IdsResourceCatalog> getIds_resourceCatalog() { 
		 return this.ids_resourceCatalog; } 
    public void setIds_resourceCatalog(ArrayList<IdsResourceCatalog> ids_resourceCatalog) { 
		 this.ids_resourceCatalog = ids_resourceCatalog; } 
    ArrayList<IdsResourceCatalog> ids_resourceCatalog;
    @JsonProperty("@id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
    @JsonProperty("ids:hasDefaultEndpoint")
    public IdsHasDefaultEndpoint getIds_hasDefaultEndpoint() { 
		 return this.ids_hasDefaultEndpoint; } 
    public void setIds_hasDefaultEndpoint(IdsHasDefaultEndpoint ids_hasDefaultEndpoint) { 
		 this.ids_hasDefaultEndpoint = ids_hasDefaultEndpoint; } 
    IdsHasDefaultEndpoint ids_hasDefaultEndpoint;
}
