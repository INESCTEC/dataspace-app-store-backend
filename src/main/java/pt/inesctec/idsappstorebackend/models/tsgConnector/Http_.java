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

public class Http_ {
    private String dataApp;
    private String endpoint;
    private String parameters;
    private Boolean policyEnforcement;
    private Boolean delegatedPolicyNegotiation;
    public String getDataApp() {
        return dataApp;
    }
    public void setDataApp(String dataApp) {
        this.dataApp = dataApp;
    }
    public String getEndpoint() {
        return endpoint;
    }
    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }
    public String getParameters() {
        return parameters;
    }
    public void setParameters(String parameters) {
        this.parameters = parameters;
    }
    public Boolean getPolicyEnforcement() {
        return policyEnforcement;
    }
    public void setPolicyEnforcement(Boolean policyEnforcement) {
        this.policyEnforcement = policyEnforcement;
    }
    public Boolean getDelegatedPolicyNegotiation() {
        return delegatedPolicyNegotiation;
    }
    public void setDelegatedPolicyNegotiation(Boolean delegatedPolicyNegotiation) {
        this.delegatedPolicyNegotiation = delegatedPolicyNegotiation;
    }
}
