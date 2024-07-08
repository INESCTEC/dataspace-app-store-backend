package pt.inesctec.idsappstorebackend.models.tsgConnector;

import java.util.ArrayList;
import java.util.List;
public class ApiKey {

    private String id;
    private String key;
    private List<String> roles = new ArrayList<String>();

    public ApiKey() {
        this.id="default";
        this.key="APIKEY-4DVuWn93ijEo5ZucLgiR";
        this.roles = new ArrayList<>();
        this.roles.add(APPRoles.DATA_APP);
        this.roles.add(APPRoles.PEF_MANAGER);
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getKey() {
        return key;
    }
    public void setKey(String key) {
        this.key = key;
    }
    public List<String> getRoles() {
        return roles;
    }
    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}

