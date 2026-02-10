# Design Pattern Observer

Ce projet démontre le **Design Pattern Observer** avec deux exemples en Java.

## Qu'est-ce que le Pattern Observer ?

Le pattern Observer est un **patron de conception comportemental** qui définit une dépendance un-à-plusieurs entre objets. Lorsqu'un objet (le Sujet) change d'état, tous ses dépendants (les Observateurs) sont automatiquement notifiés et mis à jour.

### Avantages
- **Découplage** : Le sujet ne connaît pas les détails des observateurs
- **Dynamique** : Les observateurs peuvent s'abonner/se désabonner à l'exécution
- **Broadcast** : Un changement notifie automatiquement tous les intéressés
- **Open/Closed** : Nouveaux observateurs sans modifier le sujet

### Inconvénients
- **Ordre de notification** : Non garanti entre observateurs
- **Mémoire** : Risque de fuites si les observateurs ne se désinscrivent pas
- **Cascade** : Une notification peut déclencher une chaîne de mises à jour

---

## Exemple 1 : Station Météo

Une station météorologique avec différents affichages qui réagissent aux changements de mesures.

### Structure
```
meteo/
├── Observer.java              # Interface observateur
├── Sujet.java                 # Interface sujet
├── StationMeteo.java          # Sujet concret
├── AffichageConditions.java   # Observateur (conditions actuelles)
├── AffichageStatistiques.java # Observateur (min/max/moyenne)
├── AffichagePrevisions.java   # Observateur (prévisions basées sur pression)
└── MeteoController.java       # API REST
```

### Diagramme
```
                    ┌─────────────────┐
                    │     Sujet       │
                    │   (interface)   │
                    ├─────────────────┤
                    │ +enregistrer()  │
                    │ +supprimer()    │
                    │ +notifier()     │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │  StationMeteo   │
                    ├─────────────────┤        ┌──────────────┐
                    │ -observateurs[] │───────▶│   Observer   │
                    │ -temperature    │        │ (interface)  │
                    │ -humidite       │        ├──────────────┤
                    │ -pression       │        │ +actualiser()│
                    ├─────────────────┤        └──────┬───────┘
                    │ +setMesures()   │               │
                    └─────────────────┘               │
                                            ┌─────────┼─────────┐
                                            │         │         │
                                            ▼         ▼         ▼
                                    ┌──────────┐┌──────────┐┌──────────┐
                                    │Conditions││Statistiq.││Prévisions│
                                    └──────────┘└──────────┘└──────────┘
```

### Utilisation
```java
// Créer le sujet (station météo)
StationMeteo stationMeteo = new StationMeteo();

// Créer les observateurs
AffichageConditions conditions = new AffichageConditions("Écran Principal");
AffichageStatistiques stats = new AffichageStatistiques("Stats");
AffichagePrevisions previsions = new AffichagePrevisions("Prévisions");

// Enregistrer les observateurs
stationMeteo.enregistrerObservateur(conditions);
stationMeteo.enregistrerObservateur(stats);
stationMeteo.enregistrerObservateur(previsions);

// Mettre à jour les mesures -> notification automatique
stationMeteo.setMesures(25.0f, 65.0f, 1013.25f);
// Tous les affichages sont automatiquement mis à jour!

// Supprimer un observateur
stationMeteo.supprimerObservateur(stats);
```

### Observateurs disponibles

| Observateur | Description | Données affichées |
|-------------|-------------|-------------------|
| **AffichageConditions** | Conditions actuelles | Température, Humidité |
| **AffichageStatistiques** | Statistiques | Min, Max, Moyenne, Nb mesures |
| **AffichagePrevisions** | Prévisions météo | Pression, Tendance, Prévision |

---

## Exemple 2 : Newsletter

Un système de newsletter où des abonnés reçoivent des notifications lors de la publication d'articles.

### Structure
```
newsletter/
├── Abonne.java              # Interface observateur
├── Article.java             # Données d'un article
├── Notification.java        # Notification envoyée
├── AbonneEmail.java         # Observateur concret
├── Newsletter.java          # Sujet concret
└── NewsletterController.java # API REST
```

### Diagramme
```
┌─────────────────────┐         ┌─────────────────┐
│     Newsletter      │         │     Abonne      │
│      (Sujet)        │         │   (Observer)    │
├─────────────────────┤         ├─────────────────┤
│ -abonnes: Map       │────────▶│ +recevoirNotif()│
│ -articles: List     │         │ +getEmail()     │
├─────────────────────┤         │ +getNom()       │
│ +inscrire()         │         └────────┬────────┘
│ +desinscrire()      │                  │
│ +publierArticle()   │                  ▼
└─────────────────────┘         ┌─────────────────┐
         │                      │   AbonneEmail   │
         │ publie               ├─────────────────┤
         ▼                      │ -categories     │
┌─────────────────────┐         │ -notifications  │
│      Article        │         ├─────────────────┤
├─────────────────────┤         │ +ajouterCat()   │
│ -titre              │         │ +supprimerCat() │
│ -contenu            │         └─────────────────┘
│ -auteur             │
│ -categorie          │
│ -datePublication    │
└─────────────────────┘
```

### Utilisation
```java
// Créer la newsletter (sujet)
Newsletter newsletter = new Newsletter("Tech Weekly");

// Créer des abonnés (observateurs)
AbonneEmail alice = new AbonneEmail("Alice", "alice@example.com");
AbonneEmail bob = new AbonneEmail("Bob", "bob@example.com", Set.of("tech", "science"));

// Inscrire les abonnés
newsletter.inscrire(alice);
newsletter.inscrire(bob);

// Publier un article -> notification automatique
newsletter.publierArticle("Nouveau Framework", "Contenu...", "Admin", "tech");
// Alice et Bob reçoivent la notification!

// Publier dans une autre catégorie
newsletter.publierArticle("Match de foot", "Contenu...", "Sport", "sport");
// Seule Alice reçoit (Bob n'est abonné qu'à tech/science)

// Consulter les notifications d'un abonné
List<Notification> notifs = alice.getNotifications();

// Désinscrire un abonné
newsletter.desinscrire("bob@example.com");
```

### Fonctionnalités

| Fonctionnalité | Description |
|----------------|-------------|
| **Filtrage par catégorie** | Les abonnés peuvent s'abonner à des catégories spécifiques |
| **Historique** | Chaque abonné garde un historique de ses notifications |
| **Gestion des abonnés** | Inscription/désinscription dynamique |

---

## Comparaison des deux exemples

| Aspect | Station Météo | Newsletter |
|--------|---------------|------------|
| **Type de notification** | Push de données (température, etc.) | Push d'objets (Article) |
| **Filtrage** | Non | Par catégorie |
| **Stockage** | Observateurs en liste | Abonnés en Map (par email) |
| **Historique** | Non (état courant) | Oui (notifications) |
| **Cas d'usage** | Capteurs, temps réel | Événements, messaging |

---

## API REST

### Météo Endpoints

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/meteo/mesures` | Mettre à jour les mesures |
| GET | `/api/meteo/mesures` | Récupérer les mesures actuelles |
| GET | `/api/meteo/affichages` | Tous les affichages |
| GET | `/api/meteo/affichages/conditions` | Affichage conditions |
| GET | `/api/meteo/affichages/statistiques` | Affichage statistiques |
| GET | `/api/meteo/affichages/previsions` | Affichage prévisions |
| GET | `/api/meteo/observateurs` | Liste des observateurs |
| POST | `/api/meteo/statistiques/reset` | Réinitialiser les stats |

### Newsletter Endpoints

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/newsletter/abonnes` | Inscrire un abonné |
| DELETE | `/api/newsletter/abonnes/{email}` | Désinscrire |
| GET | `/api/newsletter/abonnes` | Liste des abonnés |
| GET | `/api/newsletter/abonnes/{email}` | Détails d'un abonné |
| POST | `/api/newsletter/articles` | Publier un article |
| GET | `/api/newsletter/articles` | Liste des articles |
| GET | `/api/newsletter/abonnes/{email}/notifications` | Notifications d'un abonné |
| GET | `/api/newsletter/info` | Infos sur la newsletter |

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
# === MÉTÉO ===

# Mettre à jour les mesures
curl -X POST http://localhost:8080/api/meteo/mesures \
  -H "Content-Type: application/json" \
  -d '{"temperature": 22.5, "humidite": 65.0, "pression": 1015.0}'

# Voir tous les affichages
curl http://localhost:8080/api/meteo/affichages

# === NEWSLETTER ===

# Inscrire un abonné
curl -X POST http://localhost:8080/api/newsletter/abonnes \
  -H "Content-Type: application/json" \
  -d '{"nom": "Alice", "email": "alice@test.com", "categories": ["tech", "science"]}'

# Publier un article
curl -X POST http://localhost:8080/api/newsletter/articles \
  -H "Content-Type: application/json" \
  -d '{"titre": "Nouveau Framework", "contenu": "Description...", "auteur": "Admin", "categorie": "tech"}'

# Voir les notifications d'un abonné
curl http://localhost:8080/api/newsletter/abonnes/alice@test.com/notifications
```

---

## Variantes du pattern Observer

| Variante | Description | Utilisé ici |
|----------|-------------|-------------|
| **Push** | Le sujet envoie les données aux observateurs | Météo |
| **Pull** | Les observateurs récupèrent les données du sujet | - |
| **Event-based** | Utilisation d'événements typés | Newsletter (Article) |

---

## Technologies
- Java 21
- Spring Boot 3.4.0
- JUnit 5
