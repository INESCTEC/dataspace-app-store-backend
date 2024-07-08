package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data
public class UserAccountIDSInfoDTO {

    private String idsid;
    private String curator;
    private String maintainer;

    public UserAccountIDSInfoDTO(String idsid, String curator, String maintainer) {
        this.idsid = idsid;
        this.curator = curator;
        this.maintainer = maintainer;
    }
}
