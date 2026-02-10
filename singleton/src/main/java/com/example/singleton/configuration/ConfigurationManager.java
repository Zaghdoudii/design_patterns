package com.example.singleton.configuration;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Singleton pour la gestion centralisée de la configuration.
 *
 * Cette classe utilise le pattern Singleton thread-safe avec double-checked locking
 * pour garantir une unique instance partagée dans toute l'application.
 *
 * Cas d'utilisation:
 * - Stocker les paramètres de configuration de l'application
 * - Accéder aux configurations depuis n'importe quelle partie du code
 * - Modifier les configurations de manière centralisée
 */
public class ConfigurationManager {

    // Instance volatile pour garantir la visibilité entre threads
    private static volatile ConfigurationManager instance;

    // Map pour stocker les configurations
    private final Map<String, String> configurations;

    // Constructeur privé pour empêcher l'instanciation externe
    private ConfigurationManager() {
        this.configurations = new HashMap<>();
        loadDefaultConfigurations();
    }

    /**
     * Retourne l'instance unique du ConfigurationManager.
     * Utilise le double-checked locking pour la thread-safety.
     *
     * @return l'instance unique du ConfigurationManager
     */
    public static ConfigurationManager getInstance() {
        if (instance == null) {
            synchronized (ConfigurationManager.class) {
                if (instance == null) {
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }

    /**
     * Charge les configurations par défaut.
     */
    private void loadDefaultConfigurations() {
        configurations.put("app.name", "Singleton Demo Application");
        configurations.put("app.version", "1.0.0");
        configurations.put("app.environment", "development");
        configurations.put("database.host", "localhost");
        configurations.put("database.port", "5432");
        configurations.put("database.name", "singleton_db");
    }

    /**
     * Récupère une valeur de configuration.
     *
     * @param key la clé de configuration
     * @return la valeur associée à la clé, ou empty si non trouvée
     */
    public Optional<String> getConfiguration(String key) {
        return Optional.ofNullable(configurations.get(key));
    }

    /**
     * Récupère une valeur de configuration avec une valeur par défaut.
     *
     * @param key la clé de configuration
     * @param defaultValue la valeur par défaut si la clé n'existe pas
     * @return la valeur associée à la clé, ou la valeur par défaut
     */
    public String getConfiguration(String key, String defaultValue) {
        return configurations.getOrDefault(key, defaultValue);
    }

    /**
     * Définit une valeur de configuration.
     *
     * @param key la clé de configuration
     * @param value la valeur à associer
     */
    public void setConfiguration(String key, String value) {
        configurations.put(key, value);
    }

    /**
     * Supprime une configuration.
     *
     * @param key la clé de configuration à supprimer
     * @return true si la configuration existait et a été supprimée
     */
    public boolean removeConfiguration(String key) {
        return configurations.remove(key) != null;
    }

    /**
     * Vérifie si une configuration existe.
     *
     * @param key la clé à vérifier
     * @return true si la configuration existe
     */
    public boolean hasConfiguration(String key) {
        return configurations.containsKey(key);
    }

    /**
     * Retourne toutes les configurations (copie défensive).
     *
     * @return une copie de toutes les configurations
     */
    public Map<String, String> getAllConfigurations() {
        return new HashMap<>(configurations);
    }

    /**
     * Réinitialise le singleton (pour les tests uniquement).
     */
    public static synchronized void resetInstance() {
        instance = null;
    }

    @Override
    public String toString() {
        return "ConfigurationManager{" +
                "configurationsCount=" + configurations.size() +
                ", appName='" + getConfiguration("app.name", "N/A") + '\'' +
                '}';
    }
}
