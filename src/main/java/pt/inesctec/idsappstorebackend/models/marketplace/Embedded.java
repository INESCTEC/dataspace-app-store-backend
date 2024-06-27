package pt.inesctec.idsappstorebackend.models.marketplace;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.ArrayList;

@Jacksonized
@Builder
@Data
public class Embedded {
    public ArrayList<Receipt> receipts;
}
