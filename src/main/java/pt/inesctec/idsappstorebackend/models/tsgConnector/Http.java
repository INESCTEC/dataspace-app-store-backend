package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Http {
    private String endpoint;
    private Boolean policyEnforcement;
    public String getEndpoint() {
        return endpoint;
    }
    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }
    public Boolean getPolicyEnforcement() {
        return policyEnforcement;
    }
    public void setPolicyEnforcement(Boolean policyEnforcement) {
        this.policyEnforcement = policyEnforcement;
    }
}
