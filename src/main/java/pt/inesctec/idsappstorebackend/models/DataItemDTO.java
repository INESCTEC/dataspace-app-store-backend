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
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;
import java.util.UUID;

@Jacksonized
@Builder
@Data
public class DataItemDTO {

    @Schema(description = "Object UUID")
    private UUID id;

    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'")
    @Schema(description = "Recommendation period timestamp reference (in UTC)")
    private LocalDateTime datetime;

    @Schema(description = "Deterministic Rule for Reserve (DRR), calculated as a reference to characterize the tertiary reserve (MW) requirements, and is currently the same rule for all countries")
    private Double drr;

    @Schema(description = "Reserve capacity is the reserve level (MW) required to meet the system’s risk threshold level. It is calculated from the interception of the risk-reserve curve with a pre-defined risk threshold, which is currently the same for all countries")
    private Double reserve;

    @JsonProperty("risk_evaluation")
    @Schema(description = "The risk evaluation is the outcome of comparing the Reserve level with the Deterministic Rule for Reserve for both the upward and downward reserve. The possible evaluations are: · ‘not available’ – No recommendation was issued by the Recommender due to insufficient data or internal error. · ‘healthy’ – The system is not at risk of loss of load or energy generation curtailment and no action is expected. · ‘increase’ – The country (or an interconnected country) is at risk for generation curtailment and raised the need for an increase in the electricity consumption. · ‘decrease’ – The country (or an interconnected country) is at risk for loss of load and raised the need for a decrease in the electricity consumption.")
    private String riskEvaluation;

    @JsonProperty("risk_level")
    @Schema(description = "Risk level characterizes the magnitude associated with the risk evaluation and expected actions. The value is defined as 0 for the healthy state, and ranges from 1 to 4 (Low, Medium, High, and Very High risk) if either decrease or increase actions are expected.")
    private Integer riskLevel;

    @Schema(description = "· \"individual\" – The recommendation for this country was caused by the needs of the country itself, to help mitigate its risk. · \"interconnection\" – The recommendation for this country was caused by the needs of an interconnected country, to help mitigate its risk.")
    private String origin;
}
