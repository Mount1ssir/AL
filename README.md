# SMET – Système de Management des Échanges et Transactions

## Description du projet

SMET est une application de gestion de réservations de vols développée avec **Java 21 et Spring Boot** dans le cadre d'un TP d'architecture logicielle.

L'application permet aux clients de réserver des vols, de calculer automatiquement le prix de leur réservation en fonction de leur statut d'abonné et d'effectuer un paiement à travers différents moyens de paiement.

Le projet adopte une architecture modulaire séparant clairement la logique métier des adaptateurs techniques. Cette organisation facilite la maintenance, les tests, l'évolution et l'ajout de nouvelles fonctionnalités sans modifier le code existant.

## README.md

# SMET – Application de réservation de vols

## Présentation

SMET est une application REST développée avec Java 21 et Spring Boot. Elle permet de gérer les réservations de vols, le calcul des tarifs et les paiements.

Le projet met en pratique plusieurs principes d'architecture logicielle :

- Séparation des responsabilités.
- Architecture modulaire.
- Injection de dépendances.
- Programmation orientée interfaces.
- Principe Open/Closed (OCP).
- Tests unitaires et tests d'architecture.
- Mesure de la couverture de code.
- Optimisation des performances avec un cache.
- Gestion des erreurs réseau avec un mécanisme de relance.

## Technologies utilisées

- Java 21
- Spring Boot
- Maven
- Spring Web
- JUnit 5
- ArchUnit 1.4.2
- JaCoCo 0.8.14
- Postman

## Architecture du projet

Le projet est organisé en plusieurs modules :

```text
smet/
├── pom.xml
└── src/
    ├── main/
    │   └── java/ma/smet/
    │       ├── SmetApplication.java
    │       ├── commun/
    │       │   └── Montant.java
    │       ├── config/
    │       │   └── ConfigMetier.java
    │       ├── tarification/
    │       │   ├── metier/
    │       │   │   ├── TarifsCompagnie.java
    │       │   │   └── CalculTarif.java
    │       │   └── adaptateurs/
    │       │       ├── CompagnieSimulee.java
    │       │       ├── CompagnieEnCache.java
    │       │       └── CompagnieAvecRelance.java
    │       ├── paiement/
    │       │   ├── metier/
    │       │   │   ├── Prestataire.java
    │       │   │   ├── ResultatPaiement.java
    │       │   │   ├── ServicePaiement.java
    │       │   │   └── GestionPaiements.java
    │       │   └── adaptateurs/
    │       │       ├── AdaptateurBanque.java
    │       │       ├── AdaptateurOperateur.java
    │       │       ├── AdaptateurPortefeuille.java
    │       │       └── PaiementController.java
    │       └── reservation/
    │           ├── metier/
    │           │   ├── Reservation.java
    │           │   └── ServiceReservation.java
    │           └── adaptateurs/
    │               └── ReservationController.java
    └── test/
        └── java/ma/smet/
            ├── ArchitectureTest.java
            ├── paiement/
            │   └── metier/
            │       └── GestionPaiementsTest.java
            ├── reservation/
            │   └── metier/
            │       └── ServiceReservationTest.java
            └── tarification/
                └── adaptateurs/
                    ├── CompagnieEnCacheTest.java
                    └── CompagnieAvecRelanceTest.java
```

## Fonctionnalités principales

### 1. Gestion des tarifs

Le module de tarification permet de calculer le prix final d'un vol.

- Vol AT205 : 1800.
- Vol AT410 : 2400.
- Réduction de 10 % pour les abonnés.
- Frais de service de 50.

Exemple :

Pour un abonné qui réserve le vol AT205 :

1800 - 10 % + 50 = **1670.00**

### 2. Gestion des paiements

L'application propose plusieurs moyens de paiement :

- CARTE : paiement par carte bancaire.
- OPERATEUR : paiement par opérateur.
- PORTEFEUILLE : paiement par portefeuille électronique.

Chaque prestataire implémente l'interface `Prestataire`, ce qui permet d'ajouter de nouveaux moyens de paiement sans modifier la logique métier.

### 3. Gestion des réservations

Le module de réservation coordonne les opérations :

1. Réception des informations du client.
2. Calcul du prix du vol.
3. Demande de paiement.
4. Vérification du résultat du paiement.
5. Création de la réservation si le paiement est accepté.

Si le paiement est refusé, aucune réservation n'est créée.

### 4. Optimisation des performances

La classe `CompagnieEnCache` utilise `ConcurrentHashMap` pour conserver les tarifs déjà récupérés.

Ainsi, lorsqu'un même vol est demandé plusieurs fois, le tarif est récupéré directement depuis le cache au lieu de solliciter à nouveau la compagnie.

La classe `CompagnieAvecRelance` permet également de réessayer un appel lorsque la compagnie rencontre une erreur, avec trois tentatives maximum.

## Installation et lancement

### Prérequis

- Java 21 installé.
- Maven installé.
- Un IDE comme IntelliJ IDEA, Eclipse ou VS Code.

### Lancer l'application

Cloner le projet puis accéder à son dossier :

```bash
git clone <URL_DU_PROJET>
cd smet
```

Compiler et exécuter les tests :

```bash
mvn clean test
```

Démarrer l'application :

```bash
mvn spring-boot:run
```

L'application sera accessible à l'adresse :

```text
http://localhost:8080
```

## API REST

### 1. Créer une réservation

**Méthode :** POST

**URL :**

```text
http://localhost:8080/reservations
```

**Body JSON :**

```json
{
  "client": "ahmed",
  "numeroVol": "AT205",
  "abonne": true,
  "moyen": "CARTE"
}
```

Résultat attendu : une réservation avec un prix de 1670.00 et une référence de paiement commençant par `BNK-`.

### 2. Consulter les moyens de paiement

**Méthode :** GET

**URL :**

```text
http://localhost:8080/paiement/moyens
```

Résultat attendu :

```json
[
  "CARTE",
  "OPERATEUR",
  "PORTEFEUILLE"
]
```

## Tests et qualité logicielle

Le projet utilise plusieurs outils pour vérifier la qualité de son architecture et de son code.

### ArchUnit

Les tests ArchUnit vérifient :

- L'absence de dépendances circulaires entre les modules.
- L'indépendance du métier vis-à-vis de Spring.
- L'indépendance du métier vis-à-vis des adaptateurs.

### JUnit 5

Les tests unitaires vérifient notamment :

- Le fonctionnement de `GestionPaiements`.
- Le refus d'un paiement et l'absence de réservation.
- Le calcul des tarifs.
- Le fonctionnement du cache.
- Le mécanisme de relance des appels.

Les tests sont exécutés sans démarrer Spring lorsque cela est possible.

### JaCoCo

JaCoCo mesure la couverture des instructions exécutées par les tests.

Générer le rapport :

```bash
mvn clean test
```

Le rapport HTML est disponible dans :

```text
target/site/jacoco/index.html
```

L'objectif du TP est d'atteindre au moins 85 % de couverture des instructions dans chaque package métier concerné.

## Principes d'architecture appliqués

- **Single Responsibility Principle (SRP)** : chaque classe possède une responsabilité précise.
- **Open/Closed Principle (OCP)** : les fonctionnalités peuvent être étendues sans modifier le code existant.
- **Dependency Inversion Principle (DIP)** : les modules métier dépendent d'interfaces plutôt que d'implémentations concrètes.
- **Separation of Concerns** : séparation entre métier, adaptateurs et configuration.

## Conclusion

Le projet SMET constitue une mise en pratique des principes fondamentaux de l'architecture logicielle. Il propose une application modulaire, testable et évolutive, dans laquelle les responsabilités sont clairement séparées.

L'ajout de nouveaux moyens de paiement, l'utilisation du cache et la gestion des erreurs réseau illustrent les possibilités d'évolution et d'amélioration des performances de l'application.
