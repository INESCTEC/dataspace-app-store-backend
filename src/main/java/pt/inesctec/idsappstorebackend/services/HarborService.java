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

    public List<Project> getProjects(String projectName, String isPublic) throws IOException, HarborClientException;

    public HarborResponse addMemberToProject(String projectName, String member_username, int role) throws IOException, InterruptedException;

    public List<Artifact> getArtifact(String project_name, String repository_name) throws IOException, HarborClientException;

    public List<User> getUsers() throws IOException, HarborClientException;

    public String getRegistryServerNoProtocol();
}
