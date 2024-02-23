package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IdsHasDefaultEndpoint{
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
    @JsonProperty("@id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
}
