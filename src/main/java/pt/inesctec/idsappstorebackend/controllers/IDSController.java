package pt.inesctec.idsappstorebackend.controllers;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import pt.inesctec.idsappstorebackend.mappers.ConnectorCardMapper;
import pt.inesctec.idsappstorebackend.models.ids.ConnectorResourcesDTO;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerFullDTO;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerListConnectorCardDTO;
import pt.inesctec.idsappstorebackend.models.ids.SelfDescriptionDTO;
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
    public ResponseEntity<SelfDescriptionDTO> getConnectorSelfDescription(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal){
        SelfDescriptionDTO selfDescriptionDTO = tsgConnectorService.getConnectorSelfDescription();
        if(selfDescriptionDTO!=null)
            return ResponseEntity.ok(selfDescriptionDTO);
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
