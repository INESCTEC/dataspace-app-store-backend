/*
 *
 *  * Copyright (C) [2025], INESC TEC
 *  *
 *  * This software is authored by:
 *  * Fábio André Castanheira Luís Coelho
 *  *
 *  * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *  * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU Affero General Public License for more details.
 *  * You should have received a copy of the GNU Affero General Public License along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *  *
 *
 */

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
