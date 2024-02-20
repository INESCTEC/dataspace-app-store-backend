package pt.inesctec.idsappstorebackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;
import pt.inesctec.idsappstorebackend.config.FileStorageProperties;

@SpringBootApplication
@EnableScheduling // For running scheduler
@EnableConfigurationProperties({
		FileStorageProperties.class
})
public class IdsAppStoreBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(IdsAppStoreBackendApplication.class, args);
	}

}
