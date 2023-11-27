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

import pt.inesctec.idsappstorebackend.entities.UserRecommendation;
import pt.inesctec.idsappstorebackend.models.UserRecommendationDTO;
import org.springframework.stereotype.Component;

@Component
public class UserRecommendationMapper {

    public UserRecommendationDTO userRecommendationToUserRecommendationDto(UserRecommendation userRecommendation) {
        return UserRecommendationDTO.builder()
                .recommendationId(userRecommendation.getRecommendation().getId())
                .startDatetime(userRecommendation.getRecommendation().getStartDatetime())
                .message(userRecommendation.getRecommendation().getMessage())
                .rating(userRecommendation.getRating())
                .build();
    }
}
