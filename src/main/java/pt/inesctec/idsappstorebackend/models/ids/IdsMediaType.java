package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IdsMediaType{
    @JsonProperty("ids:filenameExtension")
    public String getIds_filenameExtension() { 
		 return this.ids_filenameExtension; } 
    public void setIds_filenameExtension(String ids_filenameExtension) { 
		 this.ids_filenameExtension = ids_filenameExtension; } 
    String ids_filenameExtension;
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
}
