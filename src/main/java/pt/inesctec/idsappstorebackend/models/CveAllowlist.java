package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.ArrayList;
import java.util.Date;

@Jacksonized
@Builder
@Data
public class CveAllowlist {

    public Date creation_time;
    public int id;
    public ArrayList<Object> items;
    public int project_id;
    public Date update_time;

}
