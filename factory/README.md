# Design Pattern Factory

Ce projet démontre le **Design Pattern Factory** avec deux exemples simples en Java.

## Qu'est-ce que le Pattern Factory ?

Le pattern Factory est un **patron de conception créationnel** qui fournit une interface pour créer des objets sans exposer la logique de création au client. Le client utilise la factory pour obtenir des instances sans connaître les classes concrètes.

### Avantages
- **Découplage** : Le client ne dépend pas des classes concrètes
- **Extensibilité** : Facile d'ajouter de nouveaux types sans modifier le code existant
- **Centralisation** : La logique de création est centralisée

---

## Exemple 1 : Simple Factory (Formes géométriques)

### Structure
```
forme/
├── Forme.java           # Interface
├── Cercle.java          # Implémentation
├── Rectangle.java       # Implémentation
├── Triangle.java        # Implémentation
└── FormeFactory.java    # Factory
```

### Utilisation
```java
// Créer un cercle de rayon 5
Forme cercle = FormeFactory.creerForme("cercle", 5.0);
System.out.println(cercle.dessiner());        // "Dessin d'un cercle de rayon 5.0"
System.out.println(cercle.calculerSurface()); // 78.54...

// Créer un rectangle 4x3
Forme rectangle = FormeFactory.creerForme("rectangle", 4.0, 3.0);
System.out.println(rectangle.calculerSurface()); // 12.0
```

### Diagramme
```
       ┌─────────────┐
       │   Forme     │ (interface)
       └─────────────┘
              △
              │
    ┌─────────┼─────────┐
    │         │         │
┌───────┐ ┌───────┐ ┌───────┐
│Cercle │ │Rect.  │ │Triang.│
└───────┘ └───────┘ └───────┘
              △
              │ crée
       ┌─────────────┐
       │FormeFactory │
       └─────────────┘
```

---

## Exemple 2 : Factory Method (Véhicules)

### Structure
```
vehicule/
├── Vehicule.java        # Interface produit
├── Voiture.java         # Produit concret
├── Moto.java            # Produit concret
├── Velo.java            # Produit concret
├── VehiculeFactory.java # Factory abstraite
├── VoitureFactory.java  # Factory concrète
├── MotoFactory.java     # Factory concrète
└── VeloFactory.java     # Factory concrète
```

### Utilisation
```java
// Utiliser la factory de voitures
VehiculeFactory factory = new VoitureFactory();
Vehicule voiture = factory.creerVehicule();
System.out.println(voiture.demarrer());     // "La voiture démarre..."
System.out.println(voiture.getNombreRoues()); // 4

// Utiliser la méthode template
String resultat = factory.preparerVehicule();
// "La voiture démarre avec un moteur à 4 cylindres (Roues: 4)"
```

### Diagramme
```
┌──────────────────┐         ┌─────────────┐
│ VehiculeFactory  │ ──────▶ │  Vehicule   │
│    (abstract)    │  crée   │ (interface) │
└──────────────────┘         └─────────────┘
         △                          △
         │                          │
    ┌────┼────┐               ┌─────┼─────┐
    │    │    │               │     │     │
┌───────┐│┌───────┐      ┌───────┐ │ ┌───────┐
│Voiture│││Moto   │      │Voiture│ │ │Moto   │
│Factory│││Factory│      │       │ │ │       │
└───────┘│└───────┘      └───────┘ │ └───────┘
    ┌────┘                    ┌────┘
┌───────┐                ┌───────┐
│Velo   │                │Velo   │
│Factory│                │       │
└───────┘                └───────┘
```

---

## Différence entre Simple Factory et Factory Method

| Simple Factory | Factory Method |
|---------------|----------------|
| Une seule classe factory avec méthode statique | Hiérarchie de classes factory |
| Logique de création dans un switch/if | Chaque factory crée un type spécifique |
| Moins flexible | Plus extensible (Open/Closed Principle) |
| Plus simple à implémenter | Meilleur pour les systèmes complexes |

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
