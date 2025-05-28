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

package pt.inesctec.idsappstorebackend.models.harbor;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.ArrayList;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "Entrypoint", "Env" })
public class Config {

    @JsonProperty("Entrypoint")
    public ArrayList<String> entrypoint;
    @JsonProperty("Env")
    public ArrayList<String> env;

    public Config() {
    }

    public ArrayList<String> getEntrypoint() {
        return entrypoint;
    }

    public void setEntrypoint(ArrayList<String> entrypoint) {
        this.entrypoint = entrypoint;
    }

    public ArrayList<String> getEnv() {
        return env;
    }

    public void setEnv(ArrayList<String> env) {
        this.env = env;
    }
}
