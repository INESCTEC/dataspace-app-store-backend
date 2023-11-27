package pt.inesctec.idsappstorebackend.mappers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.models.AuthDTO;
import pt.inesctec.idsappstorebackend.models.UserAccountDTO;
import pt.inesctec.idsappstorebackend.models.UserRecommendationDTO;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UserAccountMapper {

    private final UserRecommendationMapper userRecommendationMapper;

    public UserAccountDTO userAccountToUserAccountDto(UserAccount userAccount) {
        Set<UserRecommendationDTO> userRecommendations = userAccount.getUserRecommendations()
                .stream().map(userRecommendationMapper::userRecommendationToUserRecommendationDto)
                .collect(Collectors.toSet());

        return UserAccountDTO.builder()
                .id(userAccount.getId())
                .email(userAccount.getEmail())
                .country(userAccount.getCountry())
                .zipCode(userAccount.getZipCode())
                .notificationToken(userAccount.getNotificationToken())
                .household(userAccount.getHousehold())
                .children(userAccount.getChildren())
                .devices(userAccount.getDevices())
                .userRecommendations(userRecommendations)
                .version(userAccount.getVersion())
                .createdDate(userAccount.getCreatedDate())
                .updateDate(userAccount.getUpdateDate())
                .build();
    }

    public UserAccount authDtoToUserAccount(AuthDTO auth) {
        return UserAccount.builder()
                .email(auth.getEmail())
                .build();
    }
}
