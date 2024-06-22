package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data
public class UpdateUserAccountDTO {
        private String password;
        private String name;
        private String surname;
        private String provider;
        private String sellerWallet;

}
