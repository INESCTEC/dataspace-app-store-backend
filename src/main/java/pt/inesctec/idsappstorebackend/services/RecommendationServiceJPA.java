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

package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.exceptions.InvalidRecommendationException;
import pt.inesctec.idsappstorebackend.mappers.RecommendationMapper;
import pt.inesctec.idsappstorebackend.models.DataItemDTO;
import pt.inesctec.idsappstorebackend.models.RecommendationDTO;
import pt.inesctec.idsappstorebackend.models.RecommendationMetadataDTO;
import pt.inesctec.idsappstorebackend.repositories.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecommendationServiceJPA implements RecommendationService {

    private static final int RECOMMENDATION_DATA_SIZE = 24;

    private final RecommendationRepository recommendationRepository;
    private final RecommendationMapper recommendationMapper;
    private final UserService userService;
    private final IDPService keycloak;

    @Override
    public RecommendationDTO createRecommendation(String token, RecommendationDTO recommendation) throws Exception {
        keycloak.validateClient(token, true);
        RecommendationMetadataDTO metadata = recommendation.getMetadata();
        List<DataItemDTO> dataItems = recommendation.getData();

        if (!metadata.getPeriod().getEndDatetime().isAfter(metadata.getPeriod().getStartDatetime())) {
            throw new InvalidRecommendationException("Recommendation end datetime should be after start datetime");
        }

        if (dataItems.size() != RECOMMENDATION_DATA_SIZE) {
            throw new InvalidRecommendationException("Recommendation must contain an array of 24 hours");
        }

        for (DataItemDTO dataItem : dataItems) {
            if (dataItem.getDatetime().isBefore(metadata.getPeriod().getStartDatetime())
                    || dataItem.getDatetime().isAfter(metadata.getPeriod().getEndDatetime()))     {
                throw new InvalidRecommendationException(dataItem.getDatetime() + " is not between the recommendation start and end datetime");
            }
        }

        userService.notifyUsers(recommendation.getMetadata().getCountryName(),
                recommendation.getMetadata().getZipCode(), recommendation.getMetadata().getMessage());
        return recommendationMapper
                .recommendationToRecommendationDto(
                        recommendationRepository.save(recommendationMapper.recommendationDtoToRecommendation(recommendation))
                );
    }

    @Override
    public List<RecommendationDTO> getUserRecommendations(String countryCode, String zipCode) {
        if (!StringUtils.hasText(countryCode) || !StringUtils.hasText(zipCode)) {
            return new ArrayList<>();
        }

        LocalDateTime startDatetime = LocalDateTime.of(LocalDate.now(), LocalTime.MIDNIGHT);
        return getRecommendationsByStartDatetimeAndCountryCode(startDatetime, countryCode, zipCode);
    }

    @Override
    public List<RecommendationDTO> getRecommendations(String token, LocalDateTime startDatetime, LocalDateTime endDatetime,
                                                      String countryCode, String zipCode, String source) throws Exception {
        keycloak.validateClient(token, false);

        if (!StringUtils.hasText(countryCode)) {
            return new ArrayList<>();
        }

        return getRecommendations(startDatetime, endDatetime, countryCode, zipCode, source);
    }

    private List<RecommendationDTO> getRecommendations(LocalDateTime startDatetime, LocalDateTime endDatetime,
                                                       String countryCode, String zipCode, String source) {
        if (startDatetime != null && endDatetime != null && StringUtils.hasText(source)) {
            return getRecommendationsByStartDatetimeAndEndDatetimeAndCountryCodeAndSource(startDatetime, endDatetime, countryCode, zipCode, source);
        }

        if (startDatetime != null && endDatetime != null && !StringUtils.hasText(source)) {
            return getRecommendationsByStartDatetimeAndEndDatetimeAndCountryCode(startDatetime, endDatetime, countryCode, zipCode);
        }

        if (startDatetime != null && endDatetime == null && !StringUtils.hasText(source)) {
            return getRecommendationsByStartDatetimeAndCountryCode(startDatetime, countryCode, zipCode);
        }

        if (startDatetime == null && endDatetime != null && !StringUtils.hasText(source)) {
            return getRecommendationsByEndDatetimeAndCountryCode(endDatetime, countryCode, zipCode);
        }

        if (startDatetime != null && endDatetime == null && StringUtils.hasText(source)) {
            return getRecommendationsByStartDatetimeAndCountryCodeAndSource(startDatetime, countryCode, zipCode, source);
        }

        if (startDatetime == null && endDatetime != null && StringUtils.hasText(source)) {
            return getRecommendationsByEndDatetimeAndCountryCodeAndSource(endDatetime, countryCode, zipCode, source);
        }

        if (startDatetime == null && endDatetime == null && StringUtils.hasText(source)) {
            return getRecommendationsByCountryCodeAndSource(countryCode, zipCode, source);
        }

        return getRecommendationsByCountryCode(countryCode, zipCode);
    }

    private List<RecommendationDTO> getRecommendationsByCountryCode(String countryCode, String zipCode) {
        List<RecommendationDTO> list = recommendationRepository.findAllByCountryCode(countryCode)
                .stream()
                .map(recommendationMapper::recommendationToRecommendationDto)
                .collect(Collectors.toList());

        if (StringUtils.hasText(zipCode)) {
            return filterListByZipCode(list, zipCode);
        }

        return list;
    }

    private List<RecommendationDTO> getRecommendationsByCountryCodeAndSource(String countryCode, String zipCode, String source) {
        List<RecommendationDTO> list = recommendationRepository.findAllByCountryCodeAndSource(countryCode, source)
                .stream()
                .map(recommendationMapper::recommendationToRecommendationDto)
                .collect(Collectors.toList());

        if (StringUtils.hasText(zipCode)) {
            return filterListByZipCode(list, zipCode);
        }

        return list;
    }

    private List<RecommendationDTO> getRecommendationsByStartDatetimeAndCountryCode(LocalDateTime startDatetime, String countryCode, String zipCode) {
        List<RecommendationDTO> list = recommendationRepository.findAllByStartDatetimeAndCountryCode(startDatetime, countryCode)
                .stream()
                .map(recommendationMapper::recommendationToRecommendationDto)
                .collect(Collectors.toList());

        if (StringUtils.hasText(zipCode)) {
            return filterListByZipCode(list, zipCode);
        }

        return list;
    }

    private List<RecommendationDTO> getRecommendationsByStartDatetimeAndCountryCodeAndSource(LocalDateTime startDatetime,
                                                                                             String countryCode, String zipCode, String source) {
        List<RecommendationDTO> list = recommendationRepository.findAllByStartDatetimeAndCountryCodeAndSource(startDatetime, countryCode, source)
                .stream()
                .map(recommendationMapper::recommendationToRecommendationDto)
                .collect(Collectors.toList());

        if (StringUtils.hasText(zipCode)) {
            return filterListByZipCode(list, zipCode);
        }

        return list;
    }

    private List<RecommendationDTO> getRecommendationsByEndDatetimeAndCountryCode(LocalDateTime endDatetime, String countryCode, String zipCode) {
        List<RecommendationDTO> list = recommendationRepository.findAllByEndDatetimeAndCountryCode(endDatetime, countryCode)
                .stream()
                .map(recommendationMapper::recommendationToRecommendationDto)
                .collect(Collectors.toList());

        if (StringUtils.hasText(zipCode)) {
            return filterListByZipCode(list, zipCode);
        }

        return list;
    }

    private List<RecommendationDTO> getRecommendationsByEndDatetimeAndCountryCodeAndSource(LocalDateTime endDatetime,
                                                                                           String countryCode, String zipCode, String source) {
        List<RecommendationDTO> list = recommendationRepository.findAllByEndDatetimeAndCountryCodeAndSource(endDatetime, countryCode, source)
                .stream()
                .map(recommendationMapper::recommendationToRecommendationDto)
                .collect(Collectors.toList());

        if (StringUtils.hasText(zipCode)) {
            return filterListByZipCode(list, zipCode);
        }

        return list;
    }

    private List<RecommendationDTO> getRecommendationsByStartDatetimeAndEndDatetimeAndCountryCode(LocalDateTime startDatetime, LocalDateTime endDatetime,
                                                                                                  String countryCode, String zipCode) {
        List<RecommendationDTO> list = recommendationRepository.findRecommendationBetweenDatesForOneCountry(startDatetime, endDatetime, countryCode)
                .stream()
                .map(recommendationMapper::recommendationToRecommendationDto)
                .collect(Collectors.toList());

        if (StringUtils.hasText(zipCode)) {
            return filterListByZipCode(list, zipCode);
        }

        return list;
    }

    private List<RecommendationDTO> getRecommendationsByStartDatetimeAndEndDatetimeAndCountryCodeAndSource(LocalDateTime startDatetime, LocalDateTime endDatetime,
                                                                                                           String countryCode, String zipCode, String source) {
        List<RecommendationDTO> list =
                recommendationRepository.findRecommendationBetweenDatesForOneCountryAndSource(startDatetime, endDatetime, countryCode, source)
                .stream()
                .map(recommendationMapper::recommendationToRecommendationDto)
                .collect(Collectors.toList());

        if (StringUtils.hasText(zipCode)) {
            return filterListByZipCode(list, zipCode);
        }

        return list;
    }

    private List<RecommendationDTO> filterListByZipCode(List<RecommendationDTO> list, String zipCode) {
        List<RecommendationDTO> result = new ArrayList<>();
        Map<LocalDateTime, List<RecommendationDTO>> recommendationsByDate =
                list.stream().collect(
                        Collectors.groupingBy(
                                        r -> r.getMetadata().getPeriod().getStartDatetime(),
                                        Collectors.mapping(r -> r, Collectors.toList())));

        for (List<RecommendationDTO> recommendations : recommendationsByDate.values()) {
            RecommendationDTO bestRecommendation = null;

            for (RecommendationDTO r : recommendations) {
                boolean validRecommendationForZipCode = isValidRecommendationForZipCode(r, zipCode);

                if (bestRecommendation == null && validRecommendationForZipCode) {
                    // We do not have the best recommendation yet,
                    // so we select the first one that we find
                    bestRecommendation = r;
                } else if (bestRecommendation != null && validRecommendationForZipCode) {
                    if (bestRecommendation.getMetadata().getZipCode() == null && r.getMetadata().getZipCode() != null) {
                        // Recommendations with zip code have higher priority
                        bestRecommendation = r;
                    } else if (r.getMetadata().getZipCode() != null
                            && r.getMetadata().getZipCode().length() > bestRecommendation.getMetadata().getZipCode().length()) {
                        // In here, we selected a recommendation with a zip code, but the current recommendation
                        // has a more complete zip code, meaning that is more targeted to the user's location
                        bestRecommendation = r;
                    } else if (bestRecommendation.getMetadata().getZipCode() != null && r.getMetadata().getZipCode() != null
                            && bestRecommendation.getMetadata().getZipCode().length() == r.getMetadata().getZipCode().length()
                            && r.getMetadata().getCreatedAt().isAfter(bestRecommendation.getMetadata().getCreatedAt())) {
                        // update from the dso in the same day
                        bestRecommendation = r;
                    } else if (bestRecommendation.getMetadata().getZipCode() == null & r.getMetadata().getZipCode() == null
                            && r.getMetadata().getCreatedAt().isAfter(bestRecommendation.getMetadata().getCreatedAt())) {
                        // update from the recommender in the same day
                        bestRecommendation = r;
                    }
                }
            }

            if (bestRecommendation != null) {
                List<DataItemDTO> sorted = new ArrayList<>(bestRecommendation.getData());
                sorted.sort(Comparator.comparing(DataItemDTO::getDatetime));
                bestRecommendation.setData(sorted);
                result.add(bestRecommendation);
            }
        }

        return result;
    }

    private boolean isValidRecommendationForZipCode(RecommendationDTO recommendationDTO, String zipCode) {
        return recommendationDTO.getMetadata().getZipCode() == null
                || (recommendationDTO.getMetadata().getZipCode().startsWith(zipCode) || zipCode.startsWith(recommendationDTO.getMetadata().getZipCode()));
    }
}
