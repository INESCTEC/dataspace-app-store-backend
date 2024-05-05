package pt.inesctec.idsappstorebackend.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.exceptions.HarborClientException;
import pt.inesctec.idsappstorebackend.models.HarborResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Objects;

import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.RequestBody;
import com.squareup.okhttp.Response;
import pt.inesctec.idsappstorebackend.models.harbor.*;

import static java.nio.charset.StandardCharsets.UTF_8;

@Service
@RequiredArgsConstructor
public class HarborServiceImpl {

    @Value("${registry.server}")
    private String registryServer;
    @Value("${registry.version}")
    private String registryVersion;
    @Value("${registry.auth.username}")
    private String registryAuthUsername;
    @Value("${registry.auth.password}")
    private String registryAuthPassword;
    private ObjectMapper mapper = new ObjectMapper();

    private OkHttpClient okhttpClient;
    private static final Logger LOG = LoggerFactory.getLogger(HarborServiceImpl.class);
    public static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    private static final String REQUEST_RESPONSE_INFO = "Request: [%s], Response: [%s]";

    public HarborResponse createProject(String projectName) throws IOException {
        Project project = new Project();
        project.setName(projectName.toLowerCase());
        project.setOwnerName(registryAuthUsername);
        project.setOwnerId(1);
        project.setPublic(false);

        HarborResponse result = new HarborResponse();
        String res;
        String url = registryServer + registryVersion +"projects";
        String body2 = mapper.writeValueAsString(project);
        //RequestBody requestBody = RequestBody.create(JSON, body);
        RequestBody requestBody2 = RequestBody.create(JSON, body2);
        Request request = new Request.Builder().url(url)
                .post(requestBody2)
                .header("Authorization","Basic "+ Base64.getEncoder().encodeToString(("admin:Harbor12345").getBytes(UTF_8)))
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

    public HarborResponse removeProject(String projectName) throws IOException, InterruptedException {
        HarborResponse result = new HarborResponse();
        String res;
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .headers("Authorization", "Basic "+ Base64.getEncoder().encodeToString(("admin:Harbor12345").getBytes(UTF_8)))
                .uri(URI.create("https://registry.haslab-dataspace.pt/api/v2.0/projects/" + projectName))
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

    public List<Project> getProjects(String projectName, String isPublic) throws IOException, HarborClientException {
        List<NameValuePair> qparams = new ArrayList<>();
        qparams.add(new BasicNameValuePair("name", projectName));
        qparams.add(new BasicNameValuePair("public", isPublic));
        qparams.add(new BasicNameValuePair("with_detail", "false"));
        qparams.removeIf(o -> Objects.isNull(o.getValue()));
        String url = registryServer + registryVersion + "projects?" + URLEncodedUtils.format(qparams, "UTF-8");
        Request request = new Request.Builder().url(url).get()
                .header("Authorization","Basic "+ Base64.getEncoder().encodeToString(("admin:Harbor12345").getBytes(UTF_8)))
                .build();
        Response response = okhttpClient.newCall(request).execute();
        LOG.debug(String.format(REQUEST_RESPONSE_INFO, request, response));
        if (response.code() != 200) {
            throw new HarborClientException(String.valueOf(response.code()), response.message());
        }
        return mapper.readValue(response.body().string(), new TypeReference<List<Project>>() {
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
                .uri(URI.create(registryServer+registryVersion +"/" + projectName + "/members"))
                .POST(body)
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        LOG.debug(String.format(REQUEST_RESPONSE_INFO, request, response));
        switch (response.statusCode()) {
            case 200:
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
        if (response.code() != 200) {
            throw new HarborClientException(String.valueOf(response.code()), response.message());
        }
        return mapper.readValue(response.body().string(), new TypeReference<List<Artifact>>() {
        });

    }

    public List<User> getUsers() throws IOException, HarborClientException {
        String url = registryServer + registryVersion + "users";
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

}
