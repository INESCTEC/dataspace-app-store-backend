package pt.inesctec.idsappstorebackend.models;

import jakarta.persistence.Column;
import lombok.*;
import lombok.extern.jackson.Jacksonized;

@Getter
@Setter
@AllArgsConstructor
public class AppVersionImageDTO {

    private String componentName;
    private String componentVersion;

    public AppVersionImageDTO() {
    }
}


