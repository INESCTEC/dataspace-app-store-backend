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
