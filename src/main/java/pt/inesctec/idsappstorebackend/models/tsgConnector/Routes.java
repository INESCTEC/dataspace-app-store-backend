package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Routes {
    private Egress egress;
    private RouteIngress ingress;
    public Egress getEgress() {
        return egress;
    }
    public void setEgress(Egress egress) {
        this.egress = egress;
    }
    public RouteIngress getIngress() {
        return ingress;
    }
    public void setIngress(RouteIngress ingress) {
        this.ingress = ingress;
    }
}
