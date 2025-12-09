package com.gymapp.utils;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Métodos utilitarios para encriptar y verificar contraseñas usando BCrypt.
 */
public class BCryptUtil {

    // Genera el hash a partir de la contraseña en texto plano.
    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }

    // Verifica si la contraseña en texto plano corresponde al hash almacenado.
    public static boolean verifyPassword(String plainPassword, String hashed) {
        return BCrypt.checkpw(plainPassword, hashed);
    }
}
