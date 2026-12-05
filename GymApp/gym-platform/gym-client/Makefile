.PHONY: build run clean install test

# Compila el proyecto sin ejecutar los tests
build:
	mvn compile

# Compila y arranca la aplicacion 
run:
	./run.sh

# Limpia los archivos generados
clean:
	mvn clean

# Limpia, compila, ejecuta los tests e instala el artefacto localmente
install:
	mvn clean install

# Ejecuta los tests
test:
	mvn test

# Comprobar formato sin modificar archivos
format-check:
	mvn spotless:check

# Corregir automáticamente el formato
format:
	mvn spotless:apply

# Generar informe HTML de PMD
pmd:
	mvn pmd:pmd

# Comprobar las reglas PMD
pmd-check:
	mvn pmd:check

# Generar el sitio completo del proyecto
site:
	mvn site

# Generar el sitio y abrirlo en Linux
site-open:
	mvn site
	xdg-open target/site/index.html


# Comprobación completa y apertura del sitio
quality: format-check pmd-check test
	$(MAKE) site-open
