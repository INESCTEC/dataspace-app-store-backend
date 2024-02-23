package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IdsBegin{
    @JsonProperty("ids:dateTime")
    public IdsDateTime getIds_dateTime() {
		 return this.ids_dateTime; }
    public void setIds_dateTime(IdsDateTime ids_dateTime) { 
		 this.ids_dateTime = ids_dateTime; } 
    IdsDateTime ids_dateTime;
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
