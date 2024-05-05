package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data
public class AppStoreDTO {

    private String appStoreId;
    private String description;
    private Integer version;

}
