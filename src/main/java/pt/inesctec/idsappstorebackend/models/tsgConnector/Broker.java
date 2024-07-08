package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Broker {

    private String id;
    private String address;
    private Boolean autoRegister;

    public Broker(String id, String address, Boolean autoRegister) {
        this.id = id;
        this.address = address;
        this.autoRegister = autoRegister;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public Boolean getAutoRegister() {
        return autoRegister;
    }
    public void setAutoRegister(Boolean autoRegister) {
        this.autoRegister = autoRegister;
    }
}
