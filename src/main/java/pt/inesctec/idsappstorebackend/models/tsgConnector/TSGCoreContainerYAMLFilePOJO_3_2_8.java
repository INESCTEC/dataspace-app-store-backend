package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class TSGCoreContainerYAMLFilePOJO_3_2_8 {

    private String host;
    private CoreContainer coreContainer;
    private AdminUi adminUi;
    private Ids ids;
    private Container[] containers;

    public String getHost() {
        return host;
    }
    public void setHost(String host) {
        this.host = host;
    }
    public CoreContainer getCoreContainer() {
        return coreContainer;
    }
    public void setCoreContainer(CoreContainer coreContainer) {
        this.coreContainer = coreContainer;
    }
    public AdminUi getAdminUi() {
        return adminUi;
    }
    public void setAdminUi(AdminUi adminUi) {
        this.adminUi = adminUi;
    }

    public Ids getIds() {
        return ids;
    }

    public void setIds(Ids ids) {
        this.ids = ids;
    }

    public Container[] getContainers() { return containers; }
    public void setContainers(Container[] value) { this.containers = value; }
}
