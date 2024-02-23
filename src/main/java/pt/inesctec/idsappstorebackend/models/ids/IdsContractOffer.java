package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

public class IdsContractOffer{
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
    @JsonProperty("ids:permission")
    public ArrayList<IdsPermission> getIds_permission() {
		 return this.ids_permission; } 
    public void setIds_permission(ArrayList<IdsPermission> ids_permission) { 
		 this.ids_permission = ids_permission; } 
    ArrayList<IdsPermission> ids_permission;
    @JsonProperty("@id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
    @JsonProperty("ids:contractEnd")
    public IdsContractEnd getIds_contractEnd() { 
		 return this.ids_contractEnd; } 
    public void setIds_contractEnd(IdsContractEnd ids_contractEnd) { 
		 this.ids_contractEnd = ids_contractEnd; } 
    IdsContractEnd ids_contractEnd;
    @JsonProperty("ids:contractStart")
    public IdsContractStart getIds_contractStart() { 
		 return this.ids_contractStart; } 
    public void setIds_contractStart(IdsContractStart ids_contractStart) { 
		 this.ids_contractStart = ids_contractStart; } 
    IdsContractStart ids_contractStart;
}
