# Design Pattern Decorator

## Definition

Le **Decorator** est un pattern structurel qui permet d'ajouter dynamiquement de nouveaux comportements a des objets en les placant dans des objets "enveloppeurs".

## Structure du Pattern

```
          +-------------+
          |   Boisson   |  <-- Interface Component
          +-------------+
                 ^
                 |
     +-----------+-----------+
     |                       |
+----------+       +-------------------+
| Espresso |       | BoissonDecorator  |  <-- Decorator abstrait
|  Latte   |       +-------------------+
+----------+                 ^
                             |
              +--------------+--------------+
              |              |              |
        +----------+   +----------+   +------------+
        |   Lait   |   |  Sucre   |   | Chantilly  |
        +----------+   +----------+   +------------+
```

## Structure du projet

```
src/main/java/com/example/decorator/
├── DecoratorApplication.java     # Point d'entree avec demo
└── cafe/
    ├── Boisson.java              # Interface Component
    ├── Espresso.java             # Concrete Component
    ├── Latte.java                # Concrete Component
    ├── BoissonDecorator.java     # Decorator abstrait
    ├── LaitDecorator.java        # Concrete Decorator
    ├── SucreDecorator.java       # Concrete Decorator
    └── ChantillyDecorator.java   # Concrete Decorator
```

## Exemple d'utilisation

```java
// Boisson simple
Boisson espresso = new Espresso();
// "Espresso" -> 1.99 EUR

// Espresso avec lait
Boisson espressoLait = new LaitDecorator(new Espresso());
// "Espresso + Lait" -> 2.49 EUR

// Latte avec sucre et chantilly (decorateurs empiles)
Boisson latteComplet = new ChantillyDecorator(
    new SucreDecorator(
        new Latte()
    )
);
// "Latte + Sucre + Chantilly" -> 3.39 EUR
```

## Execution

```bash
cd decorator
mvn compile exec:java -Dexec.mainClass="com.example.decorator.DecoratorApplication"
```

## Tests

```bash
mvn test
```

## Avantages

- Ajouter des comportements sans modifier le code existant
- Combiner les comportements de maniere flexible
- Alternative a l'heritage (evite l'explosion des sous-classes)

## Inconvenients

- Beaucoup de petits objets
- L'ordre des decorateurs peut affecter le comportement
