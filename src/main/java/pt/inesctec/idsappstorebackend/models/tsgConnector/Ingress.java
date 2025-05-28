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

public class Ingress {

    private String path;
    private String rewriteTarget;
    private String clusterIssuer;
    private String ingressClass;

    public Ingress() {
        this.path="/(.*)";
        this.rewriteTarget = "/$1";
        this.clusterIssuer= "letsencrypt";
    }

    public String getPath() {
        return path;
    }
    public void setPath(String path) {
        this.path = path;
    }
    public String getRewriteTarget() {
        return rewriteTarget;
    }
    public void setRewriteTarget(String rewriteTarget) {
        this.rewriteTarget = rewriteTarget;
    }
    public String getClusterIssuer() {
        return clusterIssuer;
    }
    public void setClusterIssuer(String clusterIssuer) {
        this.clusterIssuer = clusterIssuer;
    }

    public String getIngressClass() {
        return ingressClass;
    }

    public void setIngressClass(String ingressClass) {
        this.ingressClass = ingressClass;
    }
}
