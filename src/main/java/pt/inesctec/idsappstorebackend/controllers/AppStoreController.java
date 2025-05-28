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
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.inesctec.idsappstorebackend.entities.AppStore;
import pt.inesctec.idsappstorebackend.models.AppStoreDTO;
import pt.inesctec.idsappstorebackend.services.AppStoreServiceImpl;
import pt.inesctec.idsappstorebackend.services.UserService;
import pt.inesctec.idsappstorebackend.utils.AppStorePaths;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;

@CrossOrigin
@RequiredArgsConstructor
@RestController
public class AppStoreController {

    private final AppStoreServiceImpl appStoreService;
    private final UserService userService;

    @Operation(
            summary = "Creates a new app store instance.",
            description = "Create a new app store instance.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PostMapping(AppStorePaths.STORE_PATH+"/create")
    public ResponseEntity<?> newStore(@Parameter(in = ParameterIn.HEADER, name = "Authorization",
            description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String ignored, @RequestBody AppStoreDTO storeDTO){
        AppStore appStore = appStoreService.createAppStoreInstance(storeDTO);
        return new ResponseEntity<>(ResponseMessage.created(), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete app store instance.",
            description = "Delete app store instance.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @DeleteMapping(AppStorePaths.STORE_PATH)
    public ResponseEntity<?> deleteStore(@Parameter(in = ParameterIn.HEADER, name = "Authorization",
            description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String ignored, @RequestParam(name = "storeId") String storeId){
        appStoreService.deleteAppStoreInstance(storeId);
        ResponseMessage msg = ResponseMessage.ok();
        msg.setMessage("App Store instance deleted. "+storeId);
        return new ResponseEntity<>(msg,HttpStatus.OK);
    }

}
