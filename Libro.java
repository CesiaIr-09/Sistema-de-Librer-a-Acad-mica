public class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private double precio;
    private int stock;

    public Libro(String titulo, String autor, String isbn, double precio, int stock) {
        setTitulo(titulo);
        setAutor(autor);
        setIsbn(isbn);
        setPrecio(precio);
        setStock(stock);
    }

    // GETTERS
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    // SETTERS CON VALIDACIÓN
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.isEmpty()) {
            this.titulo = titulo;
        }
    }

    public void setAutor(String autor) {
        if (autor != null && !autor.isEmpty()) {
            this.autor = autor;
        }
    }

    public void setIsbn(String isbn) {
        if (isbn != null && !isbn.isEmpty()) {
            this.isbn = isbn;
        }
    }

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    public void reducirStock(int cantidad) {
        if (cantidad > 0 && cantidad <= stock) {
            stock -= cantidad;
        }
    }
}