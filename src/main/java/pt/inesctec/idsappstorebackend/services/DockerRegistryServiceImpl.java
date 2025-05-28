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

import io.github.ya_b.registry.client.RegistryClient;
import io.github.ya_b.registry.client.exception.RegistryException;
import io.github.ya_b.registry.client.image.registry.ManifestHttp;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import pt.inesctec.idsappstorebackend.exceptions.NotFoundException;
import pt.inesctec.idsappstorebackend.models.DockerImageTagsDTO;
import pt.inesctec.idsappstorebackend.models.DockerRepositoriesDTO;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.Base64;
import java.util.Optional;

import static java.nio.charset.StandardCharsets.UTF_8;

@Service
@RequiredArgsConstructor
public class DockerRegistryServiceImpl implements DockerRegistryService {

    @Value("${registry.server}")
    private String registryServer;
    @Value("${registry.version}")
    private String registryVersion;
    @Value("${registry.auth.username}")
    private String registryAuthUsername;
    @Value("${registry.auth.password}")
    private String registryAuthPassword;

    private static final Logger LOG = LoggerFactory.getLogger(DockerRegistryServiceImpl.class);

    @Override
    public DockerRepositoriesDTO listRepositories() {
        WebClient webClient = WebClient.builder()
                .baseUrl(registryServer)
                .build();

        return webClient.get()
                .uri(registryVersion+"/"+AppStorePaths.REGISTRY_CATALOG_PATH)
                .header("Authorization", "Basic " + Base64.getEncoder().encodeToString((registryAuthUsername + ":" + registryAuthPassword).getBytes(UTF_8)))
                .retrieve()
                .bodyToMono(DockerRepositoriesDTO.class)
                .onErrorResume(WebClientResponseException.class,
                        ex -> ex.getStatusCode() == HttpStatus.NOT_FOUND ? Mono.error(new NotFoundException()) : Mono.error(ex))
                .block();
    }

    @Override
    public DockerImageTagsDTO listTags(String imageName) {
        WebClient webClient = WebClient.builder()
                .baseUrl(registryServer)
                .build();

        return webClient.get()
                .uri(registryVersion+"/" + imageName + AppStorePaths.REGISTRY_TAGS_PATH)
                .header("Authorization", "Basic " + Base64.getEncoder().encodeToString((registryAuthUsername + ":" + registryAuthPassword).getBytes(UTF_8)))
                .retrieve()
                .bodyToMono(DockerImageTagsDTO.class)
                .onErrorResume(WebClientResponseException.class,
                        ex -> ex.getStatusCode() == HttpStatus.NOT_FOUND ? Mono.error(new NotFoundException()) : Mono.error(ex))
                .block();
    }

    @Override
    public String getImageDigest(String imageNameAndVersion) {
        RegistryClient.authBasic(registryServer,registryAuthUsername,registryAuthPassword);
        String digest = null;
        try {
            digest = String.valueOf(RegistryClient.digest(registryServer.split("//")[1]+"/"+imageNameAndVersion).get());
        } catch (RegistryException registryException){
            LOG.error(registryException.getMessage());
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

        return digest;
    }

    @Override
    public int deleteImage(String image, String tag){
        RegistryClient.authBasic(registryServer,registryAuthUsername,registryAuthPassword);
        //collecting image:tag digest
        String digest = getImageDigest(image+":"+tag);
        //trying to delete image and tag by the digest.
        String url = registryServer.split("//")[1]+"/"+image+":"+tag+"@"+digest;
        int ret = 404;
        try {
            RegistryClient.delete(url);
            ret=200;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return ret;
    }

    @Override
    public int pushTarImage(String imageName, String tag, String originFileURL){
        RegistryClient.authBasic(registryServer,registryAuthUsername,registryAuthPassword);
        int ret = HttpStatus.BAD_REQUEST.value();
        try {
            RegistryClient.push(originFileURL,registryServer.split("//")[1]+"/"+imageName+":"+tag);
            ret = HttpStatus.OK.value();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return ret;
    }

    public int pullTarImage(String imageName, String tag, String destinationFileURL){
        RegistryClient.authBasic(registryServer,registryAuthUsername,registryAuthPassword);
        int ret = HttpStatus.BAD_REQUEST.value();
        try {
            RegistryClient.pull(registryServer.split("//")[1]+"/"+imageName+":"+tag,destinationFileURL);
            ret = HttpStatus.OK.value();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return ret;
    }

    @Override
    public Optional<ManifestHttp> getManifest(String imageName){
        RegistryClient.authBasic(registryServer,registryAuthUsername,registryAuthPassword);
        Optional<ManifestHttp> manifest = null;
        try {
            manifest = RegistryClient.manifest(registryServer.split("//")[1]+"/"+imageName);
        } catch (RegistryException registryException){
            LOG.error(registryException.getMessage());
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        return manifest;
    }

    public String getRegistryServerNoProtocol() {
        return registryServer.split("//")[1];
    }
}
