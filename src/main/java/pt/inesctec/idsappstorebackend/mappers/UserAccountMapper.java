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

    public UserAccountDTO userAccountToUserAccountDto(UserAccount userAccount) {

        return UserAccountDTO.builder()
                .id(userAccount.getId())
                .email(userAccount.getEmail())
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
