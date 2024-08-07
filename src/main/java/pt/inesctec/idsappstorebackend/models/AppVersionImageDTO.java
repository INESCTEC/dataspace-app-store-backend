package pt.inesctec.idsappstorebackend.models;

import jakarta.persistence.Column;
import lombok.*;
import lombok.extern.jackson.Jacksonized;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
public class AppVersionImageDTO {

    private String versionImageId;
    private String componentName;
    private String componentVersion;
    private Date pushDate;
    private String registry_url;
    private String imageType;

    public AppVersionImageDTO() {
    }
}


