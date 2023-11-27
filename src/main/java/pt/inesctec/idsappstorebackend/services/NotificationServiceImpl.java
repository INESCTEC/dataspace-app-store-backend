package pt.inesctec.idsappstorebackend.services;

import lombok.RequiredArgsConstructor;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private static final String EXPO_PUSH_URL = "https://exp.host/--/api/v2/push/send";
    private static final MediaType JSON = MediaType.get("application/json");
    private static final Logger LOG = LoggerFactory.getLogger(NotificationServiceImpl.class);

    private final OkHttpClient httpClient = new OkHttpClient();

    @Override
    public void sendNotification(String pushNotificationsToken, String title, String body) {
        String json = String.format("{\"to\": \"%s\", \"title\": \"%s\", \"body\": \"%s\"}",
                pushNotificationsToken, title, body);
        RequestBody requestBody = RequestBody.create(json, JSON);
        Request request = new Request.Builder()
                .url(EXPO_PUSH_URL)
                .post(requestBody)
                .addHeader("Accept", "application/json")
                .addHeader("Content-Type", "application/json")
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                LOG.debug("Failed to send push notification. Response code: " + response.code());
            }

            if (response.body() != null) {
                LOG.debug("Push notification sent successfully. Response: " + response.body().string());
            }
        } catch (IOException e) {
            LOG.debug(e.getMessage());
        }
    }
}
