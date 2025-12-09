package com.gymapp.dao;

import com.gymapp.model.Usuario;
import com.gymapp.database.DatabaseConnection;

import java.sql.*;

public class UsuarioDAO {

    // Obtener usuario por username
    public Usuario obtenerPorUsername(String username) {
        String sql = "SELECT * FROM usuarios WHERE nombre = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Retorna un objeto Usuario con id, nombre, correo y password
                return new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("password")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // No se encontró el usuario
    }

    // Crear nuevo usuario en la base de datos
    public boolean createUser(Usuario usuario) {
        String sql = "INSERT INTO usuarios(nombre, correo, password) VALUES(?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getCorreo());
            stmt.setString(3, usuario.getPassword());

            int rows = stmt.executeUpdate();
            return rows > 0; // True si se insertó correctamente

        } catch (SQLException e) {
            // Error 1062 = usuario duplicado
            if (e.getErrorCode() == 1062) {
                System.out.println("El usuario ya existe");
            } else {
                e.printStackTrace();
            }
            return false;
        }
    }
}
