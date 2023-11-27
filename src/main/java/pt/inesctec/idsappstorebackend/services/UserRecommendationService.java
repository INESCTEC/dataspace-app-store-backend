package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.models.RecommendationRatingDTO;

import java.util.UUID;

public interface UserRecommendationService {

    void createUserRecommendation(UUID userId, RecommendationRatingDTO recommendationRatingDTO);
}
