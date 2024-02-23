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
