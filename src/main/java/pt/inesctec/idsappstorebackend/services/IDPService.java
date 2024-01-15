package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.exceptions.AuthException;

public interface IDPService {

    void createUser(String email, String password) throws Exception;

    void verifyEmail(String token, String email) throws Exception;

    void resetPassword(String token, String email, String password) throws Exception;

    void changePassword(String email, String password) throws Exception;

    String login(String email, String password) throws AuthException;

    void validateClient(String token, boolean restricted) throws AuthException;

    void deleteByUsername(String username) throws AuthException;
}
