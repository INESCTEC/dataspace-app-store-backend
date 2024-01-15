package pt.inesctec.idsappstorebackend.services;

public interface EmailService {

    void sendVerificationEmail(String to, String token) throws Exception;

    void sendForgotPasswordEmail(String to, String token) throws Exception;
}
