package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IdsInstance{
    @JsonProperty("ids:byteSize")
    public int getIds_byteSize() { 
		 return this.ids_byteSize; } 
    public void setIds_byteSize(int ids_byteSize) { 
		 this.ids_byteSize = ids_byteSize; } 
    int ids_byteSize;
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
    @JsonProperty("ids:fileName")
    public String getIds_fileName() { 
		 return this.ids_fileName; } 
    public void setIds_fileName(String ids_fileName) { 
		 this.ids_fileName = ids_fileName; } 
    String ids_fileName;
}
