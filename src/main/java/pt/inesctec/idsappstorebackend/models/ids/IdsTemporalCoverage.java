package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IdsTemporalCoverage{
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
    @JsonProperty("ids:begin")
    public IdsBegin getIds_begin() { 
		 return this.ids_begin; } 
    public void setIds_begin(IdsBegin ids_begin) { 
		 this.ids_begin = ids_begin; } 
    IdsBegin ids_begin;
    @JsonProperty("ids:end")
    public IdsEnd getIds_end() { 
		 return this.ids_end; } 
    public void setIds_end(IdsEnd ids_end) { 
		 this.ids_end = ids_end; } 
    IdsEnd ids_end;
    @JsonProperty("@id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
}
