package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class OrchestrationManagerConfig {

    private Boolean enableKubernetes;

    public OrchestrationManagerConfig(Boolean enableKubernetes) {
        this.enableKubernetes = enableKubernetes;
    }

    public Boolean getEnableKubernetes() {
        return enableKubernetes;
    }
    public void setEnableKubernetes(Boolean enableKubernetes) {
        this.enableKubernetes = enableKubernetes;
    }
}
