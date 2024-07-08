package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class AdminUi {

    private Boolean enabled;
    private String image;
    private Ingress_ ingress;
    private String nodePort;

    public String getNodePort() {
        return nodePort;
    }

    public void setNodePort(String nodePort) {
        this.nodePort = nodePort;
    }

    public AdminUi() {
        this.enabled=true;
        Ingress_ ingress_obj= new Ingress_();
        ingress_obj.setPath("/ui/(.*)");
        ingress_obj.setRewriteTarget("/$1");
        this.ingress = ingress_obj;
    }

    public Boolean getEnabled() {
        return enabled;
    }
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public Ingress_ getIngress() {
        return ingress;
    }
    public void setIngress(Ingress_ ingress) {
        this.ingress = ingress;
    }
}
