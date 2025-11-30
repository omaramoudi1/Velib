# Vélib System – Object-Oriented Design Project

**Authors:** Omar Amoudi · Nilaxan Suresh  
**Topic:** Simulation of a public bicycle-sharing system (stations, users, classical/electric bikes with accessories, maintenance, and control center).  
**Technologies:** Java 17 · Maven · JUnit 5

---

## 1. Project Overview

This project simulates a complete Vélib network.  
At runtime, several **stations**, **users**, a **control center**, and a **technician** are created.  
A simulation loop (10 turns) runs where:
- Users rent and return bikes.
- The technician performs maintenance.
- The control center updates system state and statistics.

### Main packages
- `control/` → `ControlCenter` (system supervisor)  
- `station/` → `Station` (capacity management, add/remove bikes)  
- `utilisateur/` → `User` (rents/returns bikes, handles balance and payments)  
- `ouvrier/` → `Technicien` (maintenance and rebalancing)  
- `vehicule/velo/` → `Velo`, `VeloClassique`, `VeloElectrique`, `VeloDecorateur`, `EtatVehicule`  
- `decorateur/` → `DecorateurEclairage`, `DecorateurPanier`, `DecorateurSiegeEnfant`  
- **Entry point:** `vehicule.Velib`

> Note: Some decorator/accessory class names may evolve. Tests target the **Decorator design pattern behavior**, not specific class names.

---

## 2. How to Use

### Requirements
- Java **17+**  
- Maven **3.9+**  
- Run all commands from the **project root** (the folder that contains `pom.xml`).

---

### a) Clone the Repository
```bash
git clone <YOUR_GITLAB_REPO_URL> coo_suresh_amoudi
cd coo_suresh_amoudi
```

---

### b) Compile and Run the Simulation

#### Using Maven:
```bash
mvn clean compile
mvn -q exec:java -Dexec.mainClass=vehicule.Velib
```

#### Or run directly with Java:
```bash
java -cp target/classes vehicule.Velib
```

---

### c) Run Unit Tests
```bash
mvn -q test
# Reports in: target/surefire-reports/
```

---

### d) Generate Documentation
**Javadoc**
```bash
mvn javadoc:javadoc
# Output: target/site/apidocs/index.html
```

**Full Maven site (includes Javadoc + reports)**
```bash
mvn site
# Output: target/site/index.html
```

---

### e) Build and Run the Executable JAR
Build:
```bash
mvn -q -DskipTests package
# Output: target/coo_suresh_amoudi-1.0-SNAPSHOT.jar
```
Run:
```bash
java -jar target/coo_suresh_amoudi-1.0-SNAPSHOT.jar
# or:
# java -cp target/classes vehicule.Velib
```

---

### ⚡ Quick Start (from scratch)
```bash
git clone <YOUR_GITLAB_REPO_URL> coo_suresh_amoudi
cd coo_suresh_amoudi
mvn clean compile exec:java -Dexec.mainClass=vehicule.Velib
```

---

### 🧰 Using the Makefile (optional)

For convenience, a **Makefile** is included to simplify common Maven commands.

Example:
```bash
make build      # Compile sources
make run        # Run the simulation
make test       # Run all tests
make javadoc    # Generate Javadoc
make jar        # Build the JAR
make clean      # Clean the target folder
```

---

## 3. Design & Testing Highlights

### Design Patterns and Principles
- **Decorator Design Pattern:** dynamically extends bike features (e.g., light, basket, child seat) **without modifying** the base class.  
  Example composition: *Electric bike + child seat + basket*.
- **Single Responsibility Principle (SRP):** each class focuses on one task.  
- **SOLID:**  
  - **S** – Single responsibility per class  
  - **O** – Easily extensible with new bike types/decorators  
  - **L** – Interchangeable `Velo` subclasses  
  - **I** – Abstractions for better testability  
  - **D** – Low coupling via abstractions  
- **Defensive Programming:** explicit checks and exceptions to prevent inconsistent states.  
- **Testability:** business logic isolated from input/output.

---

### Unit Testing (JUnit 5)
Tests focus on correctness, robustness, and design behavior.

#### ✔️ Core test areas:
- **Station**
  - Add/remove bikes.  
  - Handle full or empty station.  
  - Throw exceptions for invalid operations.
- **User / Payments**
  - Rent and return logic.  
  - **Insufficient funds** scenarios handled gracefully.  
- **ControlCenter / Technicien**
  - Periodic maintenance and rebalancing actions.
- **Decorator Pattern**
  - Validate correct composition of decorators (cost, features, etc.).  
  - Ensure chaining multiple decorators preserves expected behavior.

Run all tests:
```bash
mvn -q test
```

---

## 4. Project Structure
```
src/
 ├─ main/java/
 │   ├─ control/ControlCenter.java
 │   ├─ decorateur/
 │   │   ├─ DecorateurEclairage.java
 │   │   ├─ DecorateurPanier.java
 │   │   └─ DecorateurSiegeEnfant.java
 │   ├─ ouvrier/Technicien.java
 │   ├─ station/Station.java
 │   ├─ utilisateur/User.java
 │   ├─ vehicule/velo/
 │   │   ├─ Velo.java
 │   │   ├─ VeloClassique.java
 │   │   ├─ VeloElectrique.java
 │   │   ├─ VeloDecorateur.java
 │   │   └─ EtatVehicule.java
 │   └─ vehicule/Velib.java     # Main entry point
 └─ test/java/
     ├─ StationTest.java
     ├─ ControlCenterTest.java
     ├─ UserTest.java
     ├─ VeloTest.java
     └─ DecoratorPatternTest.java
```

---

## 5. Notes
- UML diagram: `UML_vélos.pdf`  
- The project is independent of any IDE — it can be built, tested, and executed **entirely via Maven or Makefile**.
