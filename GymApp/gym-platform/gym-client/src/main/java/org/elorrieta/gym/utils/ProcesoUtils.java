/*
 * Copyright 2026 DAM Development Team
 *
 * Project: GymApp
 * Authors:
 * - Hajar Nassit
 * - Hanae El Hasnaoui
 * - Mohammed Aouragh 
 * - Brayan
 */
package org.elorrieta.gym.utils;

import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Clase de utilidad para obtener la ruta de Java y el classpath.
 * Estos datos se pueden utilizar para ejecutar procesos Java.
 */
public class ProcesoUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProcesoUtils.class.getName());

    public static final String JAVA =
            System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";

    public static final String CLASSPATH = construirClasspath();

    /**
     * Obtiene el classpath de la aplicacion.
     * Si el cargador es URLClassLoader, utiliza sus rutas.
     *
     * @return classpath de la aplicacion
     */
    private static String construirClasspath() {
        String classpath = System.getProperty("java.class.path");
        ClassLoader cargador = ProcesoUtils.class.getClassLoader();

        if (cargador instanceof URLClassLoader urlLoader) {
            StringBuilder sb = new StringBuilder();
            URL[] urls = urlLoader.getURLs();

            try {
                for (int i = 0; i < urls.length; i++) {
                    if (i > 0) {
                        sb.append(File.pathSeparator);
                    }

                    sb.append(new File(urls[i].toURI()).getPath());
                }

                classpath = sb.toString();

            } catch (URISyntaxException e) {
                LOGGER.error("Could not read the class loader paths", e);
            }
        }

        return classpath;
    }

    /**
     * Evita crear objetos de esta clase.
     */
    private ProcesoUtils() {}
}
