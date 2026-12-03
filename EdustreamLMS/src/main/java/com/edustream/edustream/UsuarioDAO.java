
package com.edustream.edustream;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UsuarioDAO {

    public Usuario validarLogin(String email, String password) {

        String sql = "SELECT * FROM usuarios WHERE email = ? AND password = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String rol = rs.getString("rol");

                Usuario usuario;

                if (rol.equalsIgnoreCase("ESTUDIANTE")) {
                    usuario = new Estudiante();
                } else if (rol.equalsIgnoreCase("PROFESOR")) {
                    usuario = new Profesor();
                } else {
                    throw new SQLException("Tipo de usuario no reconocido");
                }

                usuario.setId(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setRol(rol);

                return usuario;
            }

        } catch (SQLException e) {
            System.out.println("Error al validar usuario: " + e.getMessage());
        }

        return null;
    }

    public ArrayList<Usuario> listarUsuarios() {

        ArrayList<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String rol = rs.getString("rol");

                Usuario usuario;

                if (rol.equalsIgnoreCase("ESTUDIANTE")) {
                    usuario = new Estudiante();
                } else if (rol.equalsIgnoreCase("PROFESOR")) {
                    usuario = new Profesor();
                } else {
                    throw new SQLException("Tipo de usuario no reconocido");
                }

                usuario.setId(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setRol(rol);

                lista.add(usuario);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }

        return lista;
    }
}
