package pt.inesctec.idsappstorebackend.controllers;

import io.github.ya_b.registry.client.RegistryClient;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.inesctec.idsappstorebackend.exceptions.NotFoundException;
import pt.inesctec.idsappstorebackend.services.DockerRegistryService;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;

import java.io.IOException;
import java.util.List;

@CrossOrigin
@RestController
@RequiredArgsConstructor
public class DockerRegistryController {
    private static final Logger LOG = LoggerFactory.getLogger(DockerRegistryController.class);

    @Autowired
    private final DockerRegistryService dockerRegistryService;

    @GetMapping(AppStorePaths.REGISTRY_PATH)
    public ResponseEntity<?> listRepositories() {
        try {
            return new ResponseEntity<>(dockerRegistryService.listRepositories(), HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(ResponseMessage.notFound(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(AppStorePaths.REGISTRY_PATH+AppStorePaths.REGISTRY_IMAGE_PATH)
    public ResponseEntity<?> listTags(@PathVariable(name="imageName") String imageName) {
        try {
            return new ResponseEntity<>(dockerRegistryService.listTags(imageName), HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(ResponseMessage.notFound(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    //ADDED FOR RGISTRY CLIENT TESTING PURPOSES
    @GetMapping(AppStorePaths.REGISTRY_PATH+"/tags")
    public ResponseEntity<?> testEndpointTags(@RequestParam(name="image") String image) {
        RegistryClient.authBasic("localhost:65000","admin","123456");
        List<String> tags;
        try {
            tags = RegistryClient.tags(image);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return ResponseEntity.ok(tags);
    }

    @GetMapping(AppStorePaths.REGISTRY_PATH+"/digest")
    public ResponseEntity<?> getImageDigest(@RequestParam(name="image") String image) {
        return ResponseEntity.ok(dockerRegistryService.getImageDigest(image));
    }

    @GetMapping(AppStorePaths.REGISTRY_PATH+"/manifest")
    public ResponseEntity<?> getImageManifest(@RequestParam(name="image") String image) {
        return ResponseEntity.ok(dockerRegistryService.getManifest(image));
    }

    @DeleteMapping(AppStorePaths.REGISTRY_PATH+AppStorePaths.REGISTRY_IMAGE_PATH+AppStorePaths.REGISTRY_IMAGE_TAG_PATH)
    public ResponseEntity<?> deleteImage(@PathVariable(name="imageName") String imageNme, @PathVariable(name="tag") String tag){
        int ret = this.dockerRegistryService.deleteImage(imageNme, tag);
        if(ret==200)
            return ResponseEntity.ok().build();
        else if(ret==404)
            return ResponseEntity.notFound().build();
        else
            return ResponseEntity.badRequest().build();
    }

    @PostMapping(AppStorePaths.REGISTRY_PATH+AppStorePaths.REGISTRY_IMAGE_PATH+AppStorePaths.REGISTRY_IMAGE_TAG_PATH)
    public ResponseEntity<?> pushDockerTarImage(@PathVariable(name="imageName") String imageName, @PathVariable(name="tag") String tag, @RequestParam(name="file") String file){
        int ret = this.dockerRegistryService.pushTarImage(imageName,tag,file);
        if(ret==200)
            return ResponseEntity.ok().build();
        else if(ret==HttpStatus.BAD_REQUEST.value())
            return ResponseEntity.badRequest().build();
        else
            return ResponseEntity.internalServerError().build();
    }

    @GetMapping(AppStorePaths.REGISTRY_PATH+AppStorePaths.REGISTRY_IMAGE_PATH+AppStorePaths.REGISTRY_IMAGE_TAG_PATH)
    public ResponseEntity<?> pullDockerTarImage(@PathVariable(name="imageName") String imageName, @PathVariable(name="tag") String tag, @RequestParam(name="file") String file){
        int ret = this.dockerRegistryService.pullTarImage(imageName,tag,file);
        if(ret==200)
            return ResponseEntity.ok().build();
        else if(ret==HttpStatus.BAD_REQUEST.value())
            return ResponseEntity.badRequest().build();
        else
            return ResponseEntity.internalServerError().build();
    }

}
