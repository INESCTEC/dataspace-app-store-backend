package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IdsDescription{
    @JsonProperty("@value")
    public String getvalue() { 
		 return this.value; } 
    public void setvalue(String value) { 
		 this.value = value; } 
    String value;
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
    @JsonProperty("@language")
    public String getlanguage() { 
		 return this.language; } 
    public void setlanguage(String language) { 
		 this.language = language; } 
    String language;
}
