package pt.inesctec.idsappstorebackend.models.tsgConnector;

import java.util.ArrayList;
import java.util.List;
public class Security {
    private List<ApiKey> apiKeys = new ArrayList<ApiKey>();
    private List<User> users = new ArrayList<User>();
    public List<ApiKey> getApiKeys() {
        return apiKeys;
    }
    public void setApiKeys(List<ApiKey> apiKeys) {
        this.apiKeys = apiKeys;
    }
    public List<User> getUsers() {
        return users;
    }
    public void setUsers(List<User> users) {
        this.users = users;
    }
}
