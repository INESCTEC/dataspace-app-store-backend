package pt.inesctec.idsappstorebackend.models.marketplace;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Date;

@Jacksonized
@Builder
@Data
public class Receipt {

    public int id;
    public String hash;
    public Object blockHash;
    public Object blockNumber;
    public Date purchaseDate;
    public String sellerId;
    public String sellerWallet;
    public String buyerId;
    public String buyerWallet;
    public String appId;
    public String name;
    public String description;
    public double price;
    public Links _links;
}
