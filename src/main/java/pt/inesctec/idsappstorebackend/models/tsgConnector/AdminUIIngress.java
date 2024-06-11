package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class AdminUIIngress {

    private String path;
    private String rewriteTarget;

    public String getPath() { return path; }
    public void setPath(String value) { this.path = value; }

    public String getRewriteTarget() { return rewriteTarget; }
    public void setRewriteTarget(String value) { this.rewriteTarget = value; }
}
