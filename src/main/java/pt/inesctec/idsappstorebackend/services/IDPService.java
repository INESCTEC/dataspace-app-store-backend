package pt.inesctec.idsappstorebackend.services;

import org.keycloak.representations.idm.RoleRepresentation;
import org.springframework.security.oauth2.jwt.Jwt;
import pt.inesctec.idsappstorebackend.exceptions.AuthException;
import pt.inesctec.idsappstorebackend.models.NamedUserAccountDTO;

import java.util.List;

public interface IDPService {

    void createUser(String email, String password, String givenname,String surname) throws Exception;

    void verifyEmail(String token, String email) throws Exception;

    void resetPassword(String token, String email, String password) throws Exception;

    void changePassword(String email, String password) throws Exception;

    String login(String email, String password) throws AuthException;

    void validateClient(String token, boolean restricted) throws AuthException;

    void deleteByUsername(String username) throws AuthException;

     String getUserIdByAuthenticationPrincipal(Jwt principal);

    NamedUserAccountDTO getUserInfo(Jwt principal);

    public String getUserEmailByAuthenticationPrincipal(Jwt principal);

    public List<String> getUserRoles(String email) throws Exception;

    public void patchUserInfo(Jwt principal,String firstName,String lastName);

    public boolean clientExists(String email);

    public boolean isUserAdmin(String email);

}
