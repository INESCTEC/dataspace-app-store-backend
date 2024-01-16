package pt.inesctec.idsappstorebackend.controllers;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.exceptions.AuthException;
import pt.inesctec.idsappstorebackend.models.AppDTO;
import pt.inesctec.idsappstorebackend.services.AppServiceImpl;
import pt.inesctec.idsappstorebackend.services.AppStoreServiceImpl;
import pt.inesctec.idsappstorebackend.services.IDPService;

@CrossOrigin
@RequiredArgsConstructor
@RestController
public class AppController {

    private final AppServiceImpl appService;
    private final IDPService idp;



    public ResponseEntity<?> newApp(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal, @RequestBody AppDTO appDTO) throws AuthException {
        idp.validateClient(jwt, false);
        String userAccount = idp.getUserIdByAuthenticationPrincipal(principal);
        App app = appService.createApp(appDTO, userAccount);

        return null;

    }

}
