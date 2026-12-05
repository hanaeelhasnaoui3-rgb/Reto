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
package org.elorrieta.gym.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.elorrieta.gym.utils.HashUtils;
import org.elorrieta.gym.utils.ValidacionUtils;
import org.elorrieta.gym.utils.enums.Mensajes;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymcommon.modelo.Workouts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Gestiona los archivos de backup de usuarios y workouts.
 * Permite guardar y leer datos para utilizarlos sin conexion.
 */
public final class Backup {

    private static final Logger LOGGER = LoggerFactory.getLogger(Backup.class.getName());

    private static final int EMAIL_LENGTH = ValidacionUtils.EMAIL_MAX;
    private static final int CONTRASENA_LENGTH = HashUtils.LONGITUD;
    private static final int NOMBRE_LENGTH = ValidacionUtils.NOMBRE_MAX;
    private static final int APELLIDOS_LENGTH = ValidacionUtils.APELLIDOS_MAX;
    private static final int FECHANAC_LENGTH = 10;

    private static final File CARPETA = new File(System.getProperty("user.home"), "gymapp");
    private static final File ARCHIVO = new File(CARPETA, "usuarios.dat");
    private static final File ARCHIVO_WORKOUTS = new File(CARPETA, "workouts.dat");

    private static final int TOTAL_LENGTH =
            (EMAIL_LENGTH + CONTRASENA_LENGTH + NOMBRE_LENGTH + APELLIDOS_LENGTH + FECHANAC_LENGTH) * Character.BYTES
                    + Integer.BYTES;

    /**
     * Evita crear objetos de esta clase.
     */
    private Backup() {}

    /**
     * Devuelve el tamaño de un registro de usuario en bytes.
     *
     * @return tamaño del registro en bytes
     */
    public static int tamanoRegistro() {
        return TOTAL_LENGTH;
    }

    /**
     * Guarda los workouts en un archivo de backup.
     *
     * @param workouts lista de workouts que se va a guardar
     * @throws IOException si ocurre un error al guardar el archivo
     */
    public static void guardarWorkouts(Workouts workouts) throws IOException {
        CARPETA.mkdirs();
        ObjectOutputStream salida = null;

        try {
            salida = new ObjectOutputStream(new FileOutputStream(ARCHIVO_WORKOUTS));
            salida.writeObject(workouts);
        } finally {
            if (salida != null) {
                salida.close();
            }
        }
    }

    /**
     * Lee los workouts guardados en el archivo de backup.
     *
     * @return workouts guardados en el archivo
     * @throws IOException si ocurre un error al leer el archivo
     * @throws ClassNotFoundException si no se encuentra la clase del objeto
     */
    public static Workouts leerWorkouts() throws IOException, ClassNotFoundException {
        Workouts workouts = null;
        ObjectInputStream entrada = null;

        try {
            entrada = new ObjectInputStream(new FileInputStream(ARCHIVO_WORKOUTS));
            workouts = (Workouts) entrada.readObject();
        } finally {
            if (entrada != null) {
                entrada.close();
            }
        }

        return workouts;
    }

    /**
     * Guarda un usuario en el archivo de backup.
     * Si el usuario ya existe, actualiza sus datos.
     * Si no existe, lo añade al final del archivo.
     *
     * @param usuario usuario que se va a guardar
     * @throws IOException si los datos no son validos o falla el archivo
     */
    public static void guardar(Usuario usuario) throws IOException {
        RandomAccessFile raf = null;

        try {
            comprobar("email", usuario.getEmail(), EMAIL_LENGTH);
            comprobar("contrasena", usuario.getContrasena(), CONTRASENA_LENGTH);
            comprobar("nombre", usuario.getNombre(), NOMBRE_LENGTH);
            comprobar("apellidos", usuario.getApellidos(), APELLIDOS_LENGTH);
            comprobar("fechaNacimiento", usuario.getFechaNacimiento(), FECHANAC_LENGTH);

            File carpeta = ARCHIVO.getParentFile();

            if (carpeta != null && !carpeta.exists()) {
                carpeta.mkdirs();
            }

            int pos = buscarPorEmail(usuario.getEmail());
            raf = new RandomAccessFile(ARCHIVO, "rw");

            if (pos == -1) {
                pos = (int) (raf.length() / TOTAL_LENGTH);
            }

            raf.seek((long) pos * TOTAL_LENGTH);

            writeData(raf, usuario.getEmail(), EMAIL_LENGTH);
            writeData(raf, usuario.getContrasena(), CONTRASENA_LENGTH);
            writeData(raf, usuario.getNombre(), NOMBRE_LENGTH);
            writeData(raf, usuario.getApellidos(), APELLIDOS_LENGTH);
            writeData(raf, usuario.getFechaNacimiento(), FECHANAC_LENGTH);
            raf.writeInt(usuario.getNivel());

        } finally {
            try {
                if (raf != null) {
                    raf.close();
                }
            } catch (IOException e) {
                LOGGER.error("Error: ", e);
            }
        }
    }

    /**
     * Busca un usuario por su email en el archivo de backup.
     *
     * @param email email que se quiere buscar
     * @return posicion del usuario o -1 si no existe
     * @throws IOException si ocurre un error al leer el archivo
     */
    public static int buscarPorEmail(String email) throws IOException {
        int pos = -1;

        if (ARCHIVO.exists()) {
            RandomAccessFile raf = null;

            try {
                raf = new RandomAccessFile(ARCHIVO, "r");

                long totalUsuarios = raf.length() / TOTAL_LENGTH;

                for (int i = 0; i < totalUsuarios; i++) {
                    raf.seek((long) i * TOTAL_LENGTH);
                    String myEmail = readData(raf, EMAIL_LENGTH);

                    if (myEmail.equalsIgnoreCase(email)) {
                        pos = i;
                        break;
                    }
                }
            } finally {
                if (raf != null) {
                    raf.close();
                }
            }
        }

        return pos;
    }

    /**
     * Lee un usuario guardado en una posicion del archivo.
     *
     * @param pos posicion del usuario
     * @return usuario encontrado
     * @throws IOException si ocurre un error al leer el archivo
     */
    public static Usuario leerUsuario(int pos) throws IOException {
        Usuario usuario = null;
        RandomAccessFile raf = null;

        try {
            raf = new RandomAccessFile(ARCHIVO, "r");
            raf.seek((long) pos * TOTAL_LENGTH);
            usuario = readUsuario(raf);
        } finally {
            if (raf != null) {
                raf.close();
            }
        }

        return usuario;
    }

    /**
     * Lee todos los usuarios guardados en el archivo.
     *
     * @return lista de usuarios, vacia si no existe el archivo
     * @throws IOException si ocurre un error al leer el archivo
     */
    public static List<Usuario> leerTodos() throws IOException {
        List<Usuario> usuarios = new ArrayList<>();

        if (ARCHIVO.exists()) {
            RandomAccessFile raf = null;

            try {
                raf = new RandomAccessFile(ARCHIVO, "r");
                raf.seek(0);

                while (raf.getFilePointer() < raf.length()) {
                    Usuario usuario = readUsuario(raf);
                    usuarios.add(usuario);
                }
            } finally {
                if (raf != null) {
                    raf.close();
                }
            }
        }

        return usuarios;
    }

    /**
     * Comprueba el email y el hash de la contrasena usando el backup.
     *
     * @param email email del usuario
     * @param hash hash de la contrasena
     * @return usuario si los datos son correctos o null si no coinciden
     * @throws IOException si ocurre un error al leer el archivo
     */
    public static Usuario comprobarLogin(String email, String hash) throws IOException {
        Usuario valido = null;

        int pos = buscarPorEmail(email);

        if (pos != -1) {
            Usuario usuario = leerUsuario(pos);

            if (usuario.getContrasena().equals(hash)) {
                valido = usuario;
            }
        }

        return valido;
    }

    /**
     * Comprueba que un campo no este vacio ni supere la longitud permitida.
     *
     * @param campo nombre del campo
     * @param texto valor del campo
     * @param length longitud maxima permitida
     * @throws IOException si el campo no es valido
     */
    private static void comprobar(String campo, String texto, int length) throws IOException {
        if (StringUtils.isBlank(texto)) {
            throw new IOException(Mensajes.ERROR_BACKUP_CAMPO_VACIO.getMsg(campo));
        }

        if (texto.length() > length) {
            throw new IOException(Mensajes.ERROR_BACKUP_LONGITUD.getMsg(campo, length));
        }
    }

    /**
     * Escribe un texto con una longitud fija en el archivo.
     *
     * @param raf archivo donde se escribe
     * @param texto texto que se va a guardar
     * @param length longitud del campo
     * @throws IOException si ocurre un error al escribir
     */
    private static void writeData(RandomAccessFile raf, String texto, int length) throws IOException {
        StringBuilder sb = new StringBuilder(texto);
        sb.setLength(length);
        raf.writeChars(sb.toString());
    }

    /**
     * Lee un texto de longitud fija desde el archivo.
     *
     * @param raf archivo que se esta leyendo
     * @param length longitud del campo
     * @return texto leido sin espacios al principio ni al final
     * @throws IOException si ocurre un error al leer
     */
    private static String readData(RandomAccessFile raf, int length) throws IOException {
        char[] caracteres = new char[length];

        for (int i = 0; i < caracteres.length; i++) {
            caracteres[i] = raf.readChar();
        }

        return new String(caracteres).trim();
    }

    /**
     * Lee los datos de un usuario desde la posicion actual del archivo.
     *
     * @param raf archivo que contiene los usuarios
     * @return usuario con los datos leidos
     * @throws IOException si ocurre un error al leer
     */
    private static Usuario readUsuario(RandomAccessFile raf) throws IOException {
        String email = readData(raf, EMAIL_LENGTH);
        String contrasena = readData(raf, CONTRASENA_LENGTH);
        String nombre = readData(raf, NOMBRE_LENGTH);
        String apellidos = readData(raf, APELLIDOS_LENGTH);
        String fechaNac = readData(raf, FECHANAC_LENGTH);
        int nivel = raf.readInt();

        return new Usuario(nombre, apellidos, email, contrasena, fechaNac, nivel);
    }
}
