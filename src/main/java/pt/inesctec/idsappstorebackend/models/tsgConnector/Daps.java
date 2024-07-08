package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Daps {
    private String url;
    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }

    public Daps(String url) {
        this.url = url;
    }
}
