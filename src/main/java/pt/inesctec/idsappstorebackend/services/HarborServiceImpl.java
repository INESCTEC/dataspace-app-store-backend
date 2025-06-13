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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.squareup.okhttp.*;
import lombok.RequiredArgsConstructor;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.exceptions.HarborClientException;
import pt.inesctec.idsappstorebackend.models.HarborResponse;
import pt.inesctec.idsappstorebackend.models.harbor.*;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;

import static java.nio.charset.StandardCharsets.UTF_8;

@Service
@RequiredArgsConstructor
public class HarborServiceImpl implements HarborService{

    @Value("${registry.server}")
    private String registryServer;
    @Value("${registry.version}")
    private String registryVersion;
    @Value("${registry.auth.username}")
    private String registryAuthUsername;
    @Value("${registry.auth.password}")
    private String registryAuthPassword;

    private ObjectMapper mapper = new ObjectMapper();
    private static final Logger LOG = LoggerFactory.getLogger(HarborServiceImpl.class);
    public static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    private static final String REQUEST_RESPONSE_INFO = "Request: [%s], Response: [%s]";

    public static final int PROJECT_ADMIN = 1;
    public static final int MAINTAINER = 2;
    public static final int DEVELOPER = 3;
    public static final int GUEST = 4;
    public static final int LIMITED_GUEST = 5;

    @Autowired
    private final OkHttpClient okhttpClient;


    public HarborResponse createProject(String projectName) throws IOException {
        Project project = new Project();
        project.setName(projectName.toLowerCase());
        project.setOwnerName(registryAuthUsername);
        project.setOwnerId(1);
        project.setPublic(false);

        HarborResponse result = new HarborResponse();
        String res;
        String url = registryServer + registryVersion +"/projects";
        String body = mapper.writeValueAsString(project);
        RequestBody requestBody = RequestBody.create(JSON, body);
        Request request = new Request.Builder().url(url)
                .post(requestBody)
                .header("Authorization","Basic "+ Base64.getEncoder().encodeToString((registryAuthUsername+":"+registryAuthPassword).getBytes(UTF_8)))
                .build();
        Response response = okhttpClient.newCall(request).execute();
        LOG.debug(String.format(REQUEST_RESPONSE_INFO, request, response));
        switch (response.code()) {
            case 201:
                res = "Project created successfully.";
                break;
            case 400:
                res = "Unsatisfied with constraints of the project creation.";
                break;
            case 401:
                res = "User need to log in first.";
                break;
            case 409:
                res = "Project name already exists.";
                break;
            case 500:
                res = "Unexpected internal errors.";
                break;
            default:
                res = "Unknown.";
                break;
        }
        result.setCode(Integer.toString(response.code()));
        result.setMessage(res);
        return result;
    }

    public void updateProjectVisibility(String projectName,boolean visibility) throws HarborClientException, IOException {
            Project project = this.getProjects(projectName,"false");
            if(project!=null){
                project.setPublic(true);
                ((Map<String, Object>)project.getAdditionalProperties().get("metadata")).put("public",""+visibility);

                HarborResponse result = new HarborResponse();
                String res;
                String url = registryServer + registryVersion +"/projects/"+projectName;
                String body = mapper.writeValueAsString(project);
                RequestBody requestBody = RequestBody.create(JSON, body);
                Request request = new Request.Builder().url(url)
                        .put(requestBody)
                        .header("Authorization","Basic "+ Base64.getEncoder().encodeToString((registryAuthUsername+":"+registryAuthPassword).getBytes(UTF_8)))
                        .build();
                Response response = okhttpClient.newCall(request).execute();
                LOG.debug(String.format(REQUEST_RESPONSE_INFO, request, response));
            }

    }

    public HarborResponse removeProject(String projectName) throws IOException, InterruptedException {
        HarborResponse result = new HarborResponse();
        String res;
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .headers("Authorization", "Basic "+ Base64.getEncoder().encodeToString((registryAuthUsername+":"+registryAuthPassword).getBytes(UTF_8)))
                .uri(URI.create(this.registryServer+this.registryVersion+"/projects/" + projectName))
                .DELETE()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        switch (response.statusCode()) {
            case 200:
                res = "Project deleted successfully.";
                break;
            case 400:
                res = "Unsatisfied with constraints of the project creation.";
                break;
            case 401:
                res = "User need to log in first.";
                break;
            case 409:
                res = "Project name already exists.";
                break;
            case 500:
                res = "Unexpected internal errors.";
                break;
            default:
                res = "Unknown.";
                break;
        }
        result.setCode(Integer.toString(response.statusCode()));
        result.setMessage(res);
        return result;
    }

    public Project getProjects(String projectName, String isPublic) throws IOException, HarborClientException {
        List<NameValuePair> qparams = new ArrayList<>();
        String url = registryServer + registryVersion + "/projects/" + projectName;
        Request request = new Request.Builder().url(url).get()
                .header("Authorization","Basic "+ Base64.getEncoder().encodeToString(("admin:Harbor12345").getBytes(UTF_8)))
                .build();
        Response response = okhttpClient.newCall(request).execute();
        LOG.debug(String.format(REQUEST_RESPONSE_INFO, request, response));
        if (response.code() != 200) {
            throw new HarborClientException(String.valueOf(response.code()), response.message());
        }
        return mapper.readValue(response.body().string(), new TypeReference<Project>() {
        });
    }

    public HarborResponse addMemberToProject(String projectName, String member_username, int role) throws IOException, InterruptedException {
        MemberDTO memberDTO = new MemberDTO();
        memberDTO.setUsername(member_username);
        ProjectMemberDTO projectMemberDTO = new ProjectMemberDTO(role,memberDTO);

        HarborResponse result = new HarborResponse();
        String res;
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest.BodyPublisher body = HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(projectMemberDTO));

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .headers("Authorization", "Basic "+ Base64.getEncoder().encodeToString((registryAuthUsername+":"+registryAuthPassword).getBytes(UTF_8)))
                .uri(URI.create(registryServer+registryVersion +"/projects/" + projectName + "/members"))
                .POST(body)
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        LOG.debug(String.format(REQUEST_RESPONSE_INFO, request, response));
        switch (response.statusCode()) {
            case 201:
                res = "Project role members deleted successfully.";
                break;
            case 400:
                res = "Illegal format of provided ID value.";
                break;
            case 401:
                res = "User need to log in first.";
                break;
            case 403:
                res = "User in session does not have permission to the project.";
                break;
            case 404:
                res = "Project ID does not exist.";
                break;
            case 500:
                res = "Unexpected internal errors.";
                break;
            default:
                res = "Unknown.";
                break;
        }
        result.setCode(Integer.toString(response.statusCode()));
        result.setMessage(res);
        return result;
    }

    public List<Artifact> getArtifact(String project_name, String repository_name) throws IOException, HarborClientException {
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        String url = registryServer + registryVersion + "/projects/" + project_name + "/repositories/" + repository_name + "/artifacts";
        Request request = new Request.Builder().url(url)
                .get()
                .header("Authorization","Basic "+ Base64.getEncoder().encodeToString((registryAuthUsername+":"+registryAuthPassword).getBytes(UTF_8)))
                .build();
        Response response = okhttpClient.newCall(request).execute();
        LOG.debug(String.format(REQUEST_RESPONSE_INFO, request, response));
        if (response.code() == 200) {
            String aux = response.body().string();
            return mapper.readValue(aux, new TypeReference<List<Artifact>>() {
            });


        }
        else{
            List<Artifact> artifacts = new ArrayList<>();
            return artifacts;
        }
    }

    public List<User> getUsers() throws IOException, HarborClientException {
        String url = registryServer + registryVersion + "/users?page_size=50";
        Request request = new Request.Builder().url(url).get()
                .header("Authorization","Basic "+ Base64.getEncoder().encodeToString((registryAuthUsername+":"+registryAuthPassword).getBytes(UTF_8)))
                .build();
        Response response = okhttpClient.newCall(request).execute();
        LOG.debug(String.format(REQUEST_RESPONSE_INFO, request, response));
        if (response.code() != 200) {
            throw new HarborClientException(String.valueOf(response.code()), response.message());
        }
        return mapper.readValue(response.body().string(), new TypeReference<List<User>>() {
        });
    }

    @Override
    public String getRegistryServerNoProtocol() {
        return registryServer.split("//")[1].split("/api")[0];
    }

    public List<RepositoryReplyDTO> getRepositories(String projectId) throws IOException, HarborClientException {
        String url = registryServer + registryVersion + "/projects/" + projectId + "/repositories";

        Request request = new Request.Builder().url(url)
                .get()
                .header("Authorization","Basic "+ Base64.getEncoder().encodeToString(("admin:Harbor12345").getBytes(UTF_8)))
                .build();
        Response response = okhttpClient.newCall(request).execute();
        LOG.debug(String.format(REQUEST_RESPONSE_INFO, request, response));
        if (response.code() != 200) {
            throw new HarborClientException(String.valueOf(response.code()), response.message());
        }
        return mapper.readValue(response.body().string(), new TypeReference<List<RepositoryReplyDTO>>() {
        });
    }

    public HarborResponse removeRepository(String projectName, String repositoryName) throws IOException, InterruptedException {
        HarborResponse result = new HarborResponse();
        String res;
        HttpClient client = HttpClient.newHttpClient();


        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .headers("Authorization", "Basic "+ Base64.getEncoder().encodeToString((this.registryAuthUsername+":"+this.registryAuthPassword).getBytes(UTF_8)))
                .uri(URI.create(this.registryServer+this.registryVersion+"/projects/" + projectName +"/repositories/"+repositoryName))
                .DELETE()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        switch (response.statusCode()) {
            case 200:
                res = "Project deleted successfully.";
                break;
            case 400:
                res = "Unsatisfied with constraints of the project creation.";
                break;
            case 401:
                res = "User need to log in first.";
                break;
            case 403:
                res = "Forbidden.";
                break;
            case 409:
                res = "Project name already exists.";
                break;
            case 500:
                res = "Unexpected internal errors.";
                break;
            default:
                res = "Unknown.";
                break;
        }
        result.setCode(Integer.toString(response.statusCode()));
        result.setMessage(res);
        return result;
    }

    public HarborResponse removeRepositoryArtifact(String projectName, String repositoryName, String artifactId) throws IOException, InterruptedException {
        HarborResponse result = new HarborResponse();
        String res;
        HttpClient client = HttpClient.newHttpClient();


        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .headers("Authorization", "Basic "+ Base64.getEncoder().encodeToString((this.registryAuthUsername+":"+this.registryAuthPassword).getBytes(UTF_8)))
                .uri(URI.create(this.registryServer+this.registryVersion+"/projects/" + projectName +"/repositories/"+repositoryName+"/artifacts/"+artifactId))
                .DELETE()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        switch (response.statusCode()) {
            case 200:
                res = "Project deleted successfully.";
                break;
            case 400:
                res = "Unsatisfied with constraints of the project creation.";
                break;
            case 401:
                res = "User need to log in first.";
                break;
            case 403:
                res = "Forbidden.";
                break;
            case 409:
                res = "Project name already exists.";
                break;
            case 500:
                res = "Unexpected internal errors.";
                break;
            default:
                res = "Unknown.";
                break;
        }
        result.setCode(Integer.toString(response.statusCode()));
        result.setMessage(res);

        return result;
    }

    public boolean userExistsInHarbor(String userAccount){
        boolean ret = false;
        try {
            List<User> users = getUsers();

            if(users!=null){
                for (User user : users){
                    if(user.getEmail().equals(userAccount))
                        ret = true;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (HarborClientException e) {
            throw new RuntimeException(e);
        }

        return ret;
    }

}
