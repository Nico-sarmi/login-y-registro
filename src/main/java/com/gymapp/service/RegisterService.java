package com.gymapp.service;

import com.gymapp.dao.UsuarioDAO;
import com.gymapp.model.Usuario;

public class RegisterService {

    private UsuarioDAO usuarioDAO;

    public RegisterService() {
        usuarioDAO = new UsuarioDAO();
    }

    public String register(String username, String correo, String password) {
        if (username == null || username.trim().isEmpty() ||
                correo == null || correo.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
            return "Campos vacíos";
        }

        Usuario nuevoUsuario = new Usuario(username, correo, password);

        boolean creado = usuarioDAO.createUser(nuevoUsuario); // devuelve boolean

        if (creado) {
            return "Registro exitoso";
        } else {
            return "El usuario ya existe o hubo un error";
        }
    }
}
