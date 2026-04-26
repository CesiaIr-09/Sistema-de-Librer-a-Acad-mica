import java.util.Date;
import java.text.SimpleDateFormat;

public class Venta {
    private Cliente cliente;
    private Libro libro;
    private Date fecha;
    private int cantidad;

    public Venta(Cliente cliente, Libro libro, int cantidad) {
        this.cliente = cliente;
        this.libro = libro;
        setCantidad(cantidad);
        this.fecha = new Date();
    }

    // GETTERS
    public Cliente getCliente() { return cliente; }
    public Libro getLibro() { return libro; }
    public int getCantidad() { return cantidad; }

    // SETTER CON VALIDACIÓN
    public void setCantidad(int cantidad) {
        if (cantidad > 0) {
            this.cantidad = cantidad;
        }
    }

    public double calcularTotal() {
        return libro.getPrecio() * cantidad;
    }

    public boolean procesarVenta() {
        if (libro.getStock() >= cantidad) {
            libro.reducirStock(cantidad);
            return true;
        }
        return false;
    }

    public void mostrarVenta() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Venta realizada por: " + cliente.getNombre() +
                " | Libro: " + libro.getTitulo() +
                " | Cantidad: " + cantidad +
                " | Total: S/ " + calcularTotal() +
                " | Fecha: " + formato.format(fecha));
    }
}