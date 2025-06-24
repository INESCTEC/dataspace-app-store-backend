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

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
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
import pt.inesctec.idsappstorebackend.models.AppVersionImageDTO;
import pt.inesctec.idsappstorebackend.models.AppVersionWithListDTO;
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
                .codecs(configurer -> configurer
                        .defaultCodecs()
                        .maxInMemorySize(16 * 1024 * 1024))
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
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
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
        TSGCoreContainerYAMLFilePOJO_3_2_8 confPojo = yamlProcessorService.processInputFile(appId,appVersion);
    }

    public TSGCoreContainerYAMLFilePOJO_3_2_8 createAppConnectorDeployConfiguration_3_2_8(String appId, String appVersion, String user) throws AppNotFoundException {
        TSGCoreContainerYAMLFilePOJO_3_2_8 pojo = new TSGCoreContainerYAMLFilePOJO_3_2_8();

        App app = this.appService.getApp(appId);
        if(app==null){
            throw new AppNotFoundException();
        }
        String app_registryName = this.appService.generateRegistryName(app.getName());
        UserAccount userAccount = this.userRepository.findByEmail(user);

        AppVersionWithListDTO tags = appService.getappVersionTags(appId,appVersion);
        String containterImageUrl = "";

        //if tag exists proceed with the conf generation
        if(tags!=null) {
            containterImageUrl = app.getRegistryBaseURL() + ":" + appVersion;

            //create final pojo for the configutarion
            pojo.setHost(app.getDeployURL());

            CoreContainer coreContainer = new CoreContainer();
            coreContainer.setImage(connectorCoreContainerUrl);
            coreContainer.setIngress(new Ingress());
            NodePort nodePort = new NodePort();
            nodePort.setApi(""+31694);
            nodePort.setCamel(""+31693);
            coreContainer.setNodePort(nodePort);
            List<Environment> environment = new ArrayList<>();
            Environment env = new Environment();
            env.setName("ENABLE_OCSP");
            env.setValue(""+false);
            environment.add(new Environment(env));

            env.setName("ENABLE_CRL");
            env.setValue(""+false);
            environment.add(new Environment(env));
            Environment[] envs = new Environment[environment.size()];
            environment.toArray(envs);
            coreContainer.setEnvironment(envs);

            pojo.setCoreContainer(coreContainer);


            AdminUi adminUi = new AdminUi();
            adminUi.setImage(connectorAdminUiContainerUrl);
            adminUi.setNodePort(""+30530);
            pojo.setAdminUi(adminUi);

            Ids ids = new Ids();
            Info info = new Info();
            info.setIdsid(userAccount.getIdsid());
            info.setCurator(userAccount.getCurator());
            info.setMaintainer(userAccount.getMaintainer());
            List<String> stringList = new ArrayList<>();
            stringList.add(app_registryName + "-"+app.getName()+":"+tags.getAppVersionName());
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

            ids.setSecurity(sec);

            Daps daps = new Daps(dapsURL);
            ids.setDaps(daps);

            Broker broker = new Broker(brokerId, brokerURL, true);
            ids.setBroker(broker);

            Routes routes = new Routes();
            Egress egress = new Egress();
            Http http = new Http();
            http.setEndpoint("https_out");
            http.setPolicyEnforcement(true);
            egress.addHttpTolist(http);
            RouteIngress routeIngress = new RouteIngress();
            Http_ http_ = new Http_();
            http_.setDataApp("http://{{ template \"tsg-connector.fullname\" . }}-openapi-data-app-http:8080/router");
            http_.setEndpoint("router");
            http_.setParameters("&matchOnUriPrefix=true");
            http_.setPolicyEnforcement(true);
            http_.setDelegatedPolicyNegotiation(true);
            routeIngress.addHttpToList(http_);

            routes.setEgress(egress);
            routes.setIngress(routeIngress);
            ids.setRoutes(routes);

            //ids.setOrchestrationManagerConfig(new OrchestrationManagerConfig(false));
            pojo.setIds(ids);

            List<Container> containers = new ArrayList<>();


            for(AppVersionImageDTO image : tags.getAppVersionImageList()){
                Container container = new Container(Container.DATA_APP, image.getComponentName()+":"+image.getComponentVersion(),image.getRegistry_url(), new ApiKey().getKey(), new Config(), null, null);

                pt.inesctec.idsappstorebackend.models.tsgConnector.Service service = new pt.inesctec.idsappstorebackend.models.tsgConnector.Service();
                service.setName("http");
                service.setPort(8080);
                Ingress ingress = new Ingress();
                ingress.setPath("/"+app.getName()+"/(.*)");
                ingress.setRewriteTarget("/$1");
                ingress.setClusterIssuer("letsencrypt");
                ingress.setIngressClass("nginx");

                pt.inesctec.idsappstorebackend.models.tsgConnector.Service[] services = new pt.inesctec.idsappstorebackend.models.tsgConnector.Service[1];
                services[0]=service;
                container.setServices(services);

                container.setAPIKey("");
                containers.add(container);
            }
            Container[] containersArray = new Container[containers.size()];
            containers.toArray(containersArray);
            pojo.setContainers(containersArray);
        }
        return pojo;


    }
}
