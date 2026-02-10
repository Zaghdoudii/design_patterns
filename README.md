# Design Patterns

Les **Design Patterns** (patrons de conception) sont des solutions réutilisables à des problèmes courants en développement logiciel. Ils représentent les meilleures pratiques développées par des programmeurs expérimentés et permettent de créer un code plus maintenable, flexible et compréhensible.

---

## Patterns disponibles

| Pattern | Type | Description |
|---------|------|-------------|
| [Decorator](./decorator/) | Structurel | Ajoute dynamiquement des responsabilités à un objet sans modifier sa classe |
| [Factory](./factory/) | Créationnel | Crée des objets sans exposer la logique de création au client |
| [Singleton](./singleton/) | Créationnel | Garantit qu'une classe n'a qu'une seule instance avec un point d'accès global |
| [Adapter](./adapter/) | Structurel | Permet à des interfaces incompatibles de travailler ensemble |
| [Strategy](./strategy/) | Comportemental | Définit une famille d'algorithmes interchangeables à l'exécution |
| [Observer](./observer/) | Comportemental | Notifie automatiquement les objets dépendants lors d'un changement d'état |

---

## Catégories de Design Patterns

### Patterns Créationnels
Gèrent la création d'objets.
- **Factory** ✅
- Abstract Factory
- **Singleton** ✅
- Builder
- Prototype

### Patterns Structurels
Organisent les classes et objets pour former des structures.
- **Adapter** ✅
- **Decorator** ✅
- Facade
- Proxy
- Bridge
- Composite
- Flyweight

### Patterns Comportementaux
Gèrent la communication entre objets.
- **Observer** ✅
- **Strategy** ✅
- Command
- State
- Template Method
- Iterator
- Mediator
- Chain of Responsibility
- Visitor
- Memento

---

## Technologies
- Java 21
- Spring Boot 3.4.0
- Maven
- JUnit 5

## Exécution

```bash
# Tester un projet spécifique
cd factory && mvn clean test
cd singleton && mvn clean test
cd adapter && mvn clean test
cd decorator && mvn clean test
cd strategy && mvn clean test
cd observer && mvn clean test
```
