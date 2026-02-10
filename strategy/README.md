# Design Pattern Strategy

## Qu'est-ce que le Pattern Strategy ?

Le **Pattern Strategy** est un patron de conception comportemental qui permet de définir une famille d'algorithmes, de les encapsuler dans des classes séparées et de les rendre interchangeables. Ce pattern permet au client de choisir l'algorithme à utiliser à l'exécution sans modifier le code qui utilise cet algorithme.

## Avantages

- **Flexibilité** : Les algorithmes peuvent être changés à l'exécution
- **Principe Open/Closed** : Ajout de nouvelles stratégies sans modifier le code existant
- **Élimination des conditionnelles** : Remplace les structures if/else ou switch par du polymorphisme
- **Isolation** : Chaque algorithme est isolé dans sa propre classe
- **Testabilité** : Chaque stratégie peut être testée indépendamment

## Structure du Pattern

```
┌─────────────────┐         ┌─────────────────────┐
│     Context     │────────>│    <<interface>>    │
├─────────────────┤         │      Strategy       │
│ - strategy      │         ├─────────────────────┤
├─────────────────┤         │ + execute()         │
│ + setStrategy() │         └─────────────────────┘
│ + doAction()    │                   △
└─────────────────┘                   │
                        ┌─────────────┼─────────────┐
                        │             │             │
               ┌────────┴───┐  ┌──────┴─────┐  ┌────┴────────┐
               │ StrategyA  │  │ StrategyB  │  │ StrategyC   │
               ├────────────┤  ├────────────┤  ├─────────────┤
               │ +execute() │  │ +execute() │  │ +execute()  │
               └────────────┘  └────────────┘  └─────────────┘
```

---

## Exemple 1 : Stratégies de Paiement

Cet exemple illustre comment un système de paiement e-commerce peut supporter plusieurs méthodes de paiement (carte bancaire, PayPal, cryptomonnaie) de manière interchangeable.

### Structure

```
com.example.strategy.paiement/
├── StrategyPaiement.java      (Interface Strategy)
├── PaiementCarteBancaire.java (Stratégie concrète)
├── PaiementPayPal.java        (Stratégie concrète)
├── PaiementCryptomonnaie.java (Stratégie concrète)
└── PanierAchat.java           (Context)
```

### Diagramme UML

```
┌──────────────────────┐         ┌─────────────────────────┐
│    PanierAchat       │────────>│   <<interface>>         │
│      (Context)       │         │   StrategyPaiement      │
├──────────────────────┤         ├─────────────────────────┤
│ - articles: List     │         │ + payer(montant): bool  │
│ - strategy           │         │ + getNomMethode(): Str  │
├──────────────────────┤         └─────────────────────────┘
│ + setStrategy()      │                     △
│ + ajouterArticle()   │                     │
│ + payer()            │       ┌─────────────┼─────────────┐
└──────────────────────┘       │             │             │
                    ┌──────────┴──┐  ┌───────┴───┐  ┌──────┴───────────┐
                    │ Paiement    │  │ Paiement  │  │ Paiement         │
                    │ CarteBanc.  │  │ PayPal    │  │ Cryptomonnaie    │
                    ├─────────────┤  ├───────────┤  ├──────────────────┤
                    │ -numeroCarte│  │ -email    │  │ -adresseWallet   │
                    │ -dateExp    │  │ -motDePas │  │ -typeCrypto      │
                    │ -cvv        │  │           │  │                  │
                    └─────────────┘  └───────────┘  └──────────────────┘
```

### Utilisation

```java
// Création du panier
PanierAchat panier = new PanierAchat();
panier.ajouterArticle("Livre Java", 45.99);
panier.ajouterArticle("Clavier", 129.99);

// Paiement par carte bancaire
panier.setStrategyPaiement(new PaiementCarteBancaire(
    "1234567890123456", "12/25", "123"
));
panier.payer();

// Changement vers PayPal
panier.setStrategyPaiement(new PaiementPayPal(
    "utilisateur@email.com", "motdepasse"
));
panier.payer();

// Changement vers Crypto
panier.setStrategyPaiement(new PaiementCryptomonnaie(
    "0x742d35Cc6634C0532925a3b844Bc9e7595f", "ETH"
));
panier.payer();
```

---

## Exemple 2 : Stratégies de Compression

Cet exemple montre comment un gestionnaire de fichiers peut utiliser différents algorithmes de compression (ZIP, RAR, GZIP) de manière interchangeable.

### Structure

```
com.example.strategy.compression/
├── StrategyCompression.java   (Interface Strategy)
├── CompressionZip.java        (Stratégie concrète)
├── CompressionRar.java        (Stratégie concrète)
├── CompressionGzip.java       (Stratégie concrète)
└── GestionnaireFichiers.java  (Context)
```

### Diagramme UML

```
┌────────────────────────┐         ┌──────────────────────────────┐
│  GestionnaireFichiers  │────────>│      <<interface>>           │
│       (Context)        │         │    StrategyCompression       │
├────────────────────────┤         ├──────────────────────────────┤
│ - fichiers: List       │         │ + compresser(f,n): String    │
│ - strategy             │         │ + getExtension(): String     │
├────────────────────────┤         │ + getNomAlgorithme(): String │
│ + setStrategy()        │         │ + getTauxCompression(): int  │
│ + ajouterFichier()     │         └──────────────────────────────┘
│ + compresser()         │                       △
└────────────────────────┘                       │
                               ┌─────────────────┼────────────────┐
                               │                 │                │
                    ┌──────────┴───┐   ┌─────────┴────┐   ┌───────┴──────┐
                    │ Compression  │   │ Compression  │   │ Compression  │
                    │     Zip      │   │     Rar      │   │    Gzip      │
                    ├──────────────┤   ├──────────────┤   ├──────────────┤
                    │ ext: ".zip"  │   │ ext: ".rar"  │   │ ext: ".gz"   │
                    │ taux: 60%    │   │ taux: 70%    │   │ -niveau: int │
                    └──────────────┘   │ -recovery    │   │ taux: 50-77% │
                                       └──────────────┘   └──────────────┘
```

### Utilisation

```java
// Création du gestionnaire
GestionnaireFichiers gestionnaire = new GestionnaireFichiers();
gestionnaire.ajouterFichier("document.pdf");
gestionnaire.ajouterFichier("image.png");
gestionnaire.ajouterFichier("video.mp4");

// Compression en ZIP
gestionnaire.setStrategyCompression(new CompressionZip());
gestionnaire.compresser("backup");  // Crée backup.zip

// Changement vers RAR (meilleure compression)
gestionnaire.setStrategyCompression(new CompressionRar(true));
gestionnaire.compresser("backup");  // Crée backup.rar

// Changement vers GZIP (niveau max)
gestionnaire.setStrategyCompression(new CompressionGzip(9));
gestionnaire.compresser("backup");  // Crée backup.gz
```

---

## Comparaison des Stratégies

### Stratégies de Paiement

| Stratégie          | Avantages                    | Inconvénients              |
|--------------------|------------------------------|----------------------------|
| Carte Bancaire     | Rapide, largement accepté    | Frais de transaction       |
| PayPal             | Sécurisé, protection acheteur| Compte requis              |
| Cryptomonnaie      | Anonyme, international       | Volatilité, complexité     |

### Stratégies de Compression

| Format | Extension | Taux Compression | Compatibilité | Particularité      |
|--------|-----------|------------------|---------------|--------------------|
| ZIP    | .zip      | ~60%             | Excellente    | Standard universel |
| RAR    | .rar      | ~70%             | Bonne         | Recovery record    |
| GZIP   | .gz       | 50-77%           | Unix/Linux    | Fichier unique     |

---

## Exécution

### Prérequis
- Java 21+
- Maven 3.6+

### Compiler le projet
```bash
cd strategy
mvn clean compile
```

### Exécuter les tests
```bash
mvn test
```

### Lancer l'application
```bash
mvn spring-boot:run
```

---

## Technologies utilisées

- **Java 21** - Langage de programmation
- **Spring Boot 3.4.0** - Framework applicatif
- **Maven** - Gestion des dépendances
- **JUnit 5** - Framework de tests

---

## Quand utiliser le Pattern Strategy ?

- Quand vous avez plusieurs algorithmes qui font la même chose différemment
- Quand vous voulez éviter les grandes structures conditionnelles (if/else, switch)
- Quand les algorithmes doivent être interchangeables à l'exécution
- Quand vous voulez isoler la logique métier dans des classes dédiées

## Patterns associés

- **State** : Similaire mais les transitions sont automatiques selon l'état
- **Template Method** : L'algorithme est fixe mais certaines étapes sont déléguées
- **Command** : Encapsule une action plutôt qu'un algorithme
