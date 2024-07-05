package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Http_ {
    private String dataApp;
    private String endpoint;
    private String parameters;
    private Boolean policyEnforcement;
    private Boolean delegatedPolicyNegotiation;
    public String getDataApp() {
        return dataApp;
    }
    public void setDataApp(String dataApp) {
        this.dataApp = dataApp;
    }
    public String getEndpoint() {
        return endpoint;
    }
    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }
    public String getParameters() {
        return parameters;
    }
    public void setParameters(String parameters) {
        this.parameters = parameters;
    }
    public Boolean getPolicyEnforcement() {
        return policyEnforcement;
    }
    public void setPolicyEnforcement(Boolean policyEnforcement) {
        this.policyEnforcement = policyEnforcement;
    }
    public Boolean getDelegatedPolicyNegotiation() {
        return delegatedPolicyNegotiation;
    }
    public void setDelegatedPolicyNegotiation(Boolean delegatedPolicyNegotiation) {
        this.delegatedPolicyNegotiation = delegatedPolicyNegotiation;
    }
}
