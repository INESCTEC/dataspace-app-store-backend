package pt.inesctec.idsappstorebackend.models;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.ArrayList;
import java.util.Date;

@Jacksonized
@Builder
@Data
public class HarborProjectDTO {

    public Date creation_time;
    public int current_user_role_id;
    public ArrayList<Integer> current_user_role_ids;
    public CveAllowlist cve_allowlist;
    public Metadata metadata;
    public String name;
    public int owner_id;
    public String owner_name;
    public int project_id;
    public int repo_count;
    public Date update_time;
}
