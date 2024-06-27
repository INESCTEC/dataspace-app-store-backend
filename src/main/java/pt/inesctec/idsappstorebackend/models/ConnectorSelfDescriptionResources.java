package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;
import java.util.List;

import java.util.ArrayList;

@Data
public class ConnectorSelfDescriptionResources {

    public String id;
    public String description;
    public String name;
    public List<IdsOfferedResourceDTO> resourceCatalog;


    public ConnectorSelfDescriptionResources() {
    }
}
