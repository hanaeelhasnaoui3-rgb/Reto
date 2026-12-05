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

import java.time.LocalDate;
import java.time.Period;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.validator.routines.EmailValidator;
import org.elorrieta.gym.utils.enums.Mensajes;

/**
 * Validaciones de formularios. Cada método devuelve el texto del primer error
 * encontrado, o {@code null} si el dato es válido. Los límites se definen en
 * las constantes de arriba y los mensajes los usan automáticamente.
 */
public final class ValidacionUtils {

    public static final int NOMBRE_MIN = 2;
    public static final int NOMBRE_MAX = 50;
    public static final int APELLIDOS_MIN = 2;
    public static final int APELLIDOS_MAX = 50;
    public static final int EMAIL_MAX = 60;
    public static final int CONTRASENA_MIN = 8;
    public static final int CONTRASENA_MAX = 60;
    public static final int EDAD_MIN = 12;
    public static final int EDAD_MAX = 90;

    private ValidacionUtils() {}

    public static String validarNombre(String nombre) {
        return validarTexto(
                nombre,
                NOMBRE_MIN,
                NOMBRE_MAX,
                Mensajes.NOMBRE_VACIO,
                Mensajes.NOMBRE_LONGITUD,
                Mensajes.NOMBRE_FORMATO);
    }

    public static String validarApellidos(String apellidos) {
        return validarTexto(
                apellidos,
                APELLIDOS_MIN,
                APELLIDOS_MAX,
                Mensajes.APELLIDOS_VACIO,
                Mensajes.APELLIDOS_LONGITUD,
                Mensajes.APELLIDOS_FORMATO);
    }

    public static String validarEmail(String email) {
        String valor = StringUtils.trim(email);
        String error = null;

        if (StringUtils.isEmpty(valor)) {
            error = Mensajes.EMAIL_VACIO.getMsg();
        } else if (valor.length() > EMAIL_MAX) {
            error = Mensajes.EMAIL_LONGITUD.getMsg(EMAIL_MAX);
        } else if (!EmailValidator.getInstance().isValid(valor)) {
            error = Mensajes.EMAIL_FORMATO.getMsg();
        }
        return error;
    }

    public static String validarContrasena(String contrasena) {
        String error = null;

        if (StringUtils.isEmpty(contrasena)) {
            error = Mensajes.CONTRASENA_VACIA.getMsg();
        } else if (contrasena.length() < CONTRASENA_MIN || contrasena.length() > CONTRASENA_MAX) {
            error = Mensajes.CONTRASENA_LONGITUD.getMsg(CONTRASENA_MIN, CONTRASENA_MAX);
        } else if (!contieneLetraYNumero(contrasena)) {
            error = Mensajes.CONTRASENA_DEBIL.getMsg();
        }
        return error;
    }

    public static String validarContrasenasIguales(String contrasena, String repetida) {
        String error = null;

        if (!StringUtils.equals(contrasena, repetida)) {
            error = Mensajes.CONTRASENAS_DISTINTAS.getMsg();
        }
        return error;
    }

    public static String validarFechaNacimiento(LocalDate fecha) {
        String error = null;

        if (fecha == null) {
            error = Mensajes.FECHA_VACIA.getMsg();
        } else {
            int edad = Period.between(fecha, LocalDate.now()).getYears();
            if (edad < EDAD_MIN || edad > EDAD_MAX) {
                error = Mensajes.EDAD_INVALIDA.getMsg(EDAD_MIN, EDAD_MAX);
            }
        }
        return error;
    }

    /**
     * Validación común de nombre y apellidos: no vacío, longitud y caracteres
     * permitidos.
     */
    private static String validarTexto(
            String valor, int minimo, int maximo, Mensajes vacio, Mensajes longitud, Mensajes formato) {
        String texto = StringUtils.trim(valor);
        String error = null;

        if (StringUtils.isEmpty(texto)) {
            error = vacio.getMsg();
        } else if (texto.length() < minimo || texto.length() > maximo) {
            error = longitud.getMsg(minimo, maximo);
        } else if (!esNombrePropio(texto)) {
            error = formato.getMsg();
        }
        return error;
    }

    /**
     * Solo letras (con tildes, ñ, etc.), espacios, guiones y apóstrofes; empieza y
     * termina en letra.
     */
    private static boolean esNombrePropio(String texto) {
        boolean valido = Character.isLetter(texto.charAt(0)) && Character.isLetter(texto.charAt(texto.length() - 1));

        for (int i = 0; valido && i < texto.length(); i++) {
            char c = texto.charAt(i);
            valido = Character.isLetter(c) || c == ' ' || c == '-' || c == '\'' || c == '’';
        }
        return valido;
    }

    private static boolean contieneLetraYNumero(String texto) {
        boolean hayLetra = false;
        boolean hayNumero = false;

        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c)) {
                hayLetra = true;
            } else if (Character.isDigit(c)) {
                hayNumero = true;
            }
        }
        return hayLetra && hayNumero;
    }
}
