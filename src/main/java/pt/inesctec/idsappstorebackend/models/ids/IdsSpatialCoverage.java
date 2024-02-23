package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IdsSpatialCoverage{
    @JsonProperty("ids:latitude")
    public double getIds_latitude() { 
		 return this.ids_latitude; } 
    public void setIds_latitude(double ids_latitude) { 
		 this.ids_latitude = ids_latitude; } 
    double ids_latitude;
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
    @JsonProperty("ids:longitude")
    public double getIds_longitude() { 
		 return this.ids_longitude; } 
    public void setIds_longitude(double ids_longitude) { 
		 this.ids_longitude = ids_longitude; } 
    double ids_longitude;
}
