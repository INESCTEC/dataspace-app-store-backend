package pt.inesctec.idsappstorebackend.models.tsgConnector;

import java.util.ArrayList;
import java.util.List;
public class Info {

    private String idsid;
    private String curator;
    private String maintainer;
    private List<String> titles = new ArrayList<String>();
    private List<String> descriptions = new ArrayList<String>();
    private List<String> accessUrl = new ArrayList<String>();
    public String getIdsid() {
        return idsid;
    }
    public void setIdsid(String idsid) {
        this.idsid = idsid;
    }
    public String getCurator() {
        return curator;
    }
    public void setCurator(String curator) {
        this.curator = curator;
    }

    public Info() {
        ArrayList urls = new ArrayList();
        urls.add("https://{{ .Values.host }}/router");
        this.accessUrl=urls;
    }

    public String getMaintainer() {
        return maintainer;
    }
    public void setMaintainer(String maintainer) {
        this.maintainer = maintainer;
    }
    public List<String> getTitles() {
        return titles;
    }
    public void setTitles(List<String> titles) {
        this.titles = titles;
    }
    public List<String> getDescriptions() {
        return descriptions;
    }
    public void setDescriptions(List<String> descriptions) {
        this.descriptions = descriptions;
    }
    public List<String> getAccessUrl() {
        return accessUrl;
    }
    public void setAccessUrl(List<String> accessUrl) {
        this.accessUrl = accessUrl;
    }
}
