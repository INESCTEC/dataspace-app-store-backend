package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Ingress {

    private String path;
    private String rewriteTarget;
    private String clusterIssuer;
    private String ingressClass;

    public Ingress() {
        this.path="/(.*)";
        this.rewriteTarget = "/$1";
        this.clusterIssuer= "letsencrypt";
    }

    public String getPath() {
        return path;
    }
    public void setPath(String path) {
        this.path = path;
    }
    public String getRewriteTarget() {
        return rewriteTarget;
    }
    public void setRewriteTarget(String rewriteTarget) {
        this.rewriteTarget = rewriteTarget;
    }
    public String getClusterIssuer() {
        return clusterIssuer;
    }
    public void setClusterIssuer(String clusterIssuer) {
        this.clusterIssuer = clusterIssuer;
    }

    public String getIngressClass() {
        return ingressClass;
    }

    public void setIngressClass(String ingressClass) {
        this.ingressClass = ingressClass;
    }
}
