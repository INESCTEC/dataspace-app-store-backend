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

package pt.inesctec.idsappstorebackend.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;

@Jacksonized
@Builder
@Data
public class RecommendationMetadataDTO {

    @NotBlank
    @JsonProperty("country_code")
    private String countryCode;

    @NotBlank
    @JsonProperty("country_name")
    private String countryName;

    @JsonProperty("zip_code")
    @Schema(description = "Zip code reference (used for actions specialized by country DSO, currently available for Portugal only)")
    private String zipCode;

    private String message;

    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'")
    @JsonProperty("created_at")
    @Schema(description = "Recommendation creation date")
    private LocalDateTime createdAt;

    @NotNull
    @JsonProperty("created_by")
    @Schema(description = "Differentiates original recommendations (e.g., provided by INESC TEC recommender) from specialized actions defined by the country DSO")
    private String createdBy;

    @NotNull
    @Schema(description = "Contains recommendation execution output start and end datetime (in UTC)")
    private RecommendationPeriodDTO period;
}
