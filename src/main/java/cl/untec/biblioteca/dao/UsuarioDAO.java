package cl.untec.biblioteca.dao;

import cl.untec.biblioteca.modelo.Usuario;
import cl.untec.biblioteca.util.ConexionDB;

import java.sql.*;

/**
 * DAO para la tabla "usuarios".
 */
public class UsuarioDAO {

    // Buscar usuario por email y password (para el login)
    public Usuario buscarPorCredenciales(String email, String password) throws SQLException {
        String sql = "SELECT id, nombre, email FROM usuarios WHERE email = ? AND password = ?";

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setEmail(rs.getString("email"));
                    return usuario;
                }
            }
        }
        return null; // credenciales incorrectas
    }

    // Buscar usuario por ID
    public Usuario buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, email FROM usuarios WHERE id = ?";

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setEmail(rs.getString("email"));
                    return usuario;
                }
            }
        }
        return null;
    }
}
