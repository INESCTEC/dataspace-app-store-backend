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
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import pt.inesctec.idsappstorebackend.exceptions.AuthException;
import pt.inesctec.idsappstorebackend.models.EcoTipDTO;
import pt.inesctec.idsappstorebackend.services.EcoTipService;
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

import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class EcoTipController {

    public static final String ECO_TIPS_PATH = "${base-path}/eco-tips";
    public static final String USER_ECO_TIPS_PATH = "${base-path}/user-eco-tips";

    private final EcoTipService ecoTipService;

    @Operation(
            summary = "Post a new Eco-tip",
            description = "Insert a new Eco-Tip to be included in the database.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    headers = @Header(name = "Location", description = "Created eco tip uuid"),
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PostMapping(ECO_TIPS_PATH)
    public ResponseEntity<?> newEcoTip(@Parameter(description = "Bearer Token") @RequestHeader(name = "Authorization") String token,
                                       @RequestBody EcoTipDTO ecoTip) {
        try {
            EcoTipDTO savedEcoTip = ecoTipService.createEcoTip(token, ecoTip);
            HttpHeaders headers = new HttpHeaders();
            headers.add("Location", ECO_TIPS_PATH + "/" + savedEcoTip.getId());
            return new ResponseEntity<>(ResponseMessage.created(), headers, HttpStatus.CREATED);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(
            summary = "Retrieve Eco-tip.",
            description = "Retrieves a random Eco-Tip from the database.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = EcoTipDTO.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @GetMapping(USER_ECO_TIPS_PATH)
    public ResponseEntity<?> getEcoTip(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String ignored,
                               @Parameter(description = "The ID from the last used Eco-Tip") @RequestParam(name="lastEcoTip", required = false) UUID lastEcoTip) {
        try {
            return new ResponseEntity<>(ecoTipService.getRandomEcoTip(lastEcoTip), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
