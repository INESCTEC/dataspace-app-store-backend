package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Jacksonized
@Builder
@Data
public class AppStoreDTO {

    private String appStoreId;
    private String description;
    private Integer version;

}
