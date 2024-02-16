package pt.inesctec.idsappstorebackend.controllers;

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
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.exceptions.AuthException;
import pt.inesctec.idsappstorebackend.models.AppCreateDTO;
import pt.inesctec.idsappstorebackend.services.AppServiceImpl;
import pt.inesctec.idsappstorebackend.services.IDPService;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;

import java.util.List;
import java.util.UUID;

@CrossOrigin
@RequiredArgsConstructor
@RestController
public class AppController {

    private final AppServiceImpl appService;
    private final IDPService idp;

    private static final Logger LOG = LoggerFactory.getLogger(AppController.class);


    @PostMapping(AppStorePaths.APP_PATH)
    public ResponseEntity<?> newApp(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @PathVariable("appStoreId") String appStoreId, @RequestBody AppCreateDTO appDTO) throws AuthException {
        String userAccount = idp.getUserIdByAuthenticationPrincipal(principal);
        App app = appService.createApp(appDTO, userAccount,appStoreId);

        ResponseEntity<?> ret = null;
        if(app!=null){
            ret = ResponseEntity.ok().body(app);
        }
        else{
            ret = ResponseEntity.badRequest().body("It was not possible to create app "+appDTO.getName() + " from: "+userAccount);
        }
        return ret;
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


}
