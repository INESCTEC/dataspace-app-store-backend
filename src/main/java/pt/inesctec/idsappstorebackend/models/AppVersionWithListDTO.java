package pt.inesctec.idsappstorebackend.models;


import lombok.*;
import lombok.extern.jackson.Jacksonized;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class AppVersionWithListDTO {


    //Comments to this app version
    private String versionComments;

    //App version
    private String versionId;

    //Certification status / level of one app
    private String certificationStatus;

    private List<AppVersionImageDTO> appVersionImageList;

    public AppVersionWithListDTO() {
    }
}
