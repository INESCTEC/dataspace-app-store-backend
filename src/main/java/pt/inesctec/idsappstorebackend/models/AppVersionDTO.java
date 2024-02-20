package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data
public class AppVersionDTO {

    //Comments to this app version
    private String versionComments;

    //App version
    private String version;

    //Certification status / level of one app
    private String certificationStatus;

}
