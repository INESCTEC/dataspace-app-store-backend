package pt.inesctec.idsappstorebackend.services;

import io.github.ya_b.registry.client.image.registry.ManifestHttp;
import pt.inesctec.idsappstorebackend.models.DockerImageTagsDTO;
import pt.inesctec.idsappstorebackend.models.DockerRepositoriesDTO;

import java.util.Optional;

public interface DockerRegistryService {

    DockerRepositoriesDTO listRepositories();

    DockerImageTagsDTO listTags(String imageName);

    String getImageDigest(String imageNameAndVersion);

    int deleteImage(String image, String tag);

    public int pushTarImage(String imageName, String tag, String originFileURL);

    public int pullTarImage(String imageName, String tag, String destinationFileURL);

    public Optional<ManifestHttp> getManifest(String imageName);

    public String getRegistryServerNoProtocol();
}
