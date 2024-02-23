package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IdsPublicKey{
    @JsonProperty("ids:keyType")
    public IdsKeyType getIds_keyType() { 
		 return this.ids_keyType; } 
    public void setIds_keyType(IdsKeyType ids_keyType) { 
		 this.ids_keyType = ids_keyType; } 
    IdsKeyType ids_keyType;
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
    @JsonProperty("ids:keyValue")
    public String getIds_keyValue() { 
		 return this.ids_keyValue; } 
    public void setIds_keyValue(String ids_keyValue) { 
		 this.ids_keyValue = ids_keyValue; } 
    String ids_keyValue;
}
