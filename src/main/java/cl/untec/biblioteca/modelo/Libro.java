package cl.untec.biblioteca.modelo;

/**
 * Modelo que representa un libro de la biblioteca.
 * Cada atributo corresponde a una columna de la tabla "libros".
 */
public class Libro {

    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible;

    // Constructor vacío (necesario para crear objetos sin datos iniciales)
    public Libro() {
    }

    // Constructor completo
    public Libro(int id, String titulo, String autor, String isbn, boolean disponible) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponible = disponible;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return "Libro{id=" + id + ", titulo='" + titulo + "', autor='" + autor + "'}";
    }
}
