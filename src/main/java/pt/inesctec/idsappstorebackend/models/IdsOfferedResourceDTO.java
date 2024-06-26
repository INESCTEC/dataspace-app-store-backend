package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data
public class IdsOfferedResourceDTO {

    public String id;
    public String title;
    public String type;

    public IdsOfferedResourceDTO() {
    }
    
}
