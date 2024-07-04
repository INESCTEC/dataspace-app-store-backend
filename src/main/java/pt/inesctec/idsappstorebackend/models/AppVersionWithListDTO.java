package pt.inesctec.idsappstorebackend.models;


import lombok.*;
import lombok.extern.jackson.Jacksonized;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class AppVersionWithListDTO {


    //Comments to this app version
    private String versionComments;
    //App version
    private String versionId;

    private String appVersionName;

    //Certification status / level of one app
    private String certificationStatus;

    private Date registrationDate;

    private List<AppVersionImageDTO> appVersionImageList;

    public AppVersionWithListDTO() {
    }
}
