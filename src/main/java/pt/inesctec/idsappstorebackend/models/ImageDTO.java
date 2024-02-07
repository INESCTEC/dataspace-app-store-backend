package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data
public class ImageDTO {
    private String imageName;
    private String imageTag;
}
