package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Jacksonized
@Builder
@Data
public class HarborProjectListDTO {

    private List<HarborProjectDTO> harborProjectDTOList;
}
