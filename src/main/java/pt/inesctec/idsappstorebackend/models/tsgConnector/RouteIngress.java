package pt.inesctec.idsappstorebackend.models.tsgConnector;

import java.util.List;
import java.util.ArrayList;


public class RouteIngress {

    private List<Http_> http;
    public List<Http_> getHttp() {
        return http;
    }
    public void setHttp(List<Http_> http) {
        this.http = http;
    }

    public RouteIngress() {
        this.http = new ArrayList<>();
    }

    public void addHttpToList(Http_ http){
        this.http.add(http);
    }
}
