# Design Pattern Singleton

Ce projet démontre le **Design Pattern Singleton** avec deux exemples en Java.

## Qu'est-ce que le Pattern Singleton ?

Le pattern Singleton est un **patron de conception créationnel** qui garantit qu'une classe n'a qu'une seule instance et fournit un point d'accès global à cette instance. Il est utile lorsqu'un seul objet doit coordonner des actions à travers tout le système.

### Avantages
- **Instance unique** : Garantit une seule instance dans toute l'application
- **Accès global** : Point d'accès centralisé depuis n'importe où
- **Initialisation paresseuse** : L'instance n'est créée que si nécessaire
- **État partagé** : Permet de partager des données entre composants

### Inconvénients
- **Couplage** : Peut créer des dépendances cachées
- **Tests** : Peut rendre les tests unitaires plus difficiles
- **Concurrence** : Nécessite une attention particulière pour la thread-safety

---

## Exemple 1 : ConfigurationManager (Double-Checked Locking)

Gestionnaire de configuration centralisé utilisant le pattern double-checked locking pour la thread-safety.

### Structure
```
configuration/
├── ConfigurationManager.java     # Singleton
└── ConfigurationController.java  # API REST
```

### Implémentation
```java
public class ConfigurationManager {
    // Instance volatile pour la visibilité entre threads
    private static volatile ConfigurationManager instance;

    // Constructeur privé
    private ConfigurationManager() {
        // Initialisation...
    }

    // Double-checked locking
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
}
```

### Utilisation
```java
// Accéder au singleton
ConfigurationManager config = ConfigurationManager.getInstance();

// Lire une configuration
String appName = config.getConfiguration("app.name", "Default");

// Modifier une configuration
config.setConfiguration("database.host", "192.168.1.100");

// Vérifier l'existence
if (config.hasConfiguration("api.key")) {
    // ...
}

// Obtenir toutes les configurations
Map<String, String> allConfigs = config.getAllConfigurations();
```

### Diagramme
```
┌─────────────────────────────────────────┐
│         ConfigurationManager            │
├─────────────────────────────────────────┤
│ - instance: ConfigurationManager        │
│ - configurations: Map<String, String>   │
├─────────────────────────────────────────┤
│ - ConfigurationManager()                │
│ + getInstance(): ConfigurationManager   │
│ + getConfiguration(key): Optional       │
│ + setConfiguration(key, value): void    │
│ + removeConfiguration(key): boolean     │
│ + hasConfiguration(key): boolean        │
│ + getAllConfigurations(): Map           │
└─────────────────────────────────────────┘
```

---

## Exemple 2 : ApplicationLogger (Bill Pugh Singleton)

Système de logging utilisant le pattern Bill Pugh (classe interne statique) pour une initialisation thread-safe et paresseuse.

### Structure
```
logger/
├── LogLevel.java              # Enum des niveaux
├── LogEntry.java              # Entrée de log
├── ApplicationLogger.java     # Singleton
└── LoggerController.java      # API REST
```

### Implémentation
```java
public class ApplicationLogger {

    // Constructeur privé
    private ApplicationLogger() {
        // Initialisation...
    }

    // Classe interne statique (Bill Pugh pattern)
    private static class SingletonHelper {
        private static final ApplicationLogger INSTANCE = new ApplicationLogger();
    }

    // L'instance est créée uniquement au premier appel
    public static ApplicationLogger getInstance() {
        return SingletonHelper.INSTANCE;
    }
}
```

### Utilisation
```java
// Accéder au singleton
ApplicationLogger logger = ApplicationLogger.getInstance();

// Logger des messages
logger.debug("Message de debug", "MonService");
logger.info("Utilisateur connecté", "AuthService");
logger.warn("Mémoire faible", "SystemMonitor");
logger.error("Connexion échouée", "DatabaseService");
logger.fatal("Système arrêté", "Application");

// Configurer le niveau minimum
logger.setMinimumLevel(LogLevel.WARN);  // Ignore DEBUG et INFO

// Consulter l'historique
List<LogEntry> recentLogs = logger.getRecentLogs(10);

// Obtenir les statistiques
LogStatistics stats = logger.getStatistics();
System.out.println("Total logs: " + stats.getTotalCount());
System.out.println("Erreurs: " + stats.errorCount());
```

### Niveaux de log
| Niveau | Priorité | Description |
|--------|----------|-------------|
| DEBUG  | 0        | Informations détaillées pour le débogage |
| INFO   | 1        | Événements normaux du système |
| WARN   | 2        | Situations potentiellement problématiques |
| ERROR  | 3        | Erreurs qui n'empêchent pas l'exécution |
| FATAL  | 4        | Erreurs critiques nécessitant un arrêt |

### Diagramme
```
┌─────────────────────────────────────┐
│         ApplicationLogger           │
├─────────────────────────────────────┤
│ - minimumLevel: LogLevel            │
│ - logHistory: List<LogEntry>        │
│ - debugCount, infoCount, ...        │
├─────────────────────────────────────┤
│ - ApplicationLogger()               │
│ + getInstance(): ApplicationLogger  │
│ + log(level, message, source)       │
│ + debug/info/warn/error/fatal()     │
│ + setMinimumLevel(level)            │
│ + getLogHistory(): List<LogEntry>   │
│ + getRecentLogs(count): List        │
│ + getStatistics(): LogStatistics    │
│ + clearHistory()                    │
└─────────────────────────────────────┘
          ◇
          │ contient
          ▼
┌─────────────────────────────────────┐
│            LogEntry                 │
├─────────────────────────────────────┤
│ - timestamp: LocalDateTime          │
│ - level: LogLevel                   │
│ - message: String                   │
│ - source: String                    │
└─────────────────────────────────────┘
```

---

## Comparaison des implémentations

| Aspect | Double-Checked Locking | Bill Pugh (Holder) |
|--------|------------------------|---------------------|
| **Thread-safety** | Via synchronized + volatile | Via le ClassLoader |
| **Lazy loading** | Oui | Oui |
| **Performance** | Bon (après création) | Excellent |
| **Complexité** | Moyenne | Simple |
| **Reset possible** | Oui (pour tests) | Non (immutable) |

### Quand utiliser lequel ?

- **Double-Checked Locking** : Quand vous avez besoin de pouvoir réinitialiser le singleton (tests) ou de passer des paramètres à la création.
- **Bill Pugh** : Solution préférée dans la plupart des cas, plus simple et plus performante.

---

## API REST

### Configuration Endpoints

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/configuration` | Toutes les configurations |
| GET | `/api/configuration/{key}` | Une configuration |
| POST | `/api/configuration` | Ajouter/modifier |
| DELETE | `/api/configuration/{key}` | Supprimer |
| GET | `/api/configuration/info` | Info du singleton |

### Logger Endpoints

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/logger/log` | Logger un message |
| GET | `/api/logger/history` | Historique des logs |
| GET | `/api/logger/statistics` | Statistiques |
| GET | `/api/logger/level` | Niveau actuel |
| PUT | `/api/logger/level` | Changer le niveau |
| DELETE | `/api/logger/history` | Effacer l'historique |
| GET | `/api/logger/info` | Info du singleton |

---

## Exécution des tests

```bash
# Compiler et tester
mvn clean test

# Lancer l'application
mvn spring-boot:run
```

### Exemples de requêtes

```bash
# Récupérer toutes les configurations
curl http://localhost:8080/api/configuration

# Ajouter une configuration
curl -X POST http://localhost:8080/api/configuration \
  -H "Content-Type: application/json" \
  -d '{"key": "api.url", "value": "https://api.example.com"}'

# Logger un message
curl -X POST http://localhost:8080/api/logger/log \
  -H "Content-Type: application/json" \
  -d '{"level": "INFO", "message": "Test depuis curl", "source": "CLI"}'

# Voir les statistiques de log
curl http://localhost:8080/api/logger/statistics
```

---

## Technologies
- Java 21
- Spring Boot 3.4.0
- JUnit 5
