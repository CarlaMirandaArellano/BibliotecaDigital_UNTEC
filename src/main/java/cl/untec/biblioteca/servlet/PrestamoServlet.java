package cl.untec.biblioteca.servlet;

import cl.untec.biblioteca.dao.LibroDAO;
import cl.untec.biblioteca.dao.PrestamoDAO;
import cl.untec.biblioteca.modelo.Libro;
import cl.untec.biblioteca.modelo.Prestamo;
import cl.untec.biblioteca.modelo.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Controlador para gestión de préstamos.
 * GET  /prestamos           → lista todos los préstamos
 * POST /prestamos           → crea un préstamo nuevo
 * GET  /prestamos?devolver=X → registra devolución
 */
@WebServlet("/prestamos")
public class PrestamoServlet extends HttpServlet {

    private final PrestamoDAO prestamoDAO = new PrestamoDAO();
    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String devolverParam = req.getParameter("devolver");
        String libroIdParam = req.getParameter("libroId");

        try {
            if (devolverParam != null && libroIdParam != null) {
                prestamoDAO.devolver(
                    Integer.parseInt(devolverParam),
                    Integer.parseInt(libroIdParam)
                );
                resp.sendRedirect(req.getContextPath() + "/prestamos");
                return;
            }

            List<Prestamo> prestamos = prestamoDAO.listarTodos();
            List<Libro> librosDisponibles = libroDAO.listarTodos()
                .stream()
                .filter(Libro::isDisponible)
                .toList();

            req.setAttribute("prestamos", prestamos);
            req.setAttribute("librosDisponibles", librosDisponibles);
            req.getRequestDispatcher("/WEB-INF/vistas/prestamos.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Error al gestionar préstamos", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String libroIdParam = req.getParameter("libroId");
        HttpSession sesion = req.getSession(false);
        Usuario usuario = (Usuario) sesion.getAttribute("usuario");

        try {
            prestamoDAO.crear(Integer.parseInt(libroIdParam), usuario.getId());
            resp.sendRedirect(req.getContextPath() + "/prestamos");
        } catch (SQLException e) {
            throw new ServletException("Error al crear préstamo", e);
        }
    }
}
