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
package org.elorrieta.gymserver.modelo;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import io.grpc.ManagedChannelBuilder;
import java.io.FileInputStream;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Clase que configura la conexion con Firebase. Permite obtener una conexion compartida con Firestore y cerrar la
 * aplicacion de Firebase.
 */
public final class FirebaseConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(FirebaseConfig.class);

    private static final String RUTA_CREDENCIALES = "firebase-credenciales.json";

    private static FirebaseApp app;
    private static Firestore firestore;

    /** Evita crear objetos de esta clase. */
    private FirebaseConfig() {
        // Prevent instantiation.
    }

    /**
     * Obtiene la conexion compartida con Firestore. Si no existe, carga las credenciales e inicializa Firebase.
     *
     * @return conexion con Firestore
     * @throws AccesoDatosException si no se pueden cargar las credenciales
     */
    public static synchronized Firestore getFirestore() throws AccesoDatosException {
        FileInputStream fichero = null;

        if (firestore == null) {
            try {
                fichero = new FileInputStream(RUTA_CREDENCIALES);

                System.setProperty("io.grpc.netty.shaded.io.netty.handler.ssl.noJdkTls", "true");
                System.setProperty("io.grpc.internal.DnsNameResolver.disable_host_verification", "true");

                GoogleCredentials credenciales = ServiceAccountCredentials.fromStream(fichero);

                // Fuerza el uso del validador de Java estándar
                FirebaseOptions opciones = FirebaseOptions.builder()
                        .setCredentials(credenciales)
                        .setFirestoreOptions(com.google.cloud.firestore.FirestoreOptions.newBuilder()
                                .setCredentials(credenciales)
                                .setChannelProvider(
                                        com.google.api.gax.grpc.InstantiatingGrpcChannelProvider.newBuilder()
                                                .setChannelConfigurator(ManagedChannelBuilder::useTransportSecurity)
                                                .build())
                                .build())
                        .build();

                app = FirebaseApp.initializeApp(opciones);
                firestore = FirestoreClient.getFirestore(app);

                LOGGER.info("Firestore initialized successfully.");

            } catch (IOException e) {
                if (app != null) {
                    app.delete();
                    app = null;
                }

                throw new AccesoDatosException("Could not open Firestore with " + RUTA_CREDENCIALES, e);

            } finally {
                try {
                    if (fichero != null) {
                        fichero.close();
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        return firestore;
    }

    /** Cierra la aplicacion de Firebase y libera sus recursos. */
    public static synchronized void cerrar() {
        if (app != null) {
            app.delete();
        }
    }
}
