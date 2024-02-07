package pt.inesctec.idsappstorebackend.controllers;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import pt.inesctec.idsappstorebackend.models.DockerRepositoriesDTO;
import pt.inesctec.idsappstorebackend.models.ImageDTO;
import pt.inesctec.idsappstorebackend.services.DockerRegistryService;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;


@RestController
@RequiredArgsConstructor
public class DockerRegistryController {

    public static final String DOCKER_REGISTRY_PATH = "${base-path}/docker-registry";
    public static final String DOCKER_REGISTRY_PULL_PATH = DOCKER_REGISTRY_PATH + "/pull";
    public static final String DOCKER_REGISTRY_PUSH_PATH = DOCKER_REGISTRY_PATH + "/push";
    private static final Logger LOG = LoggerFactory.getLogger(DockerRegistryController.class);


    private final DockerRegistryService dockerRegistryService;

    @GetMapping(DOCKER_REGISTRY_PATH)
    public DockerRepositoriesDTO listRepositories() {
        return dockerRegistryService.listRepositories();
    }

    @PostMapping(DOCKER_REGISTRY_PULL_PATH)
    public ResponseEntity<?> pullImage(@RequestBody ImageDTO imageDTO) {
        try {
            dockerRegistryService.pullImage(imageDTO);
            return new ResponseEntity<>(ResponseMessage.ok(), HttpStatus.OK);
        } catch (Exception e) {
            LOG.info(e.getMessage());
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping(DOCKER_REGISTRY_PUSH_PATH)
    public ResponseEntity<?> push(@RequestBody ImageDTO imageDTO) {
        try {
            dockerRegistryService.pushImage(imageDTO);
            return new ResponseEntity<>(ResponseMessage.ok(), HttpStatus.OK);
        } catch (Exception e) {
            LOG.info(e.getMessage());
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
