package cl.untec.biblioteca.dao;

import cl.untec.biblioteca.modelo.Libro;
import cl.untec.biblioteca.util.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para la tabla "libros".
 * Contiene todas las operaciones CRUD contra la base de datos.
 */
public class LibroDAO {

    // READ - listar todos los libros
    public List<Libro> listarTodos() throws SQLException {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT id, titulo, autor, isbn, disponible FROM libros ORDER BY titulo";

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Libro libro = new Libro();
                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setIsbn(rs.getString("isbn"));
                libro.setDisponible(rs.getBoolean("disponible"));
                libros.add(libro);
            }
        }
        return libros;
    }

    // READ - buscar un libro por ID
    public Libro buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, titulo, autor, isbn, disponible FROM libros WHERE id = ?";

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Libro libro = new Libro();
                    libro.setId(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setAutor(rs.getString("autor"));
                    libro.setIsbn(rs.getString("isbn"));
                    libro.setDisponible(rs.getBoolean("disponible"));
                    return libro;
                }
            }
        }
        return null;
    }

    // CREATE - agregar un libro nuevo
    public void crear(Libro libro) throws SQLException {
        String sql = "INSERT INTO libros (titulo, autor, isbn, disponible) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getIsbn());
            ps.setBoolean(4, libro.isDisponible());
            ps.executeUpdate();
        }
    }

    // UPDATE - modificar un libro existente
    public void actualizar(Libro libro) throws SQLException {
        String sql = "UPDATE libros SET titulo=?, autor=?, isbn=?, disponible=? WHERE id=?";

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getIsbn());
            ps.setBoolean(4, libro.isDisponible());
            ps.setInt(5, libro.getId());
            ps.executeUpdate();
        }
    }

    // DELETE - eliminar un libro
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM libros WHERE id = ?";

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
