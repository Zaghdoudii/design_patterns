package com.example.singleton.configuration;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller REST pour démontrer l'utilisation du Singleton ConfigurationManager.
 */
@RestController
@RequestMapping("/api/configuration")
public class ConfigurationController {

    /**
     * Récupère toutes les configurations.
     */
    @GetMapping
    public ResponseEntity<Map<String, String>> getAllConfigurations() {
        ConfigurationManager config = ConfigurationManager.getInstance();
        return ResponseEntity.ok(config.getAllConfigurations());
    }

    /**
     * Récupère une configuration spécifique.
     */
    @GetMapping("/{key}")
    public ResponseEntity<Map<String, String>> getConfiguration(@PathVariable String key) {
        ConfigurationManager config = ConfigurationManager.getInstance();
        return config.getConfiguration(key)
                .map(value -> ResponseEntity.ok(Map.of("key", key, "value", value)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Définit une configuration.
     */
    @PostMapping
    public ResponseEntity<Map<String, String>> setConfiguration(@RequestBody Map<String, String> request) {
        String key = request.get("key");
        String value = request.get("value");

        if (key == null || value == null) {
            return ResponseEntity.badRequest().build();
        }

        ConfigurationManager config = ConfigurationManager.getInstance();
        config.setConfiguration(key, value);

        return ResponseEntity.ok(Map.of(
                "message", "Configuration mise à jour",
                "key", key,
                "value", value
        ));
    }

    /**
     * Supprime une configuration.
     */
    @DeleteMapping("/{key}")
    public ResponseEntity<Map<String, String>> removeConfiguration(@PathVariable String key) {
        ConfigurationManager config = ConfigurationManager.getInstance();
        boolean removed = config.removeConfiguration(key);

        if (removed) {
            return ResponseEntity.ok(Map.of("message", "Configuration supprimée", "key", key));
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Affiche les informations du singleton.
     */
    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> getSingletonInfo() {
        ConfigurationManager config = ConfigurationManager.getInstance();
        return ResponseEntity.ok(Map.of(
                "instanceHashCode", System.identityHashCode(config),
                "toString", config.toString(),
                "totalConfigurations", config.getAllConfigurations().size()
        ));
    }
}
