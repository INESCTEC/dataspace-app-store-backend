package pt.inesctec.idsappstorebackend.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data

public class HarborCreateProjectDTO {
    private String project_name;
    @JsonProperty("public")
    private boolean mypublic;
    private MetadataDTO metadata;


    public HarborCreateProjectDTO(String project_name, boolean mypublic, MetadataDTO metadata) {
        this.project_name = project_name;
        this.mypublic = mypublic;
        this.metadata = metadata;
    }
}
