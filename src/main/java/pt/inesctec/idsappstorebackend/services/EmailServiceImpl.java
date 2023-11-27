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

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private static final String LINK_LITERAL = "{link}";
    private static final String EMAIL_VERIFICATION_TEMPLATE = "classpath:static/verify-email.html";
    private static final String FORGOT_PASSWORD_TEMPLATE = "classpath:static/forgot-password.html";

    @Value("${spring.mail.username}")
    private String from;

    @Value("${mail.verification-path}")
    private String verificationPath;

    @Value("${mail.reset-password-path}")
    private String resetPasswordPath;

    private final JavaMailSender mailSender;
    private final ResourceLoader resourceLoader;

    @Override
    public void sendVerificationEmail(String to, String token) throws Exception {
        String content = loadTemplate(EMAIL_VERIFICATION_TEMPLATE);
        content = content.replace(LINK_LITERAL, verificationPath + "?token=" + token + "&email=" + to);
        sendEmail(from, to, "Wattchr - Verificação da conta", content);
    }

    @Override
    public void sendForgotPasswordEmail(String to, String token) throws Exception {
        String content = loadTemplate(FORGOT_PASSWORD_TEMPLATE);
        content = content.replace(LINK_LITERAL, resetPasswordPath + "?token=" + token + "&email=" + to);
        sendEmail(from, to, "Wattchr - Nova palavra pass", content);
    }

    private String loadTemplate(String path) throws IOException {
        Resource resource = resourceLoader.getResource(path);

        try (InputStream inputStream = resource.getInputStream()) {
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private void sendEmail(String from, String to, String subject, String content) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setFrom(from);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(content, true);
        mailSender.send(message);
    }
}
