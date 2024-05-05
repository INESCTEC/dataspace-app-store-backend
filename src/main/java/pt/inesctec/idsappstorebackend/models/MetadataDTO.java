package pt.inesctec.idsappstorebackend.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data
public class MetadataDTO {

        @JsonProperty("public")
        private boolean mypublic;

        public MetadataDTO(boolean mypublic) {
            this.mypublic = mypublic;
        }
}
