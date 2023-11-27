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

import pt.inesctec.idsappstorebackend.models.RecommendationDTO;

import java.time.LocalDateTime;
import java.util.List;

public interface RecommendationService {

    RecommendationDTO createRecommendation(String token, RecommendationDTO recommendation) throws Exception;

    List<RecommendationDTO> getUserRecommendations(String countryCode, String zipCode);

    List<RecommendationDTO> getRecommendations(String token, LocalDateTime startDatetime, LocalDateTime endDatetime,
                                               String countryCode, String zipCode, String source) throws Exception;
}
