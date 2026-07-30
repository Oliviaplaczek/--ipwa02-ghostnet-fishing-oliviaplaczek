package de.ghostnet.fishing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Einstiegspunkt der Anwendung.
 * {@code @SpringBootApplication} aktiviert Auto-Configuration, Component-Scanning
 * (Controller, Services, Repositories, Beans) und die eingebettete Konfiguration.
 */
@SpringBootApplication
public class GhostnetFishingApplication {

    public static void main(String[] args) {
        SpringApplication.run(GhostnetFishingApplication.class, args);
    }
}
