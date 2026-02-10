package com.example.singleton.logger;

/**
 * Énumération des niveaux de log disponibles.
 */
public enum LogLevel {
    DEBUG(0, "DEBUG"),
    INFO(1, "INFO"),
    WARN(2, "WARN"),
    ERROR(3, "ERROR"),
    FATAL(4, "FATAL");

    private final int priority;
    private final String label;

    LogLevel(int priority, String label) {
        this.priority = priority;
        this.label = label;
    }

    public int getPriority() {
        return priority;
    }

    public String getLabel() {
        return label;
    }

    /**
     * Vérifie si ce niveau est loggable par rapport au niveau minimum.
     */
    public boolean isLoggable(LogLevel minimumLevel) {
        return this.priority >= minimumLevel.priority;
    }
}
