/*
 *
 *  * Copyright (C) [2025], INESC TEC
 *  *
 *  * This software is authored by:
 *  * Fábio André Castanheira Luís Coelho
 *  *
 *  * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *  * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU Affero General Public License for more details.
 *  * You should have received a copy of the GNU Affero General Public License along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *  *
 *
 */

package pt.inesctec.idsappstorebackend.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.entities.UserDeletedData;
import pt.inesctec.idsappstorebackend.entities.UserLog;
import pt.inesctec.idsappstorebackend.exceptions.EmailAlreadyExistsException;
import pt.inesctec.idsappstorebackend.exceptions.InvalidEmailException;
import pt.inesctec.idsappstorebackend.exceptions.NotFoundException;
import pt.inesctec.idsappstorebackend.exceptions.WeakPasswordException;
import pt.inesctec.idsappstorebackend.mappers.UserAccountMapper;
import pt.inesctec.idsappstorebackend.models.*;
import pt.inesctec.idsappstorebackend.repositories.UserDeletedDataRepository;
import pt.inesctec.idsappstorebackend.repositories.UserLogRepository;
import pt.inesctec.idsappstorebackend.repositories.UserRepository;
import pt.inesctec.idsappstorebackend.utils.Hash;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class
UserServiceJPA implements UserService {

    private static final Logger LOG = LoggerFactory.getLogger(UserServiceJPA.class);

    private final UserRepository userRepository;
    private final UserLogRepository userLogRepository;
    private final UserDeletedDataRepository userDeletedDataRepository;
    private final UserAccountMapper userAccountMapper;
    private final IDPService IDPService;
    private final EmailService emailService;
    private final NotificationService notificationService;
    private final AppService appService;

    @Autowired
    private final IDPService idp;

    @Value("${users.days-to-remove}")
    private int daysToRemove;

    public UserAccountDTO loginUser(AuthDTO auth) throws Exception {
        String accessToken = IDPService.login(auth.getEmail(), auth.getPassword());
        UserAccount userAccount = userRepository.findByEmail(auth.getEmail());
        userAccount.setLoginDate(LocalDateTime.now());

        userRepository.save(userAccount);
        UserAccountDTO userAccountDTO = userAccountMapper.userAccountToUserAccountDto(userAccount);
        userAccountDTO.setAccessToken(accessToken);
        userAccountDTO.setSellerWallet(userAccount.getSellerWallet());
        return userAccountDTO;
    }

    public UUID createUser(AuthDTO auth) throws Exception {
        if (!validateEmail(auth.getEmail())) {
            throw new InvalidEmailException("Invalid email");
        }

        if (!validatePassword(auth.getPassword())) {
            throw new WeakPasswordException("Password is too weak");
        }

        if (userRepository.findByEmail(auth.getEmail()) != null) {
            throw new EmailAlreadyExistsException("Email already in use");
        }

        //userDeletedDataRepository.deleteByEmail(auth.getEmail());
        if(!IDPService.clientExists(auth.getEmail())){
            IDPService.createUser(auth.getEmail(), auth.getPassword(), auth.getName(), auth.getSurname());
        }

        String token = Hash.sha512(auth.getEmail());
        emailService.sendVerificationEmail(auth.getEmail(), token);

        UUID userId = userRepository.save(userAccountMapper.authDtoToUserAccount(auth)).getId();
        createUserLog(userId, auth.getEmail(), "USER CREATED");
        return userId;
    }

    @Override
    public void deleteUnusedAccounts() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime deleteUsersDate = now.minusDays(daysToRemove);
        Collection<UserAccount> unusedAccounts = userRepository.findByLoginDateLessThan(deleteUsersDate);

        try {
            for (UserAccount userAccount : unusedAccounts) {
                delete(userAccount);
            }
        } catch (Exception e) {
            LOG.info(e.getMessage());
        }
    }

    @Override
    public void deleteById(UUID userId) throws Exception {
        Optional<UserAccount> userAccount = userRepository.findById(userId);

        if (userAccount.isEmpty()) {
            throw new NotFoundException();
        }

        delete(userAccount.get());
    }

    @Override
    public void deletePermanently() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime deleteUsersDate = now.minusDays(daysToRemove);
        userDeletedDataRepository.deletePermanently(deleteUsersDate);
    }

    private void delete(UserAccount userAccount) throws Exception {
        UserAccountDTO userAccountDTO = userAccountMapper.userAccountToUserAccountDto(userAccount);
        IDPService.deleteByUsername(userAccountDTO.getEmail());
        userRepository.deleteById(userAccount.getId());
        createUserLog(userAccount.getId(), userAccountDTO.getEmail(), "USER DELETED");

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        try {
            String data = objectMapper.writeValueAsString(userAccountDTO);
            UserDeletedData userDeletedData = UserDeletedData.builder()
                    .userId(userAccountDTO.getId())
                    .email(userAccountDTO.getEmail())
                    .data(data)
                    .build();
            userDeletedDataRepository.save(userDeletedData);
        } catch (Exception e) {
            LOG.info("Could not save user data: " + e.getMessage());
        }
    }

    private void createUserLog(UUID userId, String email, String message) {
        UserLog userLog = UserLog.builder()
                .userId(userId)
                .email(email)
                .log(message)
                .build();
        userLogRepository.save(userLog);
        LOG.info(message + ": " + email);
    }

    public void verifyEmail(String token, String email) throws Exception {
        IDPService.verifyEmail(token, email);
    }

    public void forgotPassword(String email) throws Exception {
        emailService.sendForgotPasswordEmail(email, Hash.sha512(email));
    }

    public void resetPassword(ResetPasswordDTO resetPasswordDTO) throws Exception {
        if (!validatePassword(resetPasswordDTO.getPassword())) {
            throw new WeakPasswordException("Password is too weak");
        }

        IDPService.resetPassword(resetPasswordDTO.getToken(), resetPasswordDTO.getEmail(), resetPasswordDTO.getPassword());
    }

    public void changePassword(Jwt principal, AuthDTO auth) throws Exception {
        String accountEmail = this.idp.getUserEmailByAuthenticationPrincipal(principal);
        if (!validatePassword(auth.getPassword())) {
            throw new WeakPasswordException("Password is too weak");
        }

        IDPService.changePassword(accountEmail, auth.getPassword());
    }

    private boolean validateEmail(String email) {
        return Pattern.compile("^\\w+([.-]?\\w+)*@\\w+([.-]?\\w+)*(\\.\\w{2,3})+$")
                .matcher(email)
                .matches();
    }

    private boolean validatePassword(String password) {
        return Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,48}$")
                .matcher(password)
                .matches();
    }

    public NamedUserAccountDTO userInfo(Jwt principal){
        String accountEmail = this.idp.getUserEmailByAuthenticationPrincipal(principal);
        UserAccount userAccount = this.userRepository.findByEmail(accountEmail);
        NamedUserAccountDTO namedUserAccountDTO = this.idp.getUserInfo(principal);
        namedUserAccountDTO.setCreatedDate(userAccount.getCreatedDate());
        namedUserAccountDTO.setUpdateDate(userAccount.getUpdateDate());

        return namedUserAccountDTO;
    }

    public void patchUserInfo(Jwt principal, String givenName, String familyName, String provider,String sellerWallet){
        String accountEmail = this.idp.getUserEmailByAuthenticationPrincipal(principal);
        UserAccount userAccount = this.userRepository.findByEmail(accountEmail);
        if(provider!=null && !provider.isEmpty()){
            userAccount.setProvider(provider);
            this.userRepository.save(userAccount);
        }
        if(sellerWallet!=null || !sellerWallet.isEmpty()){
            userAccount.setSellerWallet(sellerWallet);
            this.userRepository.save(userAccount);
            this.appService.updateSellerWalletAddress(accountEmail,sellerWallet);
        }
        this.idp.patchUserInfo(principal,givenName,familyName);
    }

    public void patchUserIDSInfo(Jwt principal, String idsid, String curator, String maintainer){
        String accountEmail = this.idp.getUserEmailByAuthenticationPrincipal(principal);
        UserAccount userAccount = this.userRepository.findByEmail(accountEmail);
        if(idsid!=null && !idsid.isEmpty()){
            userAccount.setIdsid(idsid);
        }
        if(curator!=null && !curator.isEmpty()){
            userAccount.setCurator(curator);
        }
        if(maintainer!=null && !maintainer.isEmpty()){
            userAccount.setMaintainer(maintainer);
        }
        userRepository.save(userAccount);
    }

    public UserAccountIDSInfoDTO getUserIDSInfo(Jwt principal){
        String accountEmail = this.idp.getUserEmailByAuthenticationPrincipal(principal);
        UserAccount userAccount = this.userRepository.findByEmail(accountEmail);
        return new UserAccountIDSInfoDTO(userAccount.getIdsid(),userAccount.getCurator(),userAccount.getMaintainer());
    }

}