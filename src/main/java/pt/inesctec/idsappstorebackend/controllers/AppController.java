package pt.inesctec.idsappstorebackend.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.exceptions.AuthException;
import pt.inesctec.idsappstorebackend.models.AppCreateDTO;
import pt.inesctec.idsappstorebackend.models.AppVersionDTO;
import pt.inesctec.idsappstorebackend.models.UploadFileResponseDTO;
import pt.inesctec.idsappstorebackend.models.ids.ConnectorResourcesDTO;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerFullDTO;
import pt.inesctec.idsappstorebackend.models.ids.SelfDescriptionDTO;
import pt.inesctec.idsappstorebackend.services.AppServiceImpl;
import pt.inesctec.idsappstorebackend.services.FileStorageService;
import pt.inesctec.idsappstorebackend.services.IDPService;
import pt.inesctec.idsappstorebackend.services.TSGConnectorService;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@RequiredArgsConstructor
@RestController
public class AppController {

    private final AppServiceImpl appService;
    private final IDPService idp;
    private final FileStorageService fileStorageService;
    private final TSGConnectorService tsgConnectorService;

    private static final Logger LOG = LoggerFactory.getLogger(AppController.class);


    @PostMapping(AppStorePaths.APP_PATH)
    public ResponseEntity<?> newApp(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId, @RequestBody AppCreateDTO appDTO) throws AuthException {
        String userAccount = idp.getUserIdByAuthenticationPrincipal(principal);
        int reply = appService.createApp(appDTO, userAccount,appStoreId);

        if(reply==200){
            return ResponseEntity.ok().build();
        }
        if(reply==302){
            return ResponseEntity.status(HttpStatus.FOUND).body("Corresponding app and version already exist.");
        }
        else{
           return ResponseEntity.badRequest().body("It was not possible to create app "+appDTO.getName()+ " from: "+userAccount);
        }
    }


    @GetMapping(AppStorePaths.APP_PATH_ID)
    public ResponseEntity<?> getApp(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,@PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId) throws AuthException{
        String userAccount = idp.getUserIdByAuthenticationPrincipal(principal);
        App app = this.appService.getApp(appId);
        ResponseEntity<?> ret = null;

        if(app!=null){
            ret = ResponseEntity.ok().body(app);
        }
        else {
            ret = ResponseEntity.notFound().build();
            LOG.error("[AppController] It was not possible to delete app "+ appId + " from: "+userAccount);
        }
        return ret;
    }

    @PostMapping(AppStorePaths.APP_PATH_ID)
    public ResponseEntity<?> createAppVersion(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId, @RequestBody AppVersionDTO appVersionDTO){
        String userAccount = idp.getUserIdByAuthenticationPrincipal(principal);
        int reply = appService.createAppVersion(appId,appVersionDTO);

        ResponseEntity<?> ret = null;
        if(reply==200){
            return ResponseEntity.ok().build();
        }
        if(reply==404){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Corresponding app not found.");
        }
        if(reply==302){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Corresponding app version exists.");
        }
        else{
            return ResponseEntity.badRequest().body("It was not possible to create version "+ appVersionDTO.getVersion()+ " in app: "+appId +" by: "+ userAccount);
        }
    }

    @DeleteMapping(AppStorePaths.APP_PATH_ID)
    public ResponseEntity<?> removeApp(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,@PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId){
        App app = this.appService.getApp(appId);
        if(app!=null){
            this.appService.deleteApp(appId);
            ResponseMessage msg = ResponseMessage.ok();
            msg.setMessage("App instance deleted. "+appId);
            return new ResponseEntity<>(msg, HttpStatus.OK);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping(AppStorePaths.APP_VERSION_PATH_ID)
    public ResponseEntity<?> removeAppVersion(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,@PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId, @PathVariable("appVersionId") String appVersion){
        App app = this.appService.getApp(appId);
        if(app!=null){
            this.appService.deleteAppVersion(appId,appVersion);
            ResponseMessage msg = ResponseMessage.ok();
            msg.setMessage("App Version instance deleted. "+appId);
            return new ResponseEntity<>(msg, HttpStatus.OK);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping(AppStorePaths.APP_PATH+"/all")
    public ResponseEntity<List<App>> getAllApps(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId){
        List<App> appList = this.appService.getAllApps(appStoreId);
        if(appList.isEmpty())
            return ResponseEntity.notFound().build();
        else{
            return ResponseEntity.ok(appList);
        }
    }

    @GetMapping(AppStorePaths.MY_APP_PATH)
    public ResponseEntity<List<App>> getAllUserApps(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal){
        String userAccount = idp.getUserIdByAuthenticationPrincipal(principal);
        List<App> appList = this.appService.getUserApps(userAccount);
        if(appList.isEmpty())
            return ResponseEntity.notFound().build();
        else{
            return ResponseEntity.ok(appList);
        }
    }

    @PostMapping(AppStorePaths.APP_YAML_UPLOAD_PATH_URL)
    public UploadFileResponseDTO uploadFile(@RequestPart("file") MultipartFile file, String path) {
        String fileName = fileStorageService.storeFile(file, path);

        String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/downloadFile/")
                .path(fileName)
                .toUriString();

        return new UploadFileResponseDTO(fileName, fileDownloadUri,
                file.getContentType(), file.getSize());
    }

    @GetMapping(AppStorePaths.TEST_ENDPOINT)
    public ResponseEntity<?> testEndpoint(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal){
        //List<MetaDataBrokerFullDTO> metaDataBrokerFullDTOList = tsgConnectorService.getMetadataBrokerFullContext();
        //SelfDescriptionDTO selfDescriptionDTO = tsgConnectorService.getConnectorSelfDescription();
        List<ConnectorResourcesDTO> connectorResourcesDTO = tsgConnectorService.testConnectorConnection();
        return ResponseEntity.ok(connectorResourcesDTO);

    }



}
