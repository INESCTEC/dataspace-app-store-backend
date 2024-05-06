package pt.inesctec.idsappstorebackend.config;

import com.squareup.okhttp.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HarborOkHttpClientConfig {

    @Bean
    public OkHttpClient configureHarborOkHttpClient(){
        return new OkHttpClient();
    }
}
