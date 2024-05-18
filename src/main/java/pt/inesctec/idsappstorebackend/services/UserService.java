package pt.inesctec.idsappstorebackend.services;

import org.springframework.security.oauth2.jwt.Jwt;
import pt.inesctec.idsappstorebackend.models.AuthDTO;
import pt.inesctec.idsappstorebackend.models.NamedUserAccountDTO;
import pt.inesctec.idsappstorebackend.models.ResetPasswordDTO;
import pt.inesctec.idsappstorebackend.models.UserAccountDTO;

import java.util.UUID;

public interface UserService {

    UserAccountDTO loginUser(AuthDTO auth) throws Exception;

    UUID createUser(AuthDTO auth) throws Exception;

    void verifyEmail(String token, String email) throws Exception;

    void forgotPassword(String email) throws Exception;

    void resetPassword(ResetPasswordDTO resetPasswordDTO) throws Exception;

    void changePassword(AuthDTO auth) throws Exception;

    void deleteUnusedAccounts();

    void deleteById(UUID userId) throws Exception;

    void deletePermanently();

    NamedUserAccountDTO userInfo(Jwt principal);

    public void patchUserIDSInfo(Jwt principal, String idsid, String curator, String maintainer);

}
