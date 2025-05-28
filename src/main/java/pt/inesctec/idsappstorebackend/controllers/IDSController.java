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

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import pt.inesctec.idsappstorebackend.mappers.ConnectorCardMapper;
import pt.inesctec.idsappstorebackend.models.ConnectorSelfDescriptionResources;
import pt.inesctec.idsappstorebackend.models.IdsOfferedResourceDTO;
import pt.inesctec.idsappstorebackend.models.ids.*;
import pt.inesctec.idsappstorebackend.services.TSGConnectorService;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@RequiredArgsConstructor
@RestController
public class IDSController {

    private final TSGConnectorService tsgConnectorService;
    private final ConnectorCardMapper connectorCardMapper;

    private static final Logger LOG = LoggerFactory.getLogger(IDSController.class);

    @GetMapping(AppStorePaths.IDS_CONNECTOR_SELF_DESCRIPTION)
    public ResponseEntity<ConnectorSelfDescriptionResources> getConnectorSelfDescription(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @RequestHeader("connectorURL") String connectorURL){
        SelfDescriptionDTO selfDescriptionDTO = tsgConnectorService.getConnectorSelfDescription(connectorURL);

        ConnectorSelfDescriptionResources connectorSelfDescriptionResources = new ConnectorSelfDescriptionResources();
        connectorSelfDescriptionResources.setId(selfDescriptionDTO.getid());
        connectorSelfDescriptionResources.setDescription(selfDescriptionDTO.getIds_description().get(0).getvalue());
        connectorSelfDescriptionResources.setName(selfDescriptionDTO.getIds_title().get(0).getvalue());

        List<IdsOfferedResourceDTO> idsOfferedResourceDTO = new ArrayList();
        for(IdsResourceCatalog item : selfDescriptionDTO.getIds_resourceCatalog()){
            for( IdsOfferedResource resource : item.getIds_offeredResource()){
                IdsOfferedResourceDTO aux = new IdsOfferedResourceDTO();
                aux.setTitle(resource.getIds_title().get(0).getvalue());
                aux.setId(item.getid());
                aux.setType(item.gettype());
                idsOfferedResourceDTO.add(aux);
            }
        }
        connectorSelfDescriptionResources.setResourceCatalog(idsOfferedResourceDTO.stream().toList());

        if(connectorSelfDescriptionResources!=null)
            return ResponseEntity.ok(connectorSelfDescriptionResources);
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(AppStorePaths.IDS_METADATA_BROKER_PATH)
    public ResponseEntity<List<MetaDataBrokerListConnectorCardDTO>> getMetadataBrokerData(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal){
        List<MetaDataBrokerFullDTO> metaDataBrokerFullDTOList = tsgConnectorService.getMetadataBrokerFullContext();
        List<MetaDataBrokerListConnectorCardDTO> connectors = new ArrayList<>();
        if(metaDataBrokerFullDTOList!=null) {
            for (MetaDataBrokerFullDTO conn : metaDataBrokerFullDTOList) {
                connectors.add(connectorCardMapper.convertToSmallConnectorCardList(conn));
            }
            return ResponseEntity.ok(connectors);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(AppStorePaths.IDS_CONNECTOR_BASE_PATH_RESOURCES)
    public ResponseEntity<List<ConnectorResourcesDTO>> getConnectorResources(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal){
        List<ConnectorResourcesDTO> connectorResourcesDTO = tsgConnectorService.testConnectorConnection();
        if(connectorResourcesDTO!=null)
            return ResponseEntity.ok(connectorResourcesDTO);
        else{
            return ResponseEntity.notFound().build();
        }
    }


}
