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
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import pt.inesctec.idsappstorebackend.exceptions.AuthException;
import pt.inesctec.idsappstorebackend.exceptions.InvalidRecommendationException;
import pt.inesctec.idsappstorebackend.models.RecommendationDTO;
import pt.inesctec.idsappstorebackend.services.RecommendationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@RestController
public class RecommendationController {

    public static final String RECOMMENDATIONS_PATH = "${base-path}/recommendations";
    public static final String USER_RECOMMENDATIONS_PATH = "${base-path}/user-recommendations";

    private final RecommendationService recommendationService;

    @Operation(
            summary = "Post a new recommendation ",
            description = "Insert a new recommendation to be included in the database. ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created",
                    headers = @Header(name = "Location", description = "Created recommendation uuid"),
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @PostMapping(RECOMMENDATIONS_PATH)
    public ResponseEntity<ResponseMessage> newRecommendation(@Parameter(description = "Bearer Token") @RequestHeader(name = "Authorization") String token,
                                                             @Valid @RequestBody RecommendationDTO recommendation) {
        try {
            RecommendationDTO savedRecommendation = recommendationService.createRecommendation(token, recommendation);
            HttpHeaders headers = new HttpHeaders();

            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add("Location", RECOMMENDATIONS_PATH + "/" + savedRecommendation.getId());

            return new ResponseEntity<>(ResponseMessage.created(), headers, HttpStatus.CREATED);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (InvalidRecommendationException e) {
            return new ResponseEntity<>(new ResponseMessage(e.getMessage()), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @Operation(
            summary = "Retrieve Recommendation for the authorized user.",
            description = "This endpoint provides access to the day-ahead energy consumption (decrease or increase) recommendations, created by the InterConnect Interoperable Recommender module (developed by INESC TEC). For details on the data responses and data models, please inspect the ‘Example Value’ and ‘Schema’ sections below.\n" +
                    "\n" +
                    "The Interoperable Recommender is a data-driven service designed to quantify, on a country level, the risk of loss of load or generation curtailment and then promote national-level actions to either increase or decrease energy consumption during periods of anticipated system vulnerability, based on publicly available data (e.g., ENTSO-E Transparency Portal). New hourly recommendations are provided daily, for the 24 hours of the next day.\n" +
                    "\n" +
                    "Currently national-level recommendations are being generated for the following countries (and country codes): Belgium (BE), Netherlands (NL), France (FR), Switzerland (CH), Austria (AT), Czech Republic (CZ), United Kingdom (UK), Hungary (HU), Spain (ES), Slovenia (SI), Serbia (RS), Poland (PL), Montenegro (ME), Romania (RO), Lithuania (LT), Bulgaria (BG), Latvia (LV), Bosnia and Herzegovina (BA), Slovakia (SK), Estonia (EE), Finland (FI), North Macedonia (MK), Portugal (PT), Greece (GR), Italy (IT), Croatia (HR), Germany (DE), Luxembourg (LU), Denmark (DK), Norway (NO), Sweden (SE), Cyprus (CY), Albania (AL).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = RecommendationDTO.class)))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @GetMapping(RECOMMENDATIONS_PATH)
    public ResponseEntity<?> getRecommendations(@Parameter(in = ParameterIn.HEADER, description = "Bearer Token", required = true) @RequestHeader(name = "Authorization") String token,
                                                @Parameter(description = "Data from when recommendations will be retrieved.", example = "YYYY-MM-DDT00:00:00Z") @RequestParam(name = "startDatetime", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDatetime,
                                                @Parameter(description = "Date up to when recommendations will be retrieved.", example = "YYYY-MM-DDT00:00:00Z") @RequestParam(name = "endDatetime", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDatetime,
                                                 @Parameter(description = "Code of the country for which recommendations will be retrieved.", example = "PT", required = true) @RequestParam(name = "countryCode") String countryCode,
                                                 @Parameter(description = "The zip code for which recommendations will be retrieved") @RequestParam(name = "zipCode", required = false) String zipCode,
                                                @Parameter(description = "The source of the recommendation") @RequestParam(name = "source", required = false) String source) {
        try {
            return new ResponseEntity<>(recommendationService.getRecommendations(token, startDatetime, endDatetime, countryCode, zipCode, source), HttpStatus.OK);
        } catch (AuthException e) {
            return new ResponseEntity<>(ResponseMessage.forbidden(), HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseMessage.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(
            summary = "Retrieve Recommendations.",
            description = "Retrieves all available recommendations since the LocalDateTime provided until request time, for a specific country and zipcode.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = RecommendationDTO.class)))),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseMessage.class)))
    })
    @GetMapping(USER_RECOMMENDATIONS_PATH)
    public ResponseEntity<?> getUserRecommendations(@Parameter(in = ParameterIn.HEADER, name = "Authorization", description = "JWT token for authentication", required = true) @RequestHeader("Authorization") String ignored,
                                                          @Parameter(description = "Code of the country for which recommendations will be retrieved.", required = true) @RequestParam(name = "countryCode") String countryCode,
                                                          @Parameter(description = "The zip code for which recommendations will be retrieved", required = true) @RequestParam(name = "zipCode") String zipCode) {
        try {
            return new ResponseEntity<>(recommendationService.getUserRecommendations(countryCode, zipCode), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ResponseEntity.internalServerError(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
