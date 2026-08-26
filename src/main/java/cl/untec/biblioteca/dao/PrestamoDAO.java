package cl.untec.biblioteca.dao;

import cl.untec.biblioteca.modelo.Prestamo;
import cl.untec.biblioteca.util.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la tabla "prestamos".
 */
public class PrestamoDAO {

    // Listar todos los préstamos con nombre de libro y usuario
    public List<Prestamo> listarTodos() throws SQLException {
        List<Prestamo> prestamos = new ArrayList<>();
        String sql = """
                SELECT p.id, p.libro_id, p.usuario_id,
                       p.fecha_prestamo, p.fecha_devolucion,
                       l.titulo AS titulo_libro,
                       u.nombre AS nombre_usuario
                FROM prestamos p
                JOIN libros l ON p.libro_id = l.id
                JOIN usuarios u ON p.usuario_id = u.id
                ORDER BY p.fecha_prestamo DESC
                """;

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Prestamo p = new Prestamo();
                p.setId(rs.getInt("id"));
                p.setLibroId(rs.getInt("libro_id"));
                p.setUsuarioId(rs.getInt("usuario_id"));
                p.setFechaPrestamo(rs.getDate("fecha_prestamo").toLocalDate());
                p.setTituloLibro(rs.getString("titulo_libro"));
                p.setNombreUsuario(rs.getString("nombre_usuario"));

                Date fechaDev = rs.getDate("fecha_devolucion");
                if (fechaDev != null) {
                    p.setFechaDevolucion(fechaDev.toLocalDate());
                }
                prestamos.add(p);
            }
        }
        return prestamos;
    }

    // Crear un préstamo nuevo
    public void crear(int libroId, int usuarioId) throws SQLException {
        String sql = "INSERT INTO prestamos (libro_id, usuario_id, fecha_prestamo) VALUES (?, ?, CURDATE())";

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, libroId);
            ps.setInt(2, usuarioId);
            ps.executeUpdate();
        }

        // Marcar el libro como no disponible
        String sqlUpdate = "UPDATE libros SET disponible = FALSE WHERE id = ?";
        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sqlUpdate)) {
            ps.setInt(1, libroId);
            ps.executeUpdate();
        }
    }

    // Registrar devolución
    public void devolver(int prestamoId, int libroId) throws SQLException {
        String sql = "UPDATE prestamos SET fecha_devolucion = CURDATE() WHERE id = ?";

        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, prestamoId);
            ps.executeUpdate();
        }

        // Marcar el libro como disponible nuevamente
        String sqlUpdate = "UPDATE libros SET disponible = TRUE WHERE id = ?";
        try (Connection con = ConexionDB.obtener();
             PreparedStatement ps = con.prepareStatement(sqlUpdate)) {
            ps.setInt(1, libroId);
            ps.executeUpdate();
        }
    }
}
