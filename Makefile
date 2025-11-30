MAIN_CLASS = vehicule.Velib
PROJECT_NAME = coo_suresh_amoudi
JAR_FILE = target/$(PROJECT_NAME)-1.0-SNAPSHOT.jar

.PHONY: all clean build run test javadoc site jar

all: clean build

clean:
	@echo "🧹 Cleaning project..."
	mvn -q clean

build:
	@echo "⚙️  Compiling sources..."
	mvn -q compile

run:
	@echo "🚴 Running Vélib simulation..."
	mvn -q exec:java -Dexec.mainClass=$(MAIN_CLASS)

test:
	@echo "🧪 Running JUnit tests..."
	mvn -q test

javadoc:
	@echo "📚 Generating Javadoc..."
	mvn -q javadoc:javadoc
	@echo "➡️  Docs available in target/site/apidocs/index.html"

site:
	@echo "🌐 Generating full Maven site..."
	mvn -q site
	@echo "➡️  Site available in target/site/index.html"

jar:
	@echo "📦 Packaging into JAR..."
	mvn -q package -DskipTests
	@echo "✅ JAR generated: $(JAR_FILE)"
