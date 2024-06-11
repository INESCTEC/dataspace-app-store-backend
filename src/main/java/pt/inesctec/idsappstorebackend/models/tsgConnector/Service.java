package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Service {

    private long port;
    private String name;
    private AdminUIIngress ingress;

    public long getPort() { return port; }
    public void setPort(long value) { this.port = value; }

    public String getName() { return name; }
    public void setName(String value) { this.name = value; }

    public AdminUIIngress getIngress() { return ingress; }
    public void setIngress(AdminUIIngress value) { this.ingress = value; }
}
