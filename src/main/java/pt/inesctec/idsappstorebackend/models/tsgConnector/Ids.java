package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Ids {

    private Info info;
    private Security security;
    private Daps daps;
    private Broker broker;
    //private OrchestrationManagerConfig orchestrationManagerConfig;
    private Routes routes;

    public Routes getRoutes() {
        return routes;
    }

    public void setRoutes(Routes routes) {
        this.routes = routes;
    }

    public Info getInfo() {
        return info;
    }
    public void setInfo(Info info) {
        this.info = info;
    }
    public Security getSecurity() {
        return security;
    }
    public void setSecurity(Security security) {
        this.security = security;
    }
    public Daps getDaps() {
        return daps;
    }
    public void setDaps(Daps daps) {
        this.daps = daps;
    }
    public Broker getBroker() {
        return broker;
    }
    public void setBroker(Broker broker) {
        this.broker = broker;
    }
/*    public OrchestrationManagerConfig getOrchestrationManagerConfig() {
        return orchestrationManagerConfig;
    }
    public void setOrchestrationManagerConfig(OrchestrationManagerConfig orchestrationManagerConfig) {
        this.orchestrationManagerConfig = orchestrationManagerConfig;
    }*/
}
