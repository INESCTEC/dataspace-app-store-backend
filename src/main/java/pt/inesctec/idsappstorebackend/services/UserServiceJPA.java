/*
 * H2020 InterConnect - Wattchr
 * Copyright (C) 2023  INESC TEC
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 * A commercial license is also available for use in industrial projects and collaborations that do not wish to use the AGPL v3 license.
 * To obtain the commercial license please contact the INESC TEC Technology Licensing Office (TLO) at info.sal@inesctec.pt
 *
 *
 */

package pt.inesctec.idsappstorebackend.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pt.inesctec.idsappstorebackend.entities.*;
import pt.inesctec.idsappstorebackend.exceptions.*;
import pt.inesctec.idsappstorebackend.mappers.UserAccountMapper;
import pt.inesctec.idsappstorebackend.models.*;
import pt.inesctec.idsappstorebackend.repositories.UserDeletedDataRepository;
import pt.inesctec.idsappstorebackend.repositories.UserLogRepository;
import pt.inesctec.idsappstorebackend.repositories.UserRepository;
import pt.inesctec.idsappstorebackend.utils.Hash;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class UserServiceJPA implements UserService {

    private static final Logger LOG = LoggerFactory.getLogger(UserServiceJPA.class);

    private final UserRepository userRepository;
    private final UserLogRepository userLogRepository;
    private final UserDeletedDataRepository userDeletedDataRepository;
    private final UserAccountMapper userAccountMapper;
    private final IDPService IDPService;
    private final EmailService emailService;
    private final NotificationService notificationService;

    @Value("${users.days-to-remove}")
    private int daysToRemove;

    public UserAccountDTO loginUser(AuthDTO auth) throws Exception {
        String accessToken = IDPService.login(auth.getEmail(), auth.getPassword());
        UserAccount userAccount = userRepository.findByEmail(auth.getEmail());
        userAccount.setLoginDate(LocalDateTime.now());
        userRepository.save(userAccount);
        UserAccountDTO userAccountDTO = userAccountMapper.userAccountToUserAccountDto(userAccount);
        userAccountDTO.setAccessToken(accessToken);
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

        userDeletedDataRepository.deleteByEmail(auth.getEmail());
        IDPService.createUser(auth.getEmail(), auth.getPassword());

        String token = Hash.sha512(auth.getEmail());
        emailService.sendVerificationEmail(auth.getEmail(), token);

        UUID userId = userRepository.save(userAccountMapper.authDtoToUserAccount(auth)).getId();
        createUserLog(userId, auth.getEmail(), "USER CREATED");
        return userId;
    }

    public Optional<UserAccountDTO> updateUser(UUID userId, UserAccountUpdateDTO userUpdate) throws InvalidZipCodeException {
        AtomicReference<Optional<UserAccountDTO>> atomicReference = new AtomicReference<>();

        if (StringUtils.hasText(userUpdate.getZipCode()) && !isZipCodeValid(userUpdate.getZipCode())) {
            throw new InvalidZipCodeException("Invalid zip code format");
        }

        userRepository.findById(userId).ifPresentOrElse(foundUser -> {
            if (StringUtils.hasText(userUpdate.getCountry())) {
                foundUser.setCountry(userUpdate.getCountry());
            }

            if (StringUtils.hasText(userUpdate.getZipCode())) {
                foundUser.setZipCode(userUpdate.getZipCode());
            }

            foundUser.setNotificationToken(userUpdate.getNotificationToken());

            if (userUpdate.getHousehold() != null) {
                foundUser.setHousehold(userUpdate.getHousehold());
            }

            if (userUpdate.getChildren() != null) {
                foundUser.setChildren(userUpdate.getChildren());
            }

            if (userUpdate.getDevices() != null) {
                foundUser.setDevices(userUpdate.getDevices());
            }

            atomicReference.set(Optional.of(userAccountMapper
                    .userAccountToUserAccountDto(userRepository.save(foundUser))));

            String email = userRepository.getEmail(userId.toString());
            createUserLog(userId, email, "USER UPDATED");
        }, () -> atomicReference.set(Optional.empty()));

        return atomicReference.get();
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

    public boolean isZipCodeValid(String zipCode) {
        return Pattern.matches("(^\\d{4}-\\d{3}$)", zipCode);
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

    public void changePassword(AuthDTO auth) throws Exception {
        if (!validatePassword(auth.getPassword())) {
            throw new WeakPasswordException("Password is too weak");
        }

        IDPService.changePassword(auth.getEmail(), auth.getPassword());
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

    public void notifyUsers(String country, String zipCode, String message) {
        if (country == null) {
            return;
        }

        String body = message == null ? "" : message;

        if (zipCode == null) {
             userRepository.findAllByCountryAndNotificationTokenIsNotNull(country)
                     .forEach(u -> notificationService
                             .sendNotification(u.getNotificationToken(), "Nova recomendação", body));
             return;
        }

         userRepository.findAllByCountryAndZipCode(country, zipCode)
                 .forEach(u -> notificationService
                         .sendNotification(u.getNotificationToken(), "Nova recomendação", body));
    }

    public Set<String> findAllZipCodes(String clientToken, String countryCode) throws Exception {
        IDPService.validateClient(clientToken, true);

        if (StringUtils.hasText(countryCode)) {
            return new HashSet<>(userRepository.findAllZipCodesByCountryCode(countryCode));
        }

        return new HashSet<>(userRepository.findAllZipCodes());
    }
}