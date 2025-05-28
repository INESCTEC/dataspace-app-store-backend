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
