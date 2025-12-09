package com.gymapp.service;

import com.gymapp.dao.UsuarioDAO;
import com.gymapp.model.Usuario;

public class LoginService {

    private UsuarioDAO usuarioDAO;

    public LoginService() {
        usuarioDAO = new UsuarioDAO();
    }

    public String login(String username, String password) {
        Usuario usuario = usuarioDAO.obtenerPorUsername(username);

        if (usuario == null) {
            return "Usuario no encontrado";
        } else if (!usuario.getPassword().equals(password)) {
            return "Contraseña incorrecta";
        } else {
            return "Login exitoso: " + usuario.getNombre();
        }
    }
}
