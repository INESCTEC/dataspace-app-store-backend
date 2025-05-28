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
