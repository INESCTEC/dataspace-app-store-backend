package pt.inesctec.idsappstorebackend.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data
public class Metadata {
    @JsonProperty("public")
    public String mypublic;
}
