# Design Pattern Adapter

Ce projet démontre le **Design Pattern Adapter** avec deux exemples simples en Java.

## Qu'est-ce que le Pattern Adapter ?

Le pattern Adapter est un **patron de conception structurel** qui permet à des interfaces incompatibles de travailler ensemble. Il agit comme un traducteur entre deux interfaces différentes.

### Analogie
Comme un adaptateur de prise électrique qui permet de brancher un appareil européen sur une prise américaine.

### Avantages
- **Compatibilité** : Fait fonctionner ensemble des classes incompatibles
- **Réutilisation** : Permet d'utiliser des classes existantes sans les modifier
- **Séparation** : Isole le code de conversion dans une classe dédiée

---

## Exemple 1 : Adaptateur de prises électriques

### Structure
```
prise/
├── PriseEuropeenne.java   # Interface cible (220V)
├── PriseAmericaine.java   # Classe à adapter (110V)
├── AdaptateurPrise.java   # L'adaptateur
└── AppareilEuropeen.java  # Le client
```

### Utilisation
```java
// Prise américaine (incompatible directement)
PriseAmericaine priseUS = new PriseAmericaine();

// Créer un adaptateur
PriseEuropeenne adaptateur = new AdaptateurPrise(priseUS);

// L'appareil européen peut maintenant utiliser la prise US
AppareilEuropeen laptop = new AppareilEuropeen("Laptop");
laptop.brancher(adaptateur);
// "Laptop fonctionne avec: Conversion: Courant 110V... -> Courant 220V adapté"
```

### Diagramme
```
┌─────────────────┐      ┌──────────────────┐
│ AppareilEuropeen│─────▶│ PriseEuropeenne  │
│    (Client)     │      │   (Interface)    │
└─────────────────┘      └──────────────────┘
                                  △
                                  │ implémente
                         ┌────────────────┐
                         │ AdaptateurPrise│
                         │   (Adapter)    │
                         └────────────────┘
                                  │
                                  │ utilise
                                  ▼
                         ┌────────────────┐
                         │ PriseAmericaine│
                         │   (Adaptee)    │
                         └────────────────┘
```

---

## Exemple 2 : Adaptateur de lecteurs média

### Structure
```
media/
├── LecteurAudio.java     # Interface cible
├── LecteurMp3.java       # Implémentation native
├── LecteurVlc.java       # Classe à adapter
├── LecteurMp4.java       # Classe à adapter
└── AdaptateurMedia.java  # L'adaptateur
```

### Utilisation
```java
// Lecteur MP3 natif (compatible directement)
LecteurAudio mp3 = new LecteurMp3();
mp3.jouer("chanson.mp3");  // "Lecture MP3: chanson.mp3"

// Lecteur VLC via adaptateur
LecteurAudio vlc = new AdaptateurMedia("vlc");
vlc.jouer("video.vlc");    // "VLC lit le fichier: video.vlc"

// Lecteur MP4 via adaptateur
LecteurAudio mp4 = new AdaptateurMedia("mp4");
mp4.jouer("film.mp4");     // "Lecture video MP4: film.mp4"
```

### Diagramme
```
      ┌──────────────┐
      │ LecteurAudio │ (Interface cible)
      └──────────────┘
             △
             │
    ┌────────┴────────┐
    │                 │
┌──────────┐  ┌───────────────┐
│LecteurMp3│  │AdaptateurMedia│
│ (natif)  │  │   (Adapter)   │
└──────────┘  └───────────────┘
                     │
           ┌─────────┴─────────┐
           │                   │
      ┌──────────┐       ┌──────────┐
      │LecteurVlc│       │LecteurMp4│
      │(Adaptee) │       │(Adaptee) │
      └──────────┘       └──────────┘
```

---

## Vocabulaire du Pattern

| Terme | Description | Exemple 1 | Exemple 2 |
|-------|-------------|-----------|-----------|
| **Target** | Interface attendue par le client | PriseEuropeenne | LecteurAudio |
| **Adaptee** | Classe existante à adapter | PriseAmericaine | LecteurVlc/Mp4 |
| **Adapter** | Convertit l'interface Adaptee vers Target | AdaptateurPrise | AdaptateurMedia |
| **Client** | Utilise l'interface Target | AppareilEuropeen | Code appelant |

---

## Exécution des tests

```bash
# Compiler et tester
mvn clean test

# Lancer l'application
mvn spring-boot:run
```

---

## Technologies
- Java 21
- Spring Boot 3.4.0
- JUnit 5
