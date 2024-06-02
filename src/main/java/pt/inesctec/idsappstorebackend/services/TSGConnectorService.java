package pt.inesctec.idsappstorebackend.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import pt.inesctec.idsappstorebackend.exceptions.NotFoundException;
import pt.inesctec.idsappstorebackend.models.ids.ConnectorResourcesDTO;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerFullDTO;
import pt.inesctec.idsappstorebackend.models.ids.SelfDescriptionDTO;
import pt.inesctec.idsappstorebackend.models.tsgConnector.TSGCoreContainerYAMLFilePOJO;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TSGConnectorService implements IDSService{

    private final YamlProcessorServiceImpl yamlProcessorService;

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
                .uri("/selfdescription")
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

    public void generateAppDeployConfigurationForTSGConnector(String appId,String appVersion){
        TSGCoreContainerYAMLFilePOJO confPojo = yamlProcessorService.processInputFile(appId,appVersion);


    }
}
