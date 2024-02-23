package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Context{

    String idsc;
    @JsonProperty("ids")
    public String getIds() { 
		 return this.ids; } 
    public void setIds(String ids) { 
		 this.ids = ids; } 
    String ids;
    @JsonProperty("idsc")
    public String getIdsc() { 
		 return this.idsc; } 
    public void setIdsc(String idsc) { 
		 this.idsc = idsc; } 

}
