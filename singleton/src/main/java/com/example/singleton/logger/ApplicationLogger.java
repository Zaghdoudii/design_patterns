package com.example.singleton.logger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Singleton pour le système de logging de l'application.
 *
 * Cette classe utilise le pattern Singleton avec initialisation eager (Bill Pugh Singleton)
 * via une classe interne statique pour garantir thread-safety et lazy loading.
 *
 * Cas d'utilisation:
 * - Logger des événements depuis n'importe quelle partie de l'application
 * - Centraliser tous les logs en un seul point
 * - Configurer le niveau de log global
 */
public class ApplicationLogger {

    // Niveau de log minimum
    private LogLevel minimumLevel;

    // Historique des logs (limité)
    private final List<LogEntry> logHistory;
    private static final int MAX_HISTORY_SIZE = 1000;

    // Compteurs par niveau
    private int debugCount;
    private int infoCount;
    private int warnCount;
    private int errorCount;
    private int fatalCount;

    // Constructeur privé
    private ApplicationLogger() {
        this.minimumLevel = LogLevel.DEBUG;
        this.logHistory = Collections.synchronizedList(new ArrayList<>());
        this.debugCount = 0;
        this.infoCount = 0;
        this.warnCount = 0;
        this.errorCount = 0;
        this.fatalCount = 0;
    }

    /**
     * Classe interne statique pour le pattern Bill Pugh Singleton.
     * L'instance n'est créée que lors du premier appel à getInstance().
     */
    private static class SingletonHelper {
        private static final ApplicationLogger INSTANCE = new ApplicationLogger();
    }

    /**
     * Retourne l'instance unique du Logger.
     *
     * @return l'instance unique du ApplicationLogger
     */
    public static ApplicationLogger getInstance() {
        return SingletonHelper.INSTANCE;
    }

    /**
     * Log un message avec le niveau spécifié.
     */
    public synchronized void log(LogLevel level, String message, String source) {
        if (!level.isLoggable(minimumLevel)) {
            return;
        }

        LogEntry entry = new LogEntry(level, message, source);
        addToHistory(entry);
        incrementCounter(level);

        // Affiche dans la console
        System.out.println(entry);
    }

    /**
     * Log un message DEBUG.
     */
    public void debug(String message, String source) {
        log(LogLevel.DEBUG, message, source);
    }

    /**
     * Log un message INFO.
     */
    public void info(String message, String source) {
        log(LogLevel.INFO, message, source);
    }

    /**
     * Log un message WARN.
     */
    public void warn(String message, String source) {
        log(LogLevel.WARN, message, source);
    }

    /**
     * Log un message ERROR.
     */
    public void error(String message, String source) {
        log(LogLevel.ERROR, message, source);
    }

    /**
     * Log un message FATAL.
     */
    public void fatal(String message, String source) {
        log(LogLevel.FATAL, message, source);
    }

    /**
     * Définit le niveau de log minimum.
     */
    public void setMinimumLevel(LogLevel level) {
        this.minimumLevel = level;
    }

    /**
     * Retourne le niveau de log minimum actuel.
     */
    public LogLevel getMinimumLevel() {
        return minimumLevel;
    }

    /**
     * Retourne l'historique des logs (copie défensive).
     */
    public List<LogEntry> getLogHistory() {
        synchronized (logHistory) {
            return new ArrayList<>(logHistory);
        }
    }

    /**
     * Retourne les dernières entrées de log.
     */
    public List<LogEntry> getRecentLogs(int count) {
        synchronized (logHistory) {
            int size = logHistory.size();
            int fromIndex = Math.max(0, size - count);
            return new ArrayList<>(logHistory.subList(fromIndex, size));
        }
    }

    /**
     * Efface l'historique des logs.
     */
    public synchronized void clearHistory() {
        logHistory.clear();
        debugCount = 0;
        infoCount = 0;
        warnCount = 0;
        errorCount = 0;
        fatalCount = 0;
    }

    /**
     * Retourne les statistiques de logging.
     */
    public LogStatistics getStatistics() {
        return new LogStatistics(debugCount, infoCount, warnCount, errorCount, fatalCount);
    }

    private void addToHistory(LogEntry entry) {
        if (logHistory.size() >= MAX_HISTORY_SIZE) {
            logHistory.remove(0);
        }
        logHistory.add(entry);
    }

    private void incrementCounter(LogLevel level) {
        switch (level) {
            case DEBUG -> debugCount++;
            case INFO -> infoCount++;
            case WARN -> warnCount++;
            case ERROR -> errorCount++;
            case FATAL -> fatalCount++;
        }
    }

    @Override
    public String toString() {
        return "ApplicationLogger{" +
                "minimumLevel=" + minimumLevel +
                ", historySize=" + logHistory.size() +
                ", totalLogs=" + (debugCount + infoCount + warnCount + errorCount + fatalCount) +
                '}';
    }

    /**
     * Classe interne pour les statistiques.
     */
    public record LogStatistics(int debugCount, int infoCount, int warnCount, int errorCount, int fatalCount) {
        public int getTotalCount() {
            return debugCount + infoCount + warnCount + errorCount + fatalCount;
        }
    }
}
