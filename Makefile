# ---------------------------------------------------------
# Makefile pour projet Maven
# ---------------------------------------------------------

# Cible par défaut : compile
default: compile

# Compile le projet
compile:
	mvn -q compile

# Exécute la classe principale Velib située dans src/main/java/
run:
	mvn -q exec:java -Dexec.mainClass=Velib

# Lance les tests JUnit
test:
	mvn -q test

# Nettoie les fichiers compilés
clean:
	mvn -q clean

# Clean + compile
rebuild: clean compile

# Compile + test + run
all: compile test run
