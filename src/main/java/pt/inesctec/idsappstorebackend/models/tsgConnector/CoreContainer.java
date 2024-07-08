package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class CoreContainer {

    private String image;
    private Ingress ingress;
    private Environment[] environment;
    private NodePort nodePort;

    public NodePort getNodePort() {
        return nodePort;
    }

    public void setNodePort(NodePort nodePort) {
        this.nodePort = nodePort;
    }

    public Environment[] getEnvironment() {
        return environment;
    }

    public void setEnvironment(Environment[] environment) {
        this.environment = environment;
    }

    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public Ingress getIngress() {
        return ingress;
    }
    public void setIngress(Ingress ingress) {
        this.ingress = ingress;
    }
}
