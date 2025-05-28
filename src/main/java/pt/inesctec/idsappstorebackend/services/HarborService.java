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

package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.exceptions.HarborClientException;
import pt.inesctec.idsappstorebackend.models.HarborResponse;
import pt.inesctec.idsappstorebackend.models.harbor.Artifact;
import pt.inesctec.idsappstorebackend.models.harbor.Project;
import pt.inesctec.idsappstorebackend.models.harbor.User;

import java.io.IOException;
import java.util.List;

public interface HarborService {

    public HarborResponse createProject(String projectName) throws IOException;

    public HarborResponse removeProject(String projectName) throws IOException, InterruptedException;

    public Project getProjects(String projectName, String isPublic) throws IOException, HarborClientException;

    public HarborResponse addMemberToProject(String projectName, String member_username, int role) throws IOException, InterruptedException;

    public List<Artifact> getArtifact(String project_name, String repository_name) throws IOException, HarborClientException;

    public List<User> getUsers() throws IOException, HarborClientException;

    public String getRegistryServerNoProtocol();
}
