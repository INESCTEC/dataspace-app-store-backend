package pt.inesctec.idsappstorebackend.models.tsgConnector;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class User {

    private String id;
    private String password;
    private List<String> roles = new ArrayList<String>();

    public User() {
        this.id = "amdin";
        this.password = "$2a$12$q0rBD9B7C8Xuj9V/tLb0xOnJuX2v9cll6AqBoO4oOybCsGDPVfpf6";
        this.roles = new ArrayList<>();
        this.roles.add(APPRoles.ADMIN);
    }

    public String getId() {
            return id;
        }
        public void setId(String id) {
            this.id = id;
        }
        public String getPassword() {
            return password;
        }
        public void setPassword(String password) {
            this.password = password;
        }
        public List<String> getRoles() {
            return roles;
        }
        public void setRoles(List<String> roles) {
            this.roles = roles;
        }

}
