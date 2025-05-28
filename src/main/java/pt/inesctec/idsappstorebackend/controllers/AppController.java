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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.entities.AppVersionImage;
import pt.inesctec.idsappstorebackend.exceptions.AppNotFoundException;
import pt.inesctec.idsappstorebackend.exceptions.AuthException;
import pt.inesctec.idsappstorebackend.models.*;
import pt.inesctec.idsappstorebackend.models.tsgConnector.TSGCoreContainerYAMLFilePOJO_3_2_8;
import pt.inesctec.idsappstorebackend.repositories.AppVersionImageRepository;
import pt.inesctec.idsappstorebackend.services.*;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@CrossOrigin
@RequiredArgsConstructor
@RestController
public class AppController {

    private final AppServiceImpl appService;
    private final IDPService idp;
    private final FileStorageService fileStorageService;
    private final TSGConnectorService tsgConnectorService;
    private final YamlProcessorServiceImpl yamlProcessorService;
    private final ComposeProcessorServiceImpl composeProcessorService;
    private final ExecutableImageProcessorServiceImpl executableImageProcessorService;
    private final HarborServiceImpl harborService;
    private final AppVersionImageRepository appVersionImageRepository;

    @Value("${file.upload-dir}")
    private String yamlFileServerDirPath;

    @Value("${app.deployURL}")
    private String appDeployUrl;

    @Value("${app.deployURLFilesFolder}")
    private String appDeployFilesConfigFolder;

    private static final Logger LOG = LoggerFactory.getLogger(AppController.class);

    @PostMapping(AppStorePaths.APP_PATH)
    public ResponseEntity<?> newApp(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId, @RequestBody AppCreateOrEditDTO appDTO) throws AuthException {
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        int reply = appService.createApp(appDTO, userAccount,appStoreId);

        if(reply==200){
            return ResponseEntity.ok().build();
        }
        if(reply==302){
            return ResponseEntity.status(HttpStatus.FOUND).body("Corresponding app and version already exist.");
        }
        if(reply==404){
            return ResponseEntity.status(HttpStatus.FOUND).body("The App could not be created. Please login first in the Registry.");
        }

        else{
           return ResponseEntity.badRequest().body("It was not possible to create app "+appDTO.getName()+ " from: "+userAccount);
        }
    }

    @PatchMapping(AppStorePaths.APP_PATH_ID)
    public ResponseEntity<?> editApp(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId, @RequestBody AppCreateOrEditDTO appDTO) throws AuthException {
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        int reply = appService.editApp(appId,appDTO,userAccount);
        if(reply==202){
            return ResponseEntity.accepted().build();
        }
        if(reply==206){
            return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT).body("Updating project visibility in the image repo was not possible.");
        }
        if(reply==403){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not own the app to which you are trying to create an app version.");
        }
        else{
            return ResponseEntity.badRequest().body("It was not possible to create app "+appDTO.getName()+ " from: "+userAccount);
        }
    }


    @GetMapping(AppStorePaths.APP_PATH_ID)
    //public ResponseEntity<App> getApp(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,@PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId) throws AuthException{
    public ResponseEntity<App> getApp(@PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId) throws AuthException{
        //String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        String userAccount = "no control";
        App app = this.appService.getApp(appId);
        ResponseEntity<App> ret = null;

        if(app!=null){
            ret = ResponseEntity.ok().body(app);
        }
        else {
            ret = ResponseEntity.notFound().build();
            LOG.error("[AppController] It was not possible to get app "+ appId + " from: "+userAccount);
        }
        return ret;
    }


    @PatchMapping(AppStorePaths.APP_PATH_ID_VISIBILITY)
    public ResponseEntity<?> toggleAppVisibility(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,@PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId, @RequestParam("visible") String visible) throws AuthException{
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        int reply = this.appService.toggleAppVisibility(appId,Boolean.parseBoolean(visible),userAccount);

        ResponseEntity<?> ret = null;
        if(reply==202){
            return ResponseEntity.accepted().build();
        }

        if(reply==403){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not own the app to which you are trying to create an app version.");
        }
        if(reply==404){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Corresponding app not found.");
        }
        return ret;
    }

    @PostMapping(AppStorePaths.APP_PATH_ID)
    public ResponseEntity<StringReplyDTO> createAppVersion(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId, @RequestBody AppVersionDTO appVersionDTO){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        String reply = appService.createAppVersion(appId,appVersionDTO, userAccount);

        ResponseEntity<?> ret = null;
        if(reply.equals("302")){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new StringReplyDTO("Corresponding app version exists."));
        }
        if(reply.equals("403")){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new StringReplyDTO("You do not own the app to which you are trying to create an app version."));
        }
        if(reply.equals("404")){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new StringReplyDTO("Corresponding app not found."));
        }
        else{
            return ResponseEntity.ok(new StringReplyDTO(reply));
            //return ResponseEntity.badRequest().body("It was not possible to create version "+ appVersionDTO.getVersion()+ " in app: "+appId +" by: "+ userAccount);
        }
    }

    @PostMapping(AppStorePaths.APP_VERSION_IMAGE_PATH_ID)
    public ResponseEntity<?> createAppVersionImage(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId, @PathVariable("appVersionId") String appVersionId, @RequestBody AppVersionImageDTO appVersionImageDTO){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        int reply = appService.createAppVersionImage(appId,appVersionId, appVersionImageDTO,userAccount);

        ResponseEntity<?> ret = null;
        if(reply==302){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Corresponding app version exists.");
        }
        if(reply==403){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not own the app to which you are trying to create an app version.");
        }
        if(reply==404){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Corresponding app not found.");
        }
        else{
            return ResponseEntity.ok(reply);
            //return ResponseEntity.badRequest().body("It was not possible to create version "+ appVersionDTO.getVersion()+ " in app: "+appId +" by: "+ userAccount);
        }
    }

    @PatchMapping(AppStorePaths.APP_VERSION_PATH_ID)
    public ResponseEntity<?> editAppVersion(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId, @PathVariable("appVersionId") String appVersion, @RequestBody AppVersionDTO appVersionDTO){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        int reply = appService.editAppVersion(appId,appVersion,appVersionDTO,userAccount);

        ResponseEntity<?> ret = null;
        if(reply==202){
            return ResponseEntity.accepted().build();
        }

        if(reply==403){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not own the app to which you are trying to create an app version.");
        }
        if(reply==404){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Corresponding app not found.");
        }
        return ret;
    }

    @DeleteMapping(AppStorePaths.APP_PATH_ID)
    public ResponseEntity<?> removeApp(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,@PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        App app = this.appService.getApp(appId);
        if(app!=null){
            int reply = this.appService.deleteApp(appId,userAccount);

            if(reply==403){
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not own the app to which you are trying to create an app version.");
            }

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
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        App app = this.appService.getApp(appId);;
        if(app!=null){
            int reply = this.appService.deleteAppVersion(appId,appVersion,userAccount);

            if(reply==403){
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not own the app to which you are trying to create an app version.");
            }
            ResponseMessage msg = ResponseMessage.ok();
            msg.setMessage("App Version instance deleted. "+appVersion);
            return new ResponseEntity<>(msg, HttpStatus.OK);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping(AppStorePaths.APP_VERSION_IMAGE_PATH_URL)
    public ResponseEntity<?> removeAppVersionImage(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,@PathVariable("appStoreId") String appStoreId, @PathVariable("appId") String appId, @PathVariable("appVersionId") String appVersion,  @PathVariable("imageId") String appVersionImage){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        App app = this.appService.getApp(appId);;
        if(app!=null){
            int reply = this.appService.deleteAppVersionImage(appId,appVersion,appVersionImage,userAccount);

            if(reply==403){
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not own the app to which you are trying to create an app version.");
            }
            ResponseMessage msg = ResponseMessage.ok();
            msg.setMessage("App Version Image deleted. "+appVersion);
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

    public ResponseEntity<List<App>> getAllPurchasedApps(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        List<App> appList = this.appService.getDownloadedAppsByUser(userAccount);
        if(appList.isEmpty())
            return ResponseEntity.notFound().build();
        else{
            return ResponseEntity.ok(appList);
        }
    }

    @GetMapping(AppStorePaths.MY_APP_PATH)
    public ResponseEntity<List<App>> getAllUserApps(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        List<App> appList = this.appService.getUserApps(userAccount);
        if(appList.isEmpty())
            return ResponseEntity.notFound().build();
        else{
            return ResponseEntity.ok(appList);
        }
    }

    @GetMapping(AppStorePaths.MY_APP_PURCHASES_PATH)
    public ResponseEntity<List<App>> getAllUserAppPurchases(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal){
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        List<App> appList = this.appService.getUserAppPurchases(userAccount);
        if(appList.isEmpty())
            return ResponseEntity.notFound().build();
        else{
            return ResponseEntity.ok(appList);
        }
    }

    @GetMapping(AppStorePaths.APP_VERSION_INFO)
    public ResponseEntity<AppVersionWithListDTO> getAAppVersionDetail(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appId") String appId,@PathVariable("appVersionId") String appVersionId){
        AppVersionWithListDTO appVersionWithListDTO = this.appService.getappVersionTags(appId,appVersionId);
        if(appVersionWithListDTO==null)
            return ResponseEntity.notFound().build();
        else{
            return ResponseEntity.ok(appVersionWithListDTO);
        }
    }

    @PostMapping(AppStorePaths.APP_YAML_UPLOAD_PATH_URL)
    public ResponseEntity<?> uploadFileOpenApiFile(@RequestParam("file") MultipartFile file, @PathVariable("appId") String appId,@PathVariable("appVersionId") String appVersion) {
        //if(!file.getContentType().equals("application/x-yaml")){
        //    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid file tpye. Only application/x-yaml files are eligible.");
        //}
        if(file.getSize() > 10000000){ // file size of 10MB
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is too large. Limit is 10MB");
        }
        String fileName = yamlProcessorService.generateFullOpenAPIFilePath(appId,appVersion);
        fileStorageService.storeFile(file,fileName);

        String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/downloadFile/")
                .path(fileName)
                .toUriString();

        this.appService.updateOpenAPIURL(appId,yamlProcessorService.generateDeployOpenAPIFilePath(appId,appVersion));

        return ResponseEntity.ok(new UploadFileResponseDTO(fileName, fileDownloadUri,file.getContentType(), file.getSize()));
    }

    @PostMapping(AppStorePaths.APP_EXE_UPLOAD_PATH)
    public ResponseEntity<?> uploadExecutableImageFile(@RequestParam("file") MultipartFile file, @PathVariable("appId") String appId,@PathVariable("appVersionId") String appVersion, @RequestHeader("componentName") String componentName,@RequestHeader("componentVersion") String componentVersion) {
        //if(file.getContentType().equals("application/x-msdownload") || file.getContentType().equals("application/octet-stream")) {
            if (file.getSize() > 300000000) { // file size of  300 MB
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is too large. Limit is 300MB");
            }
            AppVersionImage appVersionImage = this.appVersionImageRepository.findByComponentNameAndComponentVersion(componentName, componentVersion);
            String appVersionImageId = appVersionImage.getVersionImageId();
            String fileName = executableImageProcessorService.generateFullExecutableFilePath(appId, appVersion, appVersionImageId);
            fileStorageService.storeFile(file, fileName);

            String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/downloadFile/")
                    .path(fileName)
                    .toUriString();

            appVersionImage.setImageType("exe");
            appVersionImage.setRegistryImageURLName(fileName);
            this.appVersionImageRepository.save(appVersionImage);

            return ResponseEntity.ok(new UploadFileResponseDTO(fileName, fileDownloadUri, file.getContentType(), file.getSize()));
        //}
        //else{
        //    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid file tpye. Only application/x-msdownload and application/octet-stream files are eligible.");
        //}
    }

    @PostMapping(AppStorePaths.APP_VERSION_COMPOSE)
    public ResponseEntity<?> uploadAppVersionDockerCompose(@RequestParam("file") MultipartFile file, @PathVariable("appId") String appId,@PathVariable("appVersionId") String appVersion) {
        /*if(!file.getContentType().equals("application/yaml")){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid file tpye. Only application/yaml files are eligible.");
        }
        */
        if(file.getSize() > 10000000){ // file size of 10 MB
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is too large. Limit is 10MB");
        }
        String fileName = composeProcessorService.generateFullComposeFilePath(appId,appVersion);
        fileStorageService.storeFile(file,fileName);

        String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/downloadFile/")
                .path(fileName)
                .toUriString();

        this.appService.updateHasDockerComposeFile(appId,appVersion,true);
        return ResponseEntity.ok(new UploadFileResponseDTO(fileName, fileDownloadUri,file.getContentType(), file.getSize()));
    }

    @PostMapping(AppStorePaths.APP_VALUES_YAML_UPLOAD_PATH_URL)
    public ResponseEntity<?> uploadFileConnectorValuesYamlFile(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @RequestParam("file") MultipartFile file, @PathVariable("appId") String appId, @PathVariable("appVersionId") String appVersion) {
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        if(!file.getContentType().equals("application/x-yaml")){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid file tpye. Only application/x-yaml files are eligible.");
        }
        if(file.getSize() > 100000000){ // file size of 100MB
             return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is too large. Limit is 100MB");
        }

        String fileName = yamlProcessorService.generateFullTSGConfValuesPath(appId,appVersion);
        fileStorageService.storeFile(file,fileName);
        String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/downloadFile/")
                .path(fileName)
                .toUriString();
        return ResponseEntity.ok(new UploadFileResponseDTO(fileName, fileDownloadUri, file.getContentType(), file.getSize()));
    }

    @GetMapping (AppStorePaths.APP_TSG_CONFIG)
    public ResponseEntity<Resource> tsgConfigGenerator(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appId") String appId, @PathVariable("appVersionId") String appVersion) {
        Path fileStorageLocation = Paths.get(yamlFileServerDirPath);
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        TSGCoreContainerYAMLFilePOJO_3_2_8 pojo = null;
        Resource resource = null;
        try {
            pojo = tsgConnectorService.createAppConnectorDeployConfiguration_3_2_8(appId,appVersion,userAccount);
            String filePath = yamlProcessorService.processOutputFile(pojo,appId,appVersion);
            Path file = fileStorageLocation.resolve(filePath).normalize();
            resource = new UrlResource(file.toUri());
        } catch (AppNotFoundException e) {
            throw new RuntimeException(e);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        if(resource.exists() || resource.isReadable()){
            return ResponseEntity.ok().body(resource);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping (AppStorePaths.APP_VERSION_COMPOSE)
    public ResponseEntity<Resource> getAppVersionCompose(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appId") String appId, @PathVariable("appVersionId") String appVersion) {
        Resource resource = null;
        Path fileStorageLocation = Paths.get(composeProcessorService.generateFullComposeFilePath(appId,appVersion));
        try {
            resource = fileStorageService.loadFileAsResource(fileStorageLocation.toString());
        } catch (MalformedURLException e) {
            resource = null;
        }

        if(resource!=null && (resource.exists() || resource.isReadable())){
            return ResponseEntity.ok().body(resource);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping (AppStorePaths.APP_EXE_UPLOAD_PATH_URL)
    public ResponseEntity<Resource> getAppVersionImageExecutable(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appId") String appId, @PathVariable("appVersionId") String appVersion, @PathVariable("appVersionImageId") String appVersionImageId) {
        Resource resource = null;
        Path fileStorageLocation = Paths.get(executableImageProcessorService.generateFullExecutableFilePath(appId,appVersion,appVersionImageId));
        try {
            resource = fileStorageService.loadFileAsResource(fileStorageLocation.toString());
        } catch (MalformedURLException e) {
            resource = null;
        }

        if(resource!=null && (resource.exists() || resource.isReadable())){
            return ResponseEntity.ok().body(resource);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping(AppStorePaths.APP_STAGG_TESTS)
    public void staggGeature(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appId") String appId,@PathVariable("appVersionId") String appVersion) {

    }

    @GetMapping(AppStorePaths.APP_PATH_ID_VALIDATE_MARKETPLACE_TXN_APP)
    public ResponseEntity validateMarketPlaceAppTxn(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appId") String appId, @PathVariable("hash") String hash){
        int response = this.appService.validateMarketPlaceAppTxn(principal,appId,hash);
        if(response==HttpStatus.OK.value()){


            return ResponseEntity.ok().build();
        }
        else{
            return ResponseEntity.status(response).build();
        }
    }

}
