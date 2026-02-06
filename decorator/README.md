# Design Pattern Decorator

## Table des matières

1. [Introduction](#introduction)
2. [Définition](#définition)
3. [Structure du Pattern](#structure-du-pattern)
4. [Quand utiliser le Decorator ?](#quand-utiliser-le-decorator-)
5. [Avantages et Inconvénients](#avantages-et-inconvénients)
6. [Exemples de ce projet](#exemples-de-ce-projet)
7. [Comment exécuter le projet](#comment-exécuter-le-projet)
8. [API Reference](#api-reference)

---

## Introduction

Le **Decorator** est un **design pattern structurel** qui permet d'ajouter dynamiquement de nouveaux comportements à des objets en les plaçant dans des objets "enveloppeurs" (wrappers) spéciaux.

Ce projet Spring Boot contient **deux exemples concrets** du pattern Decorator :
1. **Coffee Shop** : Système de commande de café avec des ingrédients personnalisables
2. **Notification Service** : Système de notification multi-canal

---

## Définition

> Le pattern Decorator attache des responsabilités supplémentaires à un objet de manière dynamique. Les décorateurs offrent une alternative flexible à l'héritage pour étendre les fonctionnalités.
>
> — *Gang of Four (GoF)*

### Le problème que résout le Decorator

Imaginons que vous avez une classe `Message` et vous voulez y ajouter des fonctionnalités :
- Compression
- Chiffrement
- Logging

**Sans le pattern Decorator**, vous auriez besoin de créer :
```
Message
├── CompressedMessage
├── EncryptedMessage
├── LoggedMessage
├── CompressedAndEncryptedMessage
├── CompressedAndLoggedMessage
├── EncryptedAndLoggedMessage
└── CompressedAndEncryptedAndLoggedMessage
```

Avec **n** fonctionnalités, vous auriez **2^n** combinaisons possibles !

**Avec le pattern Decorator**, vous pouvez composer les comportements :
```java
Message message = new LoggingDecorator(
    new EncryptionDecorator(
        new CompressionDecorator(
            new SimpleMessage("Hello")
        )
    )
);
```

---

## Structure du Pattern

```
┌─────────────────────────────────────────────────────────────────┐
│                         «interface»                              │
│                          Component                               │
│                                                                  │
│                     + operation(): void                          │
└─────────────────────────────────────────────────────────────────┘
                              ▲
                              │
          ┌───────────────────┴───────────────────┐
          │                                       │
┌─────────┴─────────┐                 ┌──────────┴──────────┐
│ ConcreteComponent │                 │     Decorator       │
│                   │                 │                     │
│ + operation()     │                 │ - component         │
└───────────────────┘                 │ + operation()       │
                                      └──────────┬──────────┘
                                                 │
                                      ┌──────────┴──────────┐
                                      │ ConcreteDecorator   │
                                      │                     │
                                      │ + operation()       │
                                      │ + addedBehavior()   │
                                      └─────────────────────┘
```

### Participants

| Participant | Rôle | Dans nos exemples |
|-------------|------|-------------------|
| **Component** | Interface commune | `Beverage`, `Notifier` |
| **ConcreteComponent** | Objet de base | `Espresso`, `EmailNotifier` |
| **Decorator** | Classe abstraite qui enveloppe | `BeverageDecorator`, `NotifierDecorator` |
| **ConcreteDecorator** | Ajoute des comportements | `MilkDecorator`, `SmsNotifierDecorator` |

---

## Quand utiliser le Decorator ?

### ✅ Utilisez le Decorator quand :

1. **Vous devez ajouter des responsabilités à des objets individuels** de manière dynamique et transparente, sans affecter d'autres objets.

2. **L'extension par héritage n'est pas pratique** ou impossible (classes finales, explosion combinatoire).

3. **Vous voulez ajouter/retirer des comportements à l'exécution**.

4. **Les fonctionnalités peuvent être combinées** de nombreuses façons différentes.

### ❌ N'utilisez PAS le Decorator quand :

1. **Vous n'avez qu'une seule variante** à ajouter → utilisez l'héritage simple.

2. **L'ordre des décorateurs n'a pas d'importance** et vous avez peu de combinaisons → envisagez un Builder.

3. **Vous devez modifier l'interface du composant** → le Decorator préserve l'interface.

---

## Avantages et Inconvénients

### ✅ Avantages

| Avantage | Explication |
|----------|-------------|
| **Principe de responsabilité unique** | Chaque décorateur a une seule responsabilité |
| **Principe Open/Closed** | On étend sans modifier le code existant |
| **Composition flexible** | On combine les comportements comme on veut |
| **Alternative à l'héritage** | Évite l'explosion des sous-classes |
| **Ajout/suppression à l'exécution** | Comportements dynamiques |

### ❌ Inconvénients

| Inconvénient | Explication |
|--------------|-------------|
| **Beaucoup de petits objets** | Peut rendre le code difficile à déboguer |
| **Ordre des décorateurs** | L'ordre peut affecter le comportement |
| **Configuration complexe** | Le code d'instanciation peut être verbeux |
| **Difficile de retirer un décorateur** | Une fois empilé, difficile à retirer au milieu |

---

## Exemples de ce projet

### Architecture du projet

Le projet suit une architecture en couches classique :

```
src/main/java/com/example/decorator/
│
├── model/                          # 📦 COUCHE MODÈLE (Pattern Decorator)
│   │
│   ├── coffee/                     # Exemple 1 : Coffee Shop
│   │   ├── Beverage.java           # Interface Component
│   │   ├── Espresso.java           # ConcreteComponent
│   │   ├── Latte.java              # ConcreteComponent
│   │   ├── BeverageDecorator.java  # Decorator abstrait
│   │   ├── MilkDecorator.java      # ConcreteDecorator
│   │   ├── SugarDecorator.java     # ConcreteDecorator
│   │   ├── WhippedCreamDecorator.java
│   │   └── CaramelDecorator.java
│   │
│   └── notification/               # Exemple 2 : Notifications
│       ├── Notifier.java           # Interface Component
│       ├── EmailNotifier.java      # ConcreteComponent
│       ├── NotifierDecorator.java  # Decorator abstrait
│       ├── SmsNotifierDecorator.java
│       ├── SlackNotifierDecorator.java
│       └── PushNotifierDecorator.java
│
├── dto/                            # 📤 DATA TRANSFER OBJECTS
│   ├── BeverageOrderRequest.java
│   ├── BeverageOrderResponse.java
│   ├── MenuResponse.java
│   ├── NotificationRequest.java
│   ├── NotificationResponse.java
│   └── ChannelsResponse.java
│
├── service/                        # ⚙️ COUCHE SERVICE (Logique métier)
│   ├── CoffeeShopService.java
│   └── NotificationService.java
│
├── controller/                     # 🌐 COUCHE CONTRÔLEUR (API REST)
│   ├── CoffeeController.java
│   └── NotificationController.java
│
└── DecoratorApplication.java       # 🚀 Point d'entrée
```

---

### Exemple 1 : Coffee Shop (Système de commande de café)

**Comment ça fonctionne :**

```java
// Un simple espresso
Beverage coffee = new Espresso();
// Description: "Espresso", Coût: 1.99€, Calories: 5

// Ajoutons du lait
coffee = new MilkDecorator(coffee);
// Description: "Espresso + Lait", Coût: 2.49€, Calories: 65

// Ajoutons du sucre
coffee = new SugarDecorator(coffee);
// Description: "Espresso + Lait + Sucre", Coût: 2.69€, Calories: 95

// Ajoutons de la chantilly
coffee = new WhippedCreamDecorator(coffee);
// Description: "Espresso + Lait + Sucre + Chantilly", Coût: 3.39€, Calories: 195
```

### Exemple 2 : Notification Service (Système de notification multi-canal)

**Comment ça fonctionne :**

```java
// Notification email uniquement
Notifier notifier = new EmailNotifier();
// Canaux: "Email"

// Ajoutons SMS pour les alertes
notifier = new SmsNotifierDecorator(notifier);
// Canaux: "Email, SMS"

// Ajoutons Slack pour l'équipe
notifier = new SlackNotifierDecorator(notifier, "#alerts");
// Canaux: "Email, SMS, Slack"

// Envoi sur tous les canaux
notifier.send("Alerte critique !");
// [EMAIL] Envoi à destinataire@example.com : "Alerte critique !"
// [SMS] Envoi au +33 6 12 34 56 78 : "Alerte critique !"
// [SLACK] Envoi sur #alerts : "Alerte critique !"
```

---

## Comment exécuter le projet

### Prérequis

- Java 21 ou supérieur
- Maven 3.8+

### Lancement

```bash
cd decorator
mvn spring-boot:run
```

L'application démarre sur `http://localhost:8080`

### Tester les APIs

```bash
# Exemples de cafés
curl http://localhost:8080/api/coffee/examples

# Commander un café personnalisé
curl -X POST http://localhost:8080/api/coffee/order \
  -H "Content-Type: application/json" \
  -d '{"baseType":"espresso","addMilk":true,"addSugar":true,"addWhipped":false,"addCaramel":true}'

# Exemples de notifications
curl http://localhost:8080/api/notifications/examples

# Envoyer une notification multi-canal
curl -X POST http://localhost:8080/api/notifications/send \
  -H "Content-Type: application/json" \
  -d '{"message":"Test notification","useSms":true,"useSlack":true,"usePush":false}'
```

---

## API Reference

### Coffee Shop API

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/coffee/examples` | Exemples de commandes |
| GET | `/api/coffee/menu` | Menu avec prix |
| POST | `/api/coffee/order` | Commander une boisson |

### Notification API

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/notifications/examples` | Exemples de notifications |
| GET | `/api/notifications/channels` | Canaux disponibles |
| POST | `/api/notifications/send` | Envoyer une notification |
| POST | `/api/notifications/send-advanced` | Notification avec paramètres avancés |

---

## Comparaison avec d'autres patterns

| Pattern | Usage | Différence avec Decorator |
|---------|-------|---------------------------|
| **Adapter** | Convertir une interface | Decorator préserve l'interface |
| **Composite** | Arbre d'objets | Decorator = chaîne linéaire |
| **Strategy** | Changer l'algorithme | Strategy remplace, Decorator ajoute |
| **Proxy** | Contrôler l'accès | Proxy a la même interface, mais but différent |

---

## Exemples du monde réel

- **Java I/O Streams** : `BufferedInputStream`, `DataInputStream`, etc.
- **Middleware HTTP** : Express.js, Spring WebFilter
- **Décorateurs Python** : `@staticmethod`, `@classmethod`, `@property`
- **React Higher-Order Components** : `withRouter()`, `connect()`

---

## Ressources

- [Design Patterns: Elements of Reusable Object-Oriented Software](https://www.amazon.com/Design-Patterns-Elements-Reusable-Object-Oriented/dp/0201633612) - GoF
- [Refactoring Guru - Decorator](https://refactoring.guru/design-patterns/decorator)
- [Head First Design Patterns](https://www.amazon.com/Head-First-Design-Patterns-Brain-Friendly/dp/0596007124)
