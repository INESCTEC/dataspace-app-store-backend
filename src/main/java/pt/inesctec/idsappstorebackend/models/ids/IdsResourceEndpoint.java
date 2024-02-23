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
