package com.example.singleton.logger;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controller REST pour démontrer l'utilisation du Singleton ApplicationLogger.
 */
@RestController
@RequestMapping("/api/logger")
public class LoggerController {

    /**
     * Log un nouveau message.
     */
    @PostMapping("/log")
    public ResponseEntity<Map<String, String>> logMessage(@RequestBody Map<String, String> request) {
        String level = request.getOrDefault("level", "INFO").toUpperCase();
        String message = request.get("message");
        String source = request.getOrDefault("source", "API");

        if (message == null || message.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Message requis"));
        }

        ApplicationLogger logger = ApplicationLogger.getInstance();
        LogLevel logLevel;

        try {
            logLevel = LogLevel.valueOf(level);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Niveau invalide: " + level));
        }

        logger.log(logLevel, message, source);

        return ResponseEntity.ok(Map.of(
                "status", "logged",
                "level", level,
                "message", message
        ));
    }

    /**
     * Récupère l'historique des logs.
     */
    @GetMapping("/history")
    public ResponseEntity<List<String>> getLogHistory(
            @RequestParam(defaultValue = "50") int limit) {
        ApplicationLogger logger = ApplicationLogger.getInstance();
        List<String> logs = logger.getRecentLogs(limit)
                .stream()
                .map(LogEntry::toString)
                .toList();
        return ResponseEntity.ok(logs);
    }

    /**
     * Récupère les statistiques de logging.
     */
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        ApplicationLogger logger = ApplicationLogger.getInstance();
        ApplicationLogger.LogStatistics stats = logger.getStatistics();

        return ResponseEntity.ok(Map.of(
                "debug", stats.debugCount(),
                "info", stats.infoCount(),
                "warn", stats.warnCount(),
                "error", stats.errorCount(),
                "fatal", stats.fatalCount(),
                "total", stats.getTotalCount()
        ));
    }

    /**
     * Définit le niveau de log minimum.
     */
    @PutMapping("/level")
    public ResponseEntity<Map<String, String>> setLogLevel(@RequestBody Map<String, String> request) {
        String level = request.get("level");

        if (level == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Niveau requis"));
        }

        try {
            LogLevel logLevel = LogLevel.valueOf(level.toUpperCase());
            ApplicationLogger logger = ApplicationLogger.getInstance();
            logger.setMinimumLevel(logLevel);

            return ResponseEntity.ok(Map.of(
                    "message", "Niveau de log mis à jour",
                    "level", logLevel.getLabel()
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Niveau invalide: " + level));
        }
    }

    /**
     * Récupère le niveau de log actuel.
     */
    @GetMapping("/level")
    public ResponseEntity<Map<String, String>> getLogLevel() {
        ApplicationLogger logger = ApplicationLogger.getInstance();
        return ResponseEntity.ok(Map.of("level", logger.getMinimumLevel().getLabel()));
    }

    /**
     * Efface l'historique des logs.
     */
    @DeleteMapping("/history")
    public ResponseEntity<Map<String, String>> clearHistory() {
        ApplicationLogger logger = ApplicationLogger.getInstance();
        logger.clearHistory();
        return ResponseEntity.ok(Map.of("message", "Historique effacé"));
    }

    /**
     * Affiche les informations du singleton.
     */
    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> getSingletonInfo() {
        ApplicationLogger logger = ApplicationLogger.getInstance();
        return ResponseEntity.ok(Map.of(
                "instanceHashCode", System.identityHashCode(logger),
                "toString", logger.toString(),
                "minimumLevel", logger.getMinimumLevel().getLabel()
        ));
    }
}
