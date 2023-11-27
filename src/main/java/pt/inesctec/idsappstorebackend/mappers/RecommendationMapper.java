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

package pt.inesctec.idsappstorebackend.mappers;

import pt.inesctec.idsappstorebackend.entities.DataItem;
import pt.inesctec.idsappstorebackend.entities.Recommendation;
import pt.inesctec.idsappstorebackend.models.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RecommendationMapper {

    private final DataItemMapper dataItemMapper;

    public Recommendation recommendationDtoToRecommendation(RecommendationDTO dto) {
        if (dto == null) {
            return null;
        }

        Recommendation recommendation = Recommendation.builder()
                .id(dto.getId())
                .countryCode(dto.getMetadata().getCountryCode())
                .countryName(dto.getMetadata().getCountryName())
                .zipCode(dto.getMetadata().getZipCode())
                .message(dto.getMetadata().getMessage())
                .createdBy(dto.getMetadata().getCreatedBy())
                .createdAt(dto.getMetadata().getCreatedAt())
                .startDatetime(dto.getMetadata().getPeriod().getStartDatetime())
                .endDatetime(dto.getMetadata().getPeriod().getEndDatetime())
                .build();

        Set<DataItem> dataItems = dto.getData()
                .stream()
                .map(dataItemMapper::dataItemDtoToDataItem)
                .collect(Collectors.toSet());

        dataItems.forEach(d -> d.setRecommendation(recommendation));
        recommendation.setDataItems(dataItems);

        return recommendation;
    }

    public RecommendationDTO recommendationToRecommendationDto(Recommendation recommendation) {
        if (recommendation == null) {
            return null;
        }

        List<DataItemDTO> dataItemDTOList = recommendation.getDataItems()
                .stream()
                .map(dataItemMapper::dataItemToDataItemDto)
                .sorted(Comparator.comparing(DataItemDTO::getDatetime))
                .toList();

        return RecommendationDTO.builder()
                .id(recommendation.getId())
                .metadata(RecommendationMetadataDTO.builder()
                        .countryCode(recommendation.getCountryCode())
                        .countryName(recommendation.getCountryName())
                        .zipCode(recommendation.getZipCode())
                        .message(recommendation.getMessage())
                        .createdAt(recommendation.getCreatedAt())
                        .createdBy(recommendation.getCreatedBy())
                        .period(RecommendationPeriodDTO.builder()
                                .startDatetime(recommendation.getStartDatetime())
                                .endDatetime(recommendation.getEndDatetime())
                                .build())
                        .build())
                .data(dataItemDTOList)
                .build();
    }
}
