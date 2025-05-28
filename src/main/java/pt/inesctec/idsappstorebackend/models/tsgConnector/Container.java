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

public class Container {

    public static final String DATA_APP = "data-app";
    public static final String HELPER = "helper";

    private String type;
    private String name;
    private String image;
    private String apiKey;
    private Config config;
    private Service[] services;
    private Environment[] environment;

    public Container(String type, String name, String image, String apiKey, Config config, Service[] services, Environment[] environment) {
        this.type = type;
        this.name = name;
        this.image = image;
        this.apiKey = apiKey;
        this.config = config;
        this.services = services;
        this.environment = environment;
    }

    public String getType() { return type; }
    public void setType(String value) { this.type = value; }

    public String getName() { return name; }
    public void setName(String value) { this.name = value; }

    public String getImage() { return image; }
    public void setImage(String value) { this.image = value; }

    public String getAPIKey() { return apiKey; }
    public void setAPIKey(String value) { this.apiKey = value; }

    public Config getConfig() { return config; }
    public void setConfig(Config value) { this.config = value; }

    public Service[] getServices() { return services; }
    public void setServices(Service[] value) { this.services = value; }

    public Environment[] getEnvironment() { return environment; }
    public void setEnvironment(Environment[] value) { this.environment = value; }
}
