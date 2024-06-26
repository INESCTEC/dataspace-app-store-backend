package pt.inesctec.idsappstorebackend.models.ids;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.ArrayList;

@Builder
@AllArgsConstructor
public class MetaDataBrokerListConnectorCardDTO {
    private String ids_hasEndpoint;

    @JsonProperty("ids_maintainer")
    public IdsMaintainer getIds_maintainer() { 
		 return this.ids_maintainer; } 
    public void setIds_maintainer(IdsMaintainer ids_maintainer) { 
		 this.ids_maintainer = ids_maintainer; } 
    IdsMaintainer ids_maintainer;
    @JsonProperty("ids_outboundModelVersion")
    public String getIds_outboundModelVersion() { 
		 return this.ids_outboundModelVersion; } 
    public void setIds_outboundModelVersion(String ids_outboundModelVersion) { 
		 this.ids_outboundModelVersion = ids_outboundModelVersion; } 
    String ids_outboundModelVersion;

    @JsonProperty("type")
    public String gettype() { 
		 return this.type; } 
    public void settype(String type) { 
		 this.type = type; } 
    String type;

    @JsonProperty("ids_hasEndpoint")
    public String getIds_hasEndpoint() {
        return this.ids_hasEndpoint; }

    @JsonProperty("ids_curator")
    public IdsCurator getIds_curator() { 
		 return this.ids_curator; } 
    public void setIds_curator(IdsCurator ids_curator) { 
		 this.ids_curator = ids_curator; } 
    IdsCurator ids_curator;

    @JsonProperty("id")
    public String getid() { 
		 return this.id; } 
    public void setid(String id) { 
		 this.id = id; } 
    String id;
}
