package cl.untec.biblioteca.servlet;

import cl.untec.biblioteca.dao.LibroDAO;
import cl.untec.biblioteca.modelo.Libro;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Controlador para gestión de libros.
 * GET  /libros        → lista todos los libros
 * GET  /libros?id=X  → muestra formulario de edición
 * POST /libros        → crea o actualiza un libro
 * GET  /libros?eliminar=X → elimina un libro
 */
@WebServlet("/libros")
public class LibroServlet extends HttpServlet {

    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String eliminarId = req.getParameter("eliminar");
        String editarId = req.getParameter("id");

        try {
            if (eliminarId != null) {
                try {
                    libroDAO.eliminar(Integer.parseInt(eliminarId));
                } catch (java.sql.SQLIntegrityConstraintViolationException e) {
                    req.getSession().setAttribute("errorEliminar", 
                        "No se puede eliminar: el libro tiene préstamos registrados.");
                    resp.sendRedirect(req.getContextPath() + "/libros");
                    return;
                }
                resp.sendRedirect(req.getContextPath() + "/libros");
                return;
            }
            if (req.getParameter("nuevo") != null) {
                req.getRequestDispatcher("/WEB-INF/vistas/formulario-libro.jsp").forward(req, resp);
                return;
            }
            
            if (editarId != null) {
                Libro libro = libroDAO.buscarPorId(Integer.parseInt(editarId));
                req.setAttribute("libro", libro);
                req.getRequestDispatcher("/WEB-INF/vistas/formulario-libro.jsp").forward(req, resp);
                return;
            }

            // Listar todos
            List<Libro> libros = libroDAO.listarTodos();
            req.setAttribute("libros", libros);
            req.getRequestDispatcher("/WEB-INF/vistas/libros.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Error al gestionar libros", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        String titulo = req.getParameter("titulo");
        String autor = req.getParameter("autor");
        String isbn = req.getParameter("isbn");

        try {
            Libro libro = new Libro();
            libro.setTitulo(titulo);
            libro.setAutor(autor);
            libro.setIsbn(isbn);
            libro.setDisponible(true);

            if (idParam != null && !idParam.isEmpty()) {
                libro.setId(Integer.parseInt(idParam));
                libroDAO.actualizar(libro);
            } else {
                libroDAO.crear(libro);
            }

            resp.sendRedirect(req.getContextPath() + "/libros");

        } catch (SQLException e) {
            throw new ServletException("Error al guardar libro", e);
        }
    }
}
