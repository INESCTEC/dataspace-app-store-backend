package pt.inesctec.idsappstorebackend.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import pt.inesctec.idsappstorebackend.exceptions.NotFoundException;

import pt.inesctec.idsappstorebackend.models.ids.ConnectorResourcesDTO;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerFullDTO;

import pt.inesctec.idsappstorebackend.models.ids.SelfDescriptionDTO;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;

@Service
@RequiredArgsConstructor
public class TSGConnectorService implements IDSService{

    @Value("${ids.metadataBroker-url}")
    private String idsBrokerURL;

    @Value("${ids.api-key}")
    private String idsAPIKey;

    @Value("${ids.connector-access-url}")
    private String idsConnectorAccessUrl;

    @Value("${ids.connector-admin-url}")
    private String idsConnectorAdminUrl;

    public List<MetaDataBrokerFullDTO> getMetadataBrokerFullContext(){
        WebClient webClient = WebClient.builder()
                .baseUrl(idsBrokerURL)
                .build();

        String json= webClient.get()
                .uri("/api/connectors/full")
                .accept(MediaType.APPLICATION_JSON)
                .header("Authorization", idsAPIKey)
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(WebClientResponseException.class,
                        ex -> ex.getStatusCode() == HttpStatus.NOT_FOUND ? Mono.error(new NotFoundException()) : Mono.error(ex))
                .block();

        ObjectMapper mapper = new ObjectMapper();
        List<MetaDataBrokerFullDTO> entities = new ArrayList<>();

        try {
            entities = mapper.readerForListOf(MetaDataBrokerFullDTO.class).readValue(json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return entities;
    }

    public SelfDescriptionDTO getConnectorSelfDescription(){
        WebClient webClient = WebClient.builder()
                .baseUrl(idsConnectorAccessUrl)
                .build();

        String json= webClient.get()
                .uri(AppStorePaths.IDS_CONNECTOR_SELF_DESCRIPTION)
                .accept(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer "+idsAPIKey)
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(WebClientResponseException.class,
                        ex -> ex.getStatusCode() == HttpStatus.NOT_FOUND ? Mono.error(new NotFoundException()) : Mono.error(ex))
                .block();

        ObjectMapper mapper = new ObjectMapper();
        SelfDescriptionDTO selfDescriptionDTO;
        try {
            selfDescriptionDTO = mapper.readerFor(SelfDescriptionDTO.class).readValue(json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return selfDescriptionDTO;
    }

    public List<ConnectorResourcesDTO> testConnectorConnection(){
        WebClient webClient = WebClient.builder()
                .baseUrl(idsConnectorAdminUrl)
                .build();

        String json= webClient.get()
                .uri("/api/resources")
                //.accept(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer "+idsAPIKey)
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(WebClientResponseException.class,
                        ex -> ex.getStatusCode() == HttpStatus.NOT_FOUND ? Mono.error(new NotFoundException()) : Mono.error(ex))
                .block();

        ObjectMapper mapper = new ObjectMapper();
        List<ConnectorResourcesDTO> entities = new ArrayList<>();
        try {
            entities = mapper.readerForListOf(ConnectorResourcesDTO.class).readValue(json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return entities;
    }
}
