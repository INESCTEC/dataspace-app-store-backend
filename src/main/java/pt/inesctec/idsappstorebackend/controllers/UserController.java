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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.RolesRepresentation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import pt.inesctec.idsappstorebackend.exceptions.*;
import pt.inesctec.idsappstorebackend.models.*;
import pt.inesctec.idsappstorebackend.services.IDPService;
import pt.inesctec.idsappstorebackend.services.UserService;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;

import java.util.UUID;
import java.util.List;

@CrossOrigin
@RequiredArgsConstructor
@RestController
public class UserController {

    @Autowired
    private final UserService userService;
    @Autowired
    private final IDPService idp;
    private static final Logger LOG = LoggerFactory.getLogger(UserController.class);

    @Operation(
            summary = "Creates a new user account record.",
            description = "Create a new user account.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    headers = @Header(name = "Location", description = "Created user uuid"),
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PostMapping(AppStorePaths.USERS_SIGNUP_PATH)
    public ResponseEntity<?> newUser(@RequestBody AuthDTO auth) {
        try {
            UUID savedUserId = userService.createUser(auth);
            HttpHeaders headers = new HttpHeaders();
            headers.add("Location", AppStorePaths.USERS_PATH + "/" + savedUserId);
            return new ResponseEntity<>(ResponseMessage.created(), headers, HttpStatus.CREATED);
        } catch (EmailAlreadyExistsException | InvalidEmailException | WeakPasswordException e) {
            return new ResponseEntity<>(new ResponseMessage(e.getMessage()), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            LOG.error("Exception on user controller: "+e);
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(AppStorePaths.USERS_ROLES_PATH)
    public ResponseEntity<?> roles(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal) {
        String email = this.idp.getUserEmailByAuthenticationPrincipal(principal);
        try {
            List<String> result = this.idp.getUserRoles(email);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(
            summary = "User account login",
            description = "User account login.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserAccountDTO.class))),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PostMapping(AppStorePaths.USERS_LOGIN_PATH)
    public ResponseEntity<?> login(@RequestBody AuthDTO auth) {
        try {
            UserAccountDTO result = userService.loginUser(auth);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(
            summary = "User account email verification.",
            description = "Verification of user account email.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @GetMapping(AppStorePaths.USERS_VERIFICATION_PATH)
    public ResponseEntity<?> verifyEmail(@Parameter(description = "Bearer Token") @RequestParam(name = "token") String token,
                                         @Parameter(description = "email") @RequestParam(name = "email") String email) {
        try {
            userService.verifyEmail(token, email);
            return new ResponseEntity<>(ResponseMessage.ok(), HttpStatus.OK);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(
            summary = "Recover password",
            description = "User account password recovery.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PostMapping(AppStorePaths.USERS_FORGOT_PASSWORD_PATH)
    public ResponseEntity<?> forgotPassword(@Parameter(description = "email") @RequestParam(name = "email") String email) {
        try {
            userService.forgotPassword(email);
            return new ResponseEntity<>(ResponseMessage.created(), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(
            summary = "Change password",
            description = "User account change password.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PostMapping(AppStorePaths.USERS_CHANGE_PASSWORD_PATH)
    public ResponseEntity<?> changePassword(@Parameter(in = ParameterIn.HEADER, name = "Authorization",
            description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,
                                            @RequestBody AuthDTO auth) {
        try {
            userService.changePassword(principal, auth);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (WeakPasswordException e) {
                return new ResponseEntity<>(new ResponseMessage(e.getMessage()), HttpStatus.BAD_REQUEST);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(
            summary = "Patch user info for IDS Identity Data",
            description = "User account IDS Identity Data.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PatchMapping(AppStorePaths.USERS_UPDATE_IDS_INFO_PATH)
    public ResponseEntity<?> patchIDSInfo(@Parameter(in = ParameterIn.HEADER, name = "Authorization",
            description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,
                                          @RequestBody UserAccountIDSInfoDTO userAccountIDSInfoDTO) {
        try {
            userService.patchUserIDSInfo(principal, userAccountIDSInfoDTO.getIdsid(), userAccountIDSInfoDTO.getCurator(), userAccountIDSInfoDTO.getMaintainer());
            return new ResponseEntity<>(HttpStatus.CREATED);
        }  catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(
            summary = "Get user info for IDS Identity Data",
            description = "User account IDS Identity Data.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @GetMapping(AppStorePaths.USERS_UPDATE_IDS_INFO_PATH)
    public ResponseEntity<UserAccountIDSInfoDTO> getIDSInfo(@Parameter(in = ParameterIn.HEADER, name = "Authorization",
            description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal) {
        UserAccountIDSInfoDTO userAccountIDSInfoDTO = null;
        try {
            userAccountIDSInfoDTO = userService.getUserIDSInfo(principal);

        }  catch (Exception e) {
        }
        if(userAccountIDSInfoDTO!=null){
            return ResponseEntity.ok(userAccountIDSInfoDTO);
        }
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Operation(
            summary = "Reset password",
            description = "User account password reset.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PostMapping(AppStorePaths.USERS_RESET_PASSWORD_PATH)
    public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordDTO resetPasswordDTO) {
        try {
            userService.resetPassword(resetPasswordDTO);
            return new ResponseEntity<>(ResponseMessage.created(), HttpStatus.CREATED);
        } catch (WeakPasswordException e) {
            return new ResponseEntity<>(new ResponseMessage(e.getMessage()), HttpStatus.BAD_REQUEST);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @Operation(
            summary = "User account update",
            description = "Partially update user account info.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "No Content",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "404", description = "Not Found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PatchMapping(AppStorePaths.USERS_INFO)
    public ResponseEntity<?> update(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal,
                                    @RequestBody UpdateUserAccountDTO u) {
        this.userService.patchUserInfo(principal,u.getName(),u.getSurname(),u.getProvider(),u.getSellerWallet());
        return new ResponseEntity<>(ResponseMessage.created(), HttpStatus.CREATED);
    }


    @Operation(
            summary = "User account delete",
            description = "Deletes a user account by email.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "No Content",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "404", description = "Not Found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @DeleteMapping(AppStorePaths.USERS_PATH_ID)
    public ResponseEntity<?> deleteById(@PathVariable("userId") UUID userId, @Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String ignored) {
        try {
            userService.deleteById(userId);
            return new ResponseEntity<>(new ResponseMessage("User deleted successfully"), HttpStatus.NO_CONTENT);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(ResponseMessage.notFound(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(AppStorePaths.USERS_INFO)
    public ResponseEntity<?> userinfo(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String jwt, @AuthenticationPrincipal Jwt principal) {
        NamedUserAccountDTO namedUserAccountDTO = this.userService.userInfo(principal);
        namedUserAccountDTO.setAccessToken(principal.getSubject());

        return ResponseEntity.ok(namedUserAccountDTO);
    }

}