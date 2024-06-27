package pt.inesctec.idsappstorebackend.models.marketplace;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder
@Data
public class MarketPlaceTxnReceiptDTO {
    public Embedded _embedded;
    public Links _links;
}
