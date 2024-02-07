package pt.inesctec.idsappstorebackend.services;


import pt.inesctec.idsappstorebackend.models.DockerRepositoriesDTO;
import pt.inesctec.idsappstorebackend.models.ImageDTO;

public interface DockerRegistryService {

    DockerRepositoriesDTO listRepositories();

    void pullImage(ImageDTO imageDTO) throws Exception;

    void pushImage(ImageDTO imageDTO) throws Exception;
}
