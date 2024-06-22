package pt.inesctec.idsappstorebackend.services;

import org.springframework.security.oauth2.jwt.Jwt;
import pt.inesctec.idsappstorebackend.models.*;

import java.util.UUID;

public interface UserService {

    UserAccountDTO loginUser(AuthDTO auth) throws Exception;

    UUID createUser(AuthDTO auth) throws Exception;

    void verifyEmail(String token, String email) throws Exception;

    void forgotPassword(String email) throws Exception;

    void resetPassword(ResetPasswordDTO resetPasswordDTO) throws Exception;

    public void changePassword(Jwt principal, AuthDTO auth) throws Exception;

    void deleteUnusedAccounts();

    void deleteById(UUID userId) throws Exception;

    void deletePermanently();

    NamedUserAccountDTO userInfo(Jwt principal);

    public void patchUserIDSInfo(Jwt principal, String idsid, String curator, String maintainer);

    public UserAccountIDSInfoDTO getUserIDSInfo(Jwt principal);

    public void patchUserInfo(Jwt principal, String givenName, String familyName, String provider,String sellerWallet);

}
