package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Container {

    private String type;
    private String name;
    private String image;
    private String apiKey;
    private Config config;
    private Service[] services;
    private Environment[] environment;

    public String getType() { return type; }
    public void setType(String value) { this.type = value; }

    public String getName() { return name; }
    public void setName(String value) { this.name = value; }

    public String getImage() { return image; }
    public void setImage(String value) { this.image = value; }

    public String getAPIKey() { return apiKey; }
    public void setAPIKey(String value) { this.apiKey = value; }

    public Config getConfig() { return config; }
    public void setConfig(Config value) { this.config = value; }

    public Service[] getServices() { return services; }
    public void setServices(Service[] value) { this.services = value; }

    public Environment[] getEnvironment() { return environment; }
    public void setEnvironment(Environment[] value) { this.environment = value; }
}
