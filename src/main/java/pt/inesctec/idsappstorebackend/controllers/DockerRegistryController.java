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

package pt.inesctec.idsappstorebackend.controllers;

import io.github.ya_b.registry.client.image.registry.ManifestHttp;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.inesctec.idsappstorebackend.exceptions.NotFoundException;
import pt.inesctec.idsappstorebackend.services.DockerRegistryService;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;

import java.util.Optional;


@CrossOrigin

@RequiredArgsConstructor
public class DockerRegistryController {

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

    @GetMapping(AppStorePaths.REGISTRY_PATH+"/digest")
    public ResponseEntity<?> getImageDigest(@RequestParam(name="image") String image) {
        String reply = dockerRegistryService.getImageDigest(image);
        if(reply==null || reply.isEmpty())
            return ResponseEntity.notFound().build();
        else return ResponseEntity.ok(reply);
    }

    @GetMapping(AppStorePaths.REGISTRY_PATH+"/manifest")
    public ResponseEntity<?> getImageManifest(@RequestParam(name="image") String image) {
        Optional<ManifestHttp> reply = dockerRegistryService.getManifest(image);
        if(reply==null || reply.isEmpty())
            return ResponseEntity.notFound().build();
        else return ResponseEntity.ok(reply);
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
