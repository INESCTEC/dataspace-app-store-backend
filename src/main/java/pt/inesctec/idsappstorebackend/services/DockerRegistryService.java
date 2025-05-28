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
