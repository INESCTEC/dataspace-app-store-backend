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

public class IdsOfferedResource{
    @JsonProperty("ids:sovereign")
    public IdsSovereign getIds_sovereign() { 
		 return this.ids_sovereign; } 
    public void setIds_sovereign(IdsSovereign ids_sovereign) { 
		 this.ids_sovereign = ids_sovereign; } 
    IdsSovereign ids_sovereign;
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
    @JsonProperty("ids:title")
    public ArrayList<IdsTitle> getIds_title() {
		 return this.ids_title; } 
    public void setIds_title(ArrayList<IdsTitle> ids_title) { 
		 this.ids_title = ids_title; } 
    ArrayList<IdsTitle> ids_title;
    @JsonProperty("@id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
    @JsonProperty("ids:resourceEndpoint")
    public ArrayList<IdsResourceEndpoint> getIds_resourceEndpoint() { 
		 return this.ids_resourceEndpoint; } 
    public void setIds_resourceEndpoint(ArrayList<IdsResourceEndpoint> ids_resourceEndpoint) { 
		 this.ids_resourceEndpoint = ids_resourceEndpoint; } 
    ArrayList<IdsResourceEndpoint> ids_resourceEndpoint;
    @JsonProperty("ids:keyword")
    public ArrayList<IdsKeyword> getIds_keyword() { 
		 return this.ids_keyword; } 
    public void setIds_keyword(ArrayList<IdsKeyword> ids_keyword) { 
		 this.ids_keyword = ids_keyword; } 
    ArrayList<IdsKeyword> ids_keyword;
    @JsonProperty("ids:spatialCoverage")
    public ArrayList<IdsSpatialCoverage> getIds_spatialCoverage() { 
		 return this.ids_spatialCoverage; } 
    public void setIds_spatialCoverage(ArrayList<IdsSpatialCoverage> ids_spatialCoverage) { 
		 this.ids_spatialCoverage = ids_spatialCoverage; } 
    ArrayList<IdsSpatialCoverage> ids_spatialCoverage;
    @JsonProperty("ids:contentStandard")
    public IdsContentStandard getIds_contentStandard() { 
		 return this.ids_contentStandard; } 
    public void setIds_contentStandard(IdsContentStandard ids_contentStandard) { 
		 this.ids_contentStandard = ids_contentStandard; } 
    IdsContentStandard ids_contentStandard;
    @JsonProperty("ids:temporalCoverage")
    public ArrayList<IdsTemporalCoverage> getIds_temporalCoverage() { 
		 return this.ids_temporalCoverage; } 
    public void setIds_temporalCoverage(ArrayList<IdsTemporalCoverage> ids_temporalCoverage) { 
		 this.ids_temporalCoverage = ids_temporalCoverage; } 
    ArrayList<IdsTemporalCoverage> ids_temporalCoverage;
    @JsonProperty("ids:version")
    public String getIds_version() { 
		 return this.ids_version; } 
    public void setIds_version(String ids_version) { 
		 this.ids_version = ids_version; } 
    String ids_version;
    @JsonProperty("ids:representation")
    public ArrayList<IdsRepresentation> getIds_representation() { 
		 return this.ids_representation; } 
    public void setIds_representation(ArrayList<IdsRepresentation> ids_representation) { 
		 this.ids_representation = ids_representation; } 
    ArrayList<IdsRepresentation> ids_representation;
    @JsonProperty("ids:standardLicense")
    public IdsStandardLicense getIds_standardLicense() { 
		 return this.ids_standardLicense; } 
    public void setIds_standardLicense(IdsStandardLicense ids_standardLicense) { 
		 this.ids_standardLicense = ids_standardLicense; } 
    IdsStandardLicense ids_standardLicense;
    @JsonProperty("ids:created")
    public IdsCreated getIds_created() { 
		 return this.ids_created; } 
    public void setIds_created(IdsCreated ids_created) { 
		 this.ids_created = ids_created; } 
    IdsCreated ids_created;
    @JsonProperty("ids:description")
    public ArrayList<IdsDescription> getIds_description() { 
		 return this.ids_description; } 
    public void setIds_description(ArrayList<IdsDescription> ids_description) { 
		 this.ids_description = ids_description; } 
    ArrayList<IdsDescription> ids_description;
    @JsonProperty("ids:contractOffer")
    public ArrayList<IdsContractOffer> getIds_contractOffer() { 
		 return this.ids_contractOffer; } 
    public void setIds_contractOffer(ArrayList<IdsContractOffer> ids_contractOffer) { 
		 this.ids_contractOffer = ids_contractOffer; } 
    ArrayList<IdsContractOffer> ids_contractOffer;
    @JsonProperty("ids:publisher")
    public IdsPublisher getIds_publisher() { 
		 return this.ids_publisher; } 
    public void setIds_publisher(IdsPublisher ids_publisher) { 
		 this.ids_publisher = ids_publisher; } 
    IdsPublisher ids_publisher;
    @JsonProperty("ids:language")
    public ArrayList<IdsLanguage> getIds_language() { 
		 return this.ids_language; } 
    public void setIds_language(ArrayList<IdsLanguage> ids_language) { 
		 this.ids_language = ids_language; } 
    ArrayList<IdsLanguage> ids_language;
}
