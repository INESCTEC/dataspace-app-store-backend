package pt.inesctec.idsappstorebackend.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import pt.inesctec.idsappstorebackend.services.UserService;

@Component
@RequiredArgsConstructor
public class Scheduler {

    private final UserService userService;

    // Runs every 24 hours
    @Scheduled(fixedRate = 86400000)
    public void run() {
        //userService.deleteUnusedAccounts();
        //userService.deletePermanently();
    }
}
