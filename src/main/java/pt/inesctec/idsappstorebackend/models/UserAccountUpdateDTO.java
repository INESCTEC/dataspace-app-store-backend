package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Set;

@Jacksonized
@Builder
@Data
public class UserAccountUpdateDTO {
    private String country;
    private String zipCode;
    private String notificationToken;
    private Integer household;
    private Integer children;
    private Integer version;
    private Set<String> devices;
}
