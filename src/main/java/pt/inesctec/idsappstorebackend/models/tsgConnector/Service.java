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

public class Service {

    private long port;
    private String name;
    private AdminUIIngress ingress;

    public long getPort() { return port; }
    public void setPort(long value) { this.port = value; }

    public String getName() { return name; }
    public void setName(String value) { this.name = value; }

    public AdminUIIngress getIngress() { return ingress; }
    public void setIngress(AdminUIIngress value) { this.ingress = value; }
}
