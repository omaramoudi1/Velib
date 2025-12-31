# Projet Vélib - Simulation d'un réseau de vélos en libre-service

**Auteurs :** Omar Amoudi · Nilaxan Suresh

## Introduction

Ce projet simule un réseau complet de véhicule en libre-service (type Vélib). Le système modélise plusieurs stations , des utilisateurs qui louent et retournent leurs véhicule, un centre de contrôle qui supervise l'ensemble du réseau, et un technicien qui effectue la maintenance et la redistribution des véhicules entre les stations.

La simulation exécute une boucle de 10 tours où :
- Les utilisateurs louent et retournent des vélos de manière aléatoire
- Le technicien vérifie et répare les vélos en panne
- Le centre de contrôle met à jour l'état du système et redistribue les vélos entre les stations

Le projet met en œuvre plusieurs principes de conception orientée objet, notamment le pattern Decorator pour étendre dynamiquement les fonctionnalités des vélos (éclairage, panier, siège enfant) sans modifier les classes de base.

---

## HowTo

**Prérequis :**
- Java 8+ (le projet est configuré pour Java 8)
- Maven 3.6+
- Toutes les commandes doivent être exécutées depuis le **répertoire racine du projet** (le dossier contenant `pom.xml`)

### 1. Récupérer les sources du projet

git clone <URL_DU_DEPOT_GITLAB>
cd coo_suresh_amoudi### 2. Générer la documentation

#### Documentation Javadoc uniquement :
mvn javadoc:javadoc  **Localisation :** `target/reports/apidocs/index.html`

#### Site Maven complet (inclut Javadoc + rapports) :
mvn site**Localisation :** `target/site/index.html`

### 3. Compiler et exécuter les sources

**Se placer dans :** `~/coo/coo_suresh_amoudi/` (répertoire racine du projet)

#### Méthode 1 : Utilisation de Maven (recommandé)

# Compiler le projet
mvn clean compile

# Exécuter le programme
mvn -q exec:java -Dexec.mainClass=app.Velib
#### Méthode 2 : Utilisation directe de Java bash
# Compiler
javac -d classes $(find src/main/java -name "*.java")

# Exécuter
java -cp classes app.Velib

# Nettoyer (optionnel)
rm -r classes
#### Méthode 3 : Utilisation du Makefile

# Compiler
make compile

# Exécuter
make run

# Ou compiler et exécuter en une commande
make all### 4. Compiler et exécuter les tests

**Se placer dans :** `~/coo/coo_suresh_amoudi/` (répertoire racine du projet)

#### Avec Maven :
# Compiler et exécuter tous les tests
mvn test

# Mode silencieux
mvn -q test
**Localisation des rapports de tests :** `target/surefire-reports/`

#### Avec le Makefile :
make test### 5. Générer et exécuter l'archive (.jar)

**Se placer dans :** `~/coo/coo_suresh_amoudi/` (répertoire racine du projet)

#### Générer le JAR :
# Avec les tests
mvn package

# Sans exécuter les tests
mvn -q -DskipTests package**Localisation du JAR généré :** `target/coo_suresh_amoudi-1.0-SNAPSHOT.jar`

#### Exécuter le JAR :
java -jar target/coo_suresh_amoudi-1.0-SNAPSHOT.jar
#### Avec le Makefile :
# Générer le JAR (nécessite d'ajouter une cible 'jar' au Makefile)
mvn -q package

## Présentation d'éléments de code saillants

### Éléments de conception importants

#### 1. Pattern Decorator pour l'extension dynamique des vélos

Le projet implémente le **pattern Decorator** pour permettre l'ajout dynamique de fonctionnalités aux vélos sans modifier les classes de base. Cette approche permet de composer des vélos avec différentes combinaisons d'accessoires :

- **Vélos de base :** `VeloClassique`, `VeloElectrique`
- **Décorateurs :** `DecorateurEclairage`, `DecorateurPanier`, `DecorateurSiegeEnfant`

**Exemple d'utilisation :**
// Velo électrique avec éclairage et panier
Velo velo = new DecorateurPanier(
    new DecorateurEclairage(
        new VeloElectrique(5), 10
    ), 10
);Cette composition permet d'ajouter des fonctionnalités de manière flexible et extensible, respectant le principe d'ouverture/fermeture (Open/Closed Principle).

#### 2. Pattern Singleton pour le centre de contrôle

Le `ControlCenter` utilise le **pattern Singleton** pour garantir qu'il n'existe qu'une seule instance du centre de contrôle dans toute l'application :

private static final ControlCenter controlCenter = new ControlCenter();

public static ControlCenter getInstance() {
    return controlCenter;
}Cela assure une gestion centralisée et cohérente de l'état global du système.

#### 3. Architecture modulaire et séparation des responsabilités

Le projet est organisé en packages clairs avec des responsabilités bien définies :

- **`control/`** : Gestion centralisée du réseau (compteurs, redistribution)
- **`station/`** : Gestion des stations (capacité, ajout/retrait de vélos)
- **`personne/`** : Utilisateurs et voleurs (abstraction via classe `Personne`)
- **`ouvrier/`** : Techniciens (maintenance, réparation)
- **`vehicule/velo/`** : Hiérarchie des vélos (classes de base)
- **`decorateur/`** : Décorateurs pour étendre les fonctionnalités

### Principes de conception mis en œuvre

#### SOLID Principles

1. **Single Responsibility Principle (SRP)**
   - Chaque classe a une responsabilité unique et bien définie
   - `Station` : gestion de la capacité et des vélos
   - `ControlCenter` : supervision globale
   - `User` : gestion des locations et paiements

2. **Open/Closed Principle (OCP)**
   - Les classes de vélos sont fermées à la modification mais ouvertes à l'extension via les décorateurs
   - Ajout de nouvelles fonctionnalités sans modifier le code existant

3. **Liskov Substitution Principle (LSP)**
   - Les sous-classes de `Velo` (`VeloClassique`, `VeloElectrique`) sont interchangeables
   - Les décorateurs respectent l'interface de `Velo`

4. **Interface Segregation Principle (ISP)**
   - Interfaces et abstractions ciblées pour une meilleure testabilité
   - Séparation claire entre les différents rôles (Personne, Ouvrier, etc.)

5. **Dependency Inversion Principle (DIP)**
   - Dépendances vers des abstractions plutôt que des implémentations concrètes
   - Utilisation de mocks dans les tests pour isoler les composants

#### Programmation défensive

Le code inclut des vérifications explicites et des exceptions pour prévenir les états incohérents :

- Gestion des stations pleines/vides
- Vérification des fonds suffisants avant paiement
- Validation des opérations (retrait de vélos inexistants, etc.)

#### Testabilité

La logique métier est isolée des entrées/sorties, permettant :
- Tests unitaires complets avec **JUnit 5**
- Utilisation de Mockito pour mocker les dépendances
- Couverture des cas limites et des erreurs

### Points valorisant le projet

1. **Tests unitaires complets** : 82 tests couvrant les principales fonctionnalités (stations, utilisateurs, décorateurs, centre de contrôle)

2. **Gestion avancée du réseau** :
   - Redistribution automatique des vélos entre stations
   - Détection et réparation des vélos en panne
   - Gestion des vélos en attente de réparation

3. **Simulation réaliste** :
   - Comportement aléatoire des utilisateurs
   - Gestion des compteurs (stations vides/pleines, vols)
   - Suivi de l'état des vélos (disponible, en réparation, etc.)

4. **Extensibilité** :
   - Ajout facile de nouveaux types de vélos
   - Ajout de nouveaux décorateurs sans modification du code existant
   - Architecture permettant l'ajout de nouvelles fonctionnalités

5. **Documentation et outils** :
   - Makefile pour simplifier les commandes courantes
   - Configuration Maven complète
   - Structure de projet claire et professionnelle