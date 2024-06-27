package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data
public class AppCreateOrEditDTO {

    //Description of the app characteristics - intentions.
    private String description;

    //name of the App
    private String name;

    //the name of the provider - company - partner that owns the app
    private String provider;

    //to which connector was the App assembled
    private String builtForConnector;

    private String connectorVersion;

    private double price;

    //the URL where the public specification will be available
    private String openAPIURL;

    private String deployURL;

    private String dockerRunCmd;

    //App type
    private String type;

    private boolean billable;

    private String readme;

}
