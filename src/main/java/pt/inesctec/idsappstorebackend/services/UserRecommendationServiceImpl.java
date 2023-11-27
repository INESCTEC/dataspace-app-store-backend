package pt.inesctec.idsappstorebackend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.entities.Recommendation;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.entities.UserRecommendation;
import pt.inesctec.idsappstorebackend.entities.UserRecommendationKey;
import pt.inesctec.idsappstorebackend.models.RecommendationRatingDTO;
import pt.inesctec.idsappstorebackend.repositories.RecommendationRepository;
import pt.inesctec.idsappstorebackend.repositories.UserRecommendationRepository;
import pt.inesctec.idsappstorebackend.repositories.UserRepository;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserRecommendationServiceImpl implements UserRecommendationService {

    private final UserRepository userRepository;
    private final UserRecommendationRepository userRecommendationRepository;
    private final RecommendationRepository recommendationRepository;

    @Override
    public void createUserRecommendation(UUID userId, RecommendationRatingDTO recommendationRatingDTO) {
        Optional<UserAccount> userAccount = userRepository.findById(userId);
        Optional<Recommendation> recommendation = recommendationRepository
                .findById(recommendationRatingDTO.getRecommendationId());

        if (userAccount.isEmpty() || recommendation.isEmpty()) {
            return;
        }

        UserRecommendation entity = UserRecommendation.builder()
                .id(new UserRecommendationKey(
                        userId,
                        recommendationRatingDTO.getRecommendationId()))
                .rating(recommendationRatingDTO.getRating())
                .userAccount(userAccount.get())
                .recommendation(recommendation.get())
                .build();

        userRecommendationRepository.save(entity);
    }
}
