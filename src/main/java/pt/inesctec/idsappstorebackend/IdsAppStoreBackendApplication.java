package pt.inesctec.idsappstorebackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // For running scheduler
public class IdsAppStoreBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(IdsAppStoreBackendApplication.class, args);
	}

}
