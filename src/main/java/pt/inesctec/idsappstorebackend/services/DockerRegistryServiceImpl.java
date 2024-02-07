package pt.inesctec.idsappstorebackend.services;

import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.async.ResultCallback;
import com.github.dockerjava.api.command.PullImageCmd;
import com.github.dockerjava.api.command.PullImageResultCallback;
import com.github.dockerjava.api.command.PushImageCmd;
import com.github.dockerjava.api.command.TagImageCmd;
import com.github.dockerjava.api.model.AuthConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import pt.inesctec.idsappstorebackend.models.DockerRepositoriesDTO;
import pt.inesctec.idsappstorebackend.models.ImageDTO;


@Service
@RequiredArgsConstructor
public class DockerRegistryServiceImpl implements DockerRegistryService {

    private static final String BASE_PATH = "http://10.61.12.120:5000";
    private static final String CATALOG_PATH = "/v2/_catalog";

    private final DockerClient dockerClient;
    private final AuthConfig dockerAuthConfig;

    @Value("${docker.registry-server}")
    private String dockerRegistryServer;

    @Override
    public DockerRepositoriesDTO listRepositories() {
        WebClient webClient = WebClient.builder()
                .baseUrl(BASE_PATH)
                .build();

        return webClient.get()
                .uri(CATALOG_PATH)
                .retrieve()
                .bodyToMono(DockerRepositoriesDTO.class)
                .doOnError(Throwable::printStackTrace)
                .block();
    }

    @Override
    public void pullImage(ImageDTO imageDTO) throws Exception {
        PullImageCmd pullImageCmd = dockerClient
                .pullImageCmd(dockerRegistryServer + "/" + imageDTO.getImageName() + ":" + imageDTO.getImageTag())
                .withAuthConfig(dockerAuthConfig);

        pullImageCmd.exec(new PullImageResultCallback()).awaitCompletion();
    }

    @Override
    public void pushImage(ImageDTO imageDTO) throws Exception {
        TagImageCmd tagImageCmd = dockerClient.tagImageCmd(imageDTO.getImageName(),
                dockerRegistryServer + "/" + imageDTO.getImageName(), imageDTO.getImageTag());
        tagImageCmd.exec();

        PushImageCmd pushImageCmd =
                dockerClient.pushImageCmd(dockerRegistryServer + "/" + imageDTO.getImageName() + ":" + imageDTO.getImageTag())
                .withAuthConfig(dockerAuthConfig);
        pushImageCmd.exec(new ResultCallback.Adapter<>()).awaitCompletion();
    }
}
