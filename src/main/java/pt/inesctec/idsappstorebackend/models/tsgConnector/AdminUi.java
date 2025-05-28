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

public class AdminUi {

    private Boolean enabled;
    private String image;
    private Ingress_ ingress;
    private String nodePort;

    public String getNodePort() {
        return nodePort;
    }

    public void setNodePort(String nodePort) {
        this.nodePort = nodePort;
    }

    public AdminUi() {
        this.enabled=true;
        Ingress_ ingress_obj= new Ingress_();
        ingress_obj.setPath("/ui/(.*)");
        ingress_obj.setRewriteTarget("/$1");
        this.ingress = ingress_obj;
    }

    public Boolean getEnabled() {
        return enabled;
    }
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public Ingress_ getIngress() {
        return ingress;
    }
    public void setIngress(Ingress_ ingress) {
        this.ingress = ingress;
    }
}
