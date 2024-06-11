package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class CoreContainerIngress {
    private String path;
    private String rewriteTarget;
    private String clusterIssuer;

    public String getPath() { return path; }
    public void setPath(String value) { this.path = value; }

    public String getRewriteTarget() { return rewriteTarget; }
    public void setRewriteTarget(String value) { this.rewriteTarget = value; }

    public String getClusterIssuer() { return clusterIssuer; }
    public void setClusterIssuer(String value) { this.clusterIssuer = value; }
}
