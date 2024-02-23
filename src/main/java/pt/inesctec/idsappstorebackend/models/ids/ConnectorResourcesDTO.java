package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

public class ConnectorResourcesDTO {
    @JsonProperty("@context")
    public Context getcontext() {
		 return this.context; }
    public void setcontext(Context context) {
		 this.context = context; }
    Context context;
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
    @JsonProperty("ids:offeredResource") 
    public ArrayList<IdsOfferedResource> getIds_offeredResource() {
		 return this.ids_offeredResource; }
    public void setIds_offeredResource(ArrayList<IdsOfferedResource> ids_offeredResource) {
		 this.ids_offeredResource = ids_offeredResource; }
    ArrayList<IdsOfferedResource> ids_offeredResource;
}
