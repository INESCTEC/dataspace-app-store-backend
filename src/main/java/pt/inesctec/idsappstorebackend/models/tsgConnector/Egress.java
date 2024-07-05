package pt.inesctec.idsappstorebackend.models.tsgConnector;

import java.util.List;
import java.util.ArrayList;

public class Egress {
    private List<Http> http;
    public List<Http> getHttp() {
        return http;
    }
    public void setHttp(List<Http> http) {
        this.http = http;
    }

    public Egress() {
       http = new ArrayList<Http>();
    }

    public void addHttpTolist(Http http){
        this.http.add(http);
    }
}
