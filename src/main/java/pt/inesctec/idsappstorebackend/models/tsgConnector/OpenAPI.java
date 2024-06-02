package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class OpenAPI {

    private boolean usePolicyEnforcement;
    private String openAPIBaseURL;
    private String[] versions;

    public boolean getUsePolicyEnforcement() { return usePolicyEnforcement; }
    public void setUsePolicyEnforcement(boolean value) { this.usePolicyEnforcement = value; }

    public String getOpenAPIBaseURL() { return openAPIBaseURL; }
    public void setOpenAPIBaseURL(String value) { this.openAPIBaseURL = value; }

    public String[] getVersions() { return versions; }
    public void setVersions(String[] value) { this.versions = value; }
}
