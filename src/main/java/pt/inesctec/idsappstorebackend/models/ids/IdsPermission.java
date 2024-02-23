package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

public class IdsPermission{
    @JsonProperty("ids:action")
    public ArrayList<IdsAction> getIds_action() {
		 return this.ids_action; } 
    public void setIds_action(ArrayList<IdsAction> ids_action) { 
		 this.ids_action = ids_action; } 
    ArrayList<IdsAction> ids_action;
    @JsonProperty("@type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;
    @JsonProperty("ids:target")
    public IdsTarget getIds_target() { 
		 return this.ids_target; } 
    public void setIds_target(IdsTarget ids_target) { 
		 this.ids_target = ids_target; } 
    IdsTarget ids_target;
    @JsonProperty("@id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
}
