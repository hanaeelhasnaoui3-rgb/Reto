
.PHONY: sync-license sync-logback sync-config format-all format-check-all

PROJECTS := gym-client gym-common gym-server
LICENSE_SOURCE := license-header-master
LICENSE_TARGET := license-header
LOGBACK_SOURCE := logback.xml
RESOURCES_DIR := src/main/resources

# Sincronizar la licencia en todos los módulos
sync-license:
	@for dir in $(PROJECTS); do \
		cp $(LICENSE_SOURCE) $$dir/$(LICENSE_TARGET) || exit 1; \
		echo "License synced: $$dir"; \
	done

# Sincronizar logback.xml en los recursos de todos los módulos
sync-logback:
	@for dir in $(PROJECTS); do \
		mkdir -p $$dir/$(RESOURCES_DIR) || exit 1; \
		cp $(LOGBACK_SOURCE) $$dir/$(RESOURCES_DIR)/logback.xml || exit 1; \
		echo "Logback synced: $$dir/$(RESOURCES_DIR)/logback.xml"; \
	done

# Sincronizar todos los archivos compartidos
sync-config: sync-license sync-logback

# Sincronizar primero y después formatear
format-all: sync-config
	@for dir in $(PROJECTS); do \
		(cd $$dir && mvn spotless:apply) || exit 1; \
	done

# Comprobar formato sin modificar los archivos
format-check-all:
	@for dir in $(PROJECTS); do \
		(cd $$dir && mvn spotless:check) || exit 1; \
	done

