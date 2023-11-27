/*
 * H2020 InterConnect - Wattchr
 * Copyright (C) 2023  INESC TEC
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 * A commercial license is also available for use in industrial projects and collaborations that do not wish to use the AGPL v3 license.
 * To obtain the commercial license please contact the INESC TEC Technology Licensing Office (TLO) at info.sal@inesctec.pt
 *
 *
 */

package pt.inesctec.idsappstorebackend.controllers;

import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import pt.inesctec.idsappstorebackend.exceptions.*;
import pt.inesctec.idsappstorebackend.models.*;
import pt.inesctec.idsappstorebackend.services.UserRecommendationService;
import pt.inesctec.idsappstorebackend.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;

import java.util.*;

@CrossOrigin
@RequiredArgsConstructor
@RestController
public class UserController {

    public static final String USERS_PATH = "${base-path}/users";
    public static final String USERS_VERIFICATION_PATH = "${base-path}/users/verification";
    public static final String USERS_FORGOT_PASSWORD_PATH = "${base-path}/users/forgot-password";
    public static final String USERS_RESET_PASSWORD_PATH = "${base-path}/users/reset-password";
    public static final String USERS_CHANGE_PASSWORD_PATH = "${base-path}/users/change-password";
    public static final String USERS_PATH_ID = USERS_PATH + "/{userId}";
    public static final String USERS_PATH_ZIP_CODES = USERS_PATH + "/zip-codes";
    public static final String USERS_RECOMMENDATIONS_PATH = USERS_PATH_ID + "/recommendations";
    public static final String USERS_SIGNUP_PATH = USERS_PATH + "/signup";
    public static final String USERS_LOGIN_PATH = USERS_PATH + "/login";

    private final UserService userService;
    private final UserRecommendationService userRecommendationService;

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
    @PostMapping(USERS_SIGNUP_PATH)
    public ResponseEntity<?> newUser(@RequestBody AuthDTO auth) {
        try {
            UUID savedUserId = userService.createUser(auth);
            HttpHeaders headers = new HttpHeaders();
            headers.add("Location", USERS_PATH + "/" + savedUserId);
            return new ResponseEntity<>(ResponseMessage.created(), headers, HttpStatus.CREATED);
        } catch (EmailAlreadyExistsException | InvalidEmailException | WeakPasswordException e) {
            return new ResponseEntity<>(new ResponseMessage(e.getMessage()), HttpStatus.BAD_REQUEST);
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
    @PostMapping(USERS_LOGIN_PATH)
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
    @GetMapping(USERS_VERIFICATION_PATH)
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
    @PostMapping(USERS_FORGOT_PASSWORD_PATH)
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
    @PostMapping(USERS_CHANGE_PASSWORD_PATH)
    public ResponseEntity<?> changePassword(@Parameter(in = ParameterIn.HEADER, name = "Authorization",
            description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String ignored,
                                            @RequestBody AuthDTO auth) {
        try {
            userService.changePassword(auth);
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
    @PostMapping(USERS_RESET_PASSWORD_PATH)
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
    @PatchMapping(USERS_PATH_ID)
    public ResponseEntity<?> update(@PathVariable("userId") UUID userId,
                                    @Parameter(in = ParameterIn.HEADER, name = "Authorization",
                                            description = "JWT token for authentication", required = true)
                                    @RequestHeader("Authorization") String ignored,
                                    @RequestBody UserAccountUpdateDTO userUpdate) {
        try {
            Optional<UserAccountDTO> result = userService.updateUser(userId, userUpdate);

            if (result.isEmpty()) {
                return new ResponseEntity<>(ResponseMessage.notFound(), HttpStatus.NOT_FOUND);
            }

            return new ResponseEntity<>(new ResponseMessage("User updated successfully"), HttpStatus.NO_CONTENT);
        } catch (InvalidZipCodeException e) {
            return new ResponseEntity<>(new ResponseMessage(e.getMessage()), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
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
    @DeleteMapping(USERS_PATH_ID)
    public ResponseEntity<?> deleteById(@PathVariable("userId") UUID userId,
                                           @Parameter(in = ParameterIn.HEADER, name = "Authorization",
                                                   description = "JWT token for authentication", required = true)
                                           @RequestHeader("Authorization") String ignored) {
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

    @Operation(
            summary = "Creates a new user feedback record.",
            description = "Adds information about a user feedback over a recommendation.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PostMapping(USERS_RECOMMENDATIONS_PATH)
    public ResponseEntity<?> newUserRecommendation(@PathVariable("userId") UUID userId,
                                                   @Parameter(in = ParameterIn.HEADER, name = "Authorization",
                                                           description = "JWT token for authentication", required = true)
                                                   @RequestHeader("Authorization") String ignored,
                                                   @RequestBody RecommendationRatingDTO recommendationRatingDTO) {
        try {
            userRecommendationService.createUserRecommendation(userId, recommendationRatingDTO);
            return new ResponseEntity<>(ResponseMessage.created(), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(
            summary = "Retrieve zip codes for the authorized user.",
            description = "Retrieves all available zip codes for the authorized user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = String.class)))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @GetMapping(USERS_PATH_ZIP_CODES)
    public ResponseEntity<?> getAllZipCodes(@Parameter(description = "Bearer Token") @RequestHeader(name = "Authorization") String token,
                                            @Parameter(description = "Code of the country for which recommendations will be retrieved.") @RequestParam(name= "countryCode", required = false) String countryCode) {
        try {
            return new ResponseEntity<>(userService.findAllZipCodes(token, countryCode), HttpStatus.OK);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}