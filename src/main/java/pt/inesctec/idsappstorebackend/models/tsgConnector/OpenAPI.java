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

public class OpenAPI {

    private boolean usePolicyEnforcement;
    private String openAPIBaseURL;
    private String[] versions;

    public boolean getUsePolicyEnforcement() { return usePolicyEnforcement; }
    public void setUsePolicyEnforcement(boolean value) { this.usePolicyEnforcement = value; }

    public String getOpenAPIBaseURL() { return openAPIBaseURL; }
    public void setOpenAPIBaseURL(String value) { this.openAPIBaseURL = value; }

    public String[] getVersions() { return versions; }
    public void setVersions(String[] value) { this.versions = value; }
}
