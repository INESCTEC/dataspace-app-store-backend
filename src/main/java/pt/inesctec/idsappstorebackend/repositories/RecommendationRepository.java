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

package pt.inesctec.idsappstorebackend.repositories;

import pt.inesctec.idsappstorebackend.entities.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, UUID> {

    @Query("SELECT r FROM Recommendation r " +
            "JOIN FETCH r.dataItems " +
            "WHERE r.countryCode = :countryCode " +
            "ORDER BY r.startDatetime ASC")
    Collection<Recommendation> findAllByCountryCode(String countryCode);

    @Query("SELECT r FROM Recommendation r " +
            "JOIN FETCH r.dataItems " +
            "WHERE r.countryCode = :countryCode AND r.createdBy = :source " +
            "ORDER BY r.startDatetime ASC")
    Collection<Recommendation> findAllByCountryCodeAndSource(@Param("countryCode") String countryCode, @Param("source") String source);

    @Query("SELECT r FROM Recommendation r " +
            "JOIN FETCH r.dataItems " +
            "WHERE r.startDatetime >= :startDatetime AND r.countryCode = :countryCode " +
            "ORDER BY r.startDatetime ASC")
    Collection<Recommendation> findAllByStartDatetimeAndCountryCode(@Param("startDatetime") LocalDateTime startDatetime, @Param("countryCode") String countryCode);

    @Query("SELECT r FROM Recommendation r " +
            "JOIN FETCH r.dataItems " +
            "WHERE r.startDatetime >= :startDatetime AND r.countryCode = :countryCode " +
            "AND r.createdBy = :source " +
            "ORDER BY r.startDatetime ASC")
    Collection<Recommendation> findAllByStartDatetimeAndCountryCodeAndSource(@Param("startDatetime") LocalDateTime startDatetime, @Param("countryCode") String countryCode, @Param("source") String source);

    @Query("SELECT r FROM Recommendation r " +
            "JOIN FETCH r.dataItems " +
            "WHERE r.endDatetime <= :endDatetime AND r.countryCode = :countryCode " +
            "ORDER BY r.startDatetime ASC")
    Collection<Recommendation> findAllByEndDatetimeAndCountryCode(@Param("endDatetime") LocalDateTime endDatetime, @Param("countryCode") String countryCode);

    @Query("SELECT r FROM Recommendation r " +
            "JOIN FETCH r.dataItems " +
            "WHERE r.endDatetime <= :endDatetime AND r.countryCode = :countryCode " +
            "AND r.createdBy = :source " +
            "ORDER BY r.startDatetime ASC")
    Collection<Recommendation> findAllByEndDatetimeAndCountryCodeAndSource(@Param("endDatetime") LocalDateTime endDatetime, @Param("countryCode") String countryCode, @Param("source") String source);

    @Query("SELECT r FROM Recommendation r " +
            "JOIN FETCH r.dataItems " +
            "WHERE r.startDatetime >= :startDatetime AND r.endDatetime <= :endDatetime " +
            "AND r.countryCode = :countryCode " +
            "ORDER BY r.startDatetime ASC")
    Collection<Recommendation> findRecommendationBetweenDatesForOneCountry(@Param("startDatetime") LocalDateTime startDatetime, @Param("endDatetime") LocalDateTime endDatetime, @Param("countryCode") String countryCode);

    @Query("SELECT r FROM Recommendation r " +
            "JOIN FETCH r.dataItems " +
            "WHERE r.startDatetime >= :startDatetime AND r.endDatetime <= :endDatetime " +
            "AND r.countryCode = :countryCode AND r.createdBy = :source " +
            "ORDER BY r.startDatetime ASC")
    Collection<Recommendation> findRecommendationBetweenDatesForOneCountryAndSource(@Param("startDatetime") LocalDateTime startDatetime, @Param("endDatetime") LocalDateTime endDatetime, @Param("countryCode") String countryCode, @Param("source") String source);
}
