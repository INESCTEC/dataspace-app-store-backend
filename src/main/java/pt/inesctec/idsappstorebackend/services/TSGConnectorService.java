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
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.exceptions.AppNotFoundException;
import pt.inesctec.idsappstorebackend.exceptions.NotFoundException;
import pt.inesctec.idsappstorebackend.models.harbor.Artifact;
import pt.inesctec.idsappstorebackend.models.ids.ConnectorResourcesDTO;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerFullDTO;
import pt.inesctec.idsappstorebackend.models.ids.SelfDescriptionDTO;
import pt.inesctec.idsappstorebackend.models.tsgConnector.*;
import pt.inesctec.idsappstorebackend.repositories.UserRepository;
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

    @Value("${ids.metadataBroker-url}")
    private String brokerURL;

    @Value("${ids.daps-url}")
    private String dapsURL;

    @Value("${ids.broker-id}")
    private String brokerId;

    @Value("${tsg.default.connector-core-container-repo}")
    private String connectorCoreContainerUrl;

    @Value("${tsg.default.connector-adminui-container-repo}")
    private String connectorAdminUiContainerUrl;

    private final AppServiceImpl appService;
    private final UserRepository userRepository;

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

    public SelfDescriptionDTO getConnectorSelfDescription(String idsConnectorAccessUrl){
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

    public TSGCoreContainerYAMLFilePOJO createAppConnectorDeployConfiguration(String appId,String appVersion,String user) throws AppNotFoundException {
        TSGCoreContainerYAMLFilePOJO pojo = new TSGCoreContainerYAMLFilePOJO();

        App app = this.appService.getApp(appId);
        if(app==null){
            throw new AppNotFoundException();
        }
        String app_registryName = this.appService.generateRegistryName(app.getName());
        List<Artifact> artifacts = this.appService.getappVersions(app.getAppId());
        UserAccount userAccount = this.userRepository.findByEmail(user);

        String containterImageUrl = "";

        //validate that the registry version exists.
        boolean tag_exists = false;
        if(artifacts!=null){
            for(Artifact artifact : artifacts){
                if(artifact.contains(appVersion))
                    tag_exists=true;
            }
        }
        //if tag exists proceed with the conf generation
        if(tag_exists) {
            containterImageUrl = app.getRegistryBaseURL() + ":" + appVersion;

            //create final pojo for the configutarion
            pojo.setHost(app.getDeployURL());

            CoreContainer coreContainer = new CoreContainer();
            coreContainer.setImage(connectorCoreContainerUrl);
            coreContainer.setIngress(new Ingress());
            pojo.setCoreContainer(coreContainer);

            AdminUi adminUi = new AdminUi();
            adminUi.setImage(connectorAdminUiContainerUrl);
            pojo.setAdminUi(adminUi);

            Ids ids = new Ids();
            Info info = new Info();
            info.setIdsid(userAccount.getIdsid());
            info.setCurator(userAccount.getCurator());
            info.setMaintainer(userAccount.getMaintainer());
            List<String> stringList = new ArrayList<>();
            stringList.add(app_registryName + "-App-connector");
            info.setTitles(stringList);
            info.setDescriptions(stringList);
            ids.setInfo(info);

            Security sec = new Security();
            List<ApiKey> apiKeys = new ArrayList<>();
            apiKeys.add(new ApiKey());
            sec.setApiKeys(apiKeys);
            List<User> userList = new ArrayList<>();
            userList.add(new User());
            sec.setUsers(userList);

            Daps daps = new Daps(dapsURL);
            ids.setDaps(daps);

            Broker broker = new Broker(brokerId, brokerURL, false);
            ids.setBroker(broker);

            ids.setOrchestrationManagerConfig(new OrchestrationManagerConfig(false));
            pojo.setIds(ids);

            List<Container> containers = new ArrayList<>();
            Container container = new Container(Container.DATA_APP, app.getName(), containterImageUrl, new ApiKey().getKey(), new Config(), null, null);
            containers.add(container);
            Container[] containersArray = new Container[containers.size()];
            containers.toArray(containersArray);

            pojo.setContainers(containersArray);

        }
        return pojo;


    }
}
