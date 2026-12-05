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
package org.elorrieta.gym.utils.enums;

/**
 * Application text messages, centralized for reuse throughout the UI Messages
 * containing {@code %s} are formatted using {@link #getMsg(Object)} or
 * {@link #getMsg(Object, Object)}.
 */
public enum Mensajes {

    // LOGIN
    CREDENCIALES_INVALIDAS("Usuario o contraseña incorrectos."),
    CAMPOS_VACIOS("Rellena todos los campos obligatorios."),
    BIENVENIDA("Bienvenido, %s."),

    // REGISTRO
    REGISTRO_EXITOSO("Usuario registrado correctamente."),
    USUARIO_YA_EXISTE("El correo electrónico ya está registrado."),

    NOMBRE_VACIO("El nombre no puede estar vacío."),
    NOMBRE_LONGITUD("El nombre debe tener entre %s y %s caracteres."),
    NOMBRE_FORMATO("El nombre solo puede contener letras, espacios, guiones y apóstrofes."),

    APELLIDOS_VACIO("Los apellidos no pueden estar vacíos."),
    APELLIDOS_LONGITUD("Los apellidos deben tener entre %s y %s caracteres."),
    APELLIDOS_FORMATO("Los apellidos solo pueden contener letras, espacios, guiones y apóstrofes."),

    EMAIL_VACIO("El correo electrónico no puede estar vacío."),
    EMAIL_FORMATO("El correo electrónico no tiene un formato válido."),
    EMAIL_LONGITUD("El correo electrónico no puede superar los %s caracteres."),

    CONTRASENA_VACIA("La contraseña no puede estar vacía."),
    CONTRASENA_LONGITUD("La contraseña debe tener entre %s y %s caracteres."),
    CONTRASENA_DEBIL("La contraseña debe incluir al menos una letra y un número."),
    CONTRASENAS_DISTINTAS("Las contraseñas no coinciden."),

    FECHA_VACIA("Indica tu fecha de nacimiento."),
    EDAD_INVALIDA("Debes tener entre %s y %s años para registrarte."),

    PERFIL_ACTUALIZADO("Perfil actualizado correctamente"),

    // BACKUP
    ERROR_BACKUP_CAMPO_VACIO("Backup: el campo %s está vacío."),
    ERROR_BACKUP_LONGITUD("Backup: el campo %s supera los %s caracteres."),
    ERROR_SIN_BACKUP("No hay copia de seguridad de los workouts."),

    // GENERALES
    ERROR_CONEXION("No se pudo conectar con el servidor. Inténtalo de nuevo más tarde."),
    ERROR_INESPERADO("Ha ocurrido un error inesperado."),
    BIENVENIDA_OFFLINE("Bienvenido, %s. Estás sin conexión."),

    // WORKOUTS
    SELECCIONA_WORKOUT("Selecciona un workout primero."),
    WORKOUT_SIN_EJERCICIOS("Este workout no tiene ejercicios."),
    WORKOUT_ID_INVALIDO("El ID del workout no es válido."),
    ERROR_CARGAR_WORKOUTS("Error al cargar los workouts."),
    SIN_USUARIO("No hay usuario conectado."),

    // RESUMEN
    WORKOUT_COMPLETADO("Workout completado. Enhorabuena."),
    WORKOUT_CASI_COMPLETADO("Buen trabajo, casi lo tienes."),
    WORKOUT_SEGUIR_INTENTANDO("Ánimo, la próxima vez lo harás mejor."),

    // PERFIL
    ERROR_FECHA_NACIMIENTO_INVALIDA("La fecha de nacimiento guardada no tiene un formato válido.");

    private final String texto;

    Mensajes(String texto) {
        this.texto = texto;
    }

    /** Returns the message as is */
    public String getMsg() {
        return texto;
    }

    /**
     * Returns the message, replacing its single {@code %s} with the specified value
     */
    public String getMsg(Object valor) {
        return String.format(texto, valor);
    }

    /**
     * Returns the message, replacing its two {@code %s} placeholders (e.g., a
     * minimum and a maximum)
     */
    public String getMsg(Object desde, Object hasta) {
        return String.format(texto, desde, hasta);
    }
}
