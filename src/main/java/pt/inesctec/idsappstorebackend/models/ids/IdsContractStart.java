package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class IdsContractStart{
    @JsonProperty("@value")
    public Date getvalue() { 
		 return this.value; } 
    public void setvalue(Date value) { 
		 this.value = value; } 
    Date value;
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
}
