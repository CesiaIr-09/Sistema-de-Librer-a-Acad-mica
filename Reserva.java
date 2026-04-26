import java.util.Date;
import java.text.SimpleDateFormat;

public class Reserva {
    private Cliente cliente;
    private Libro libro;
    private Date fecha;

    public Reserva(Cliente cliente, Libro libro) {
        this.cliente = cliente;
        this.libro = libro;
        this.fecha = new Date();
    }

    public void mostrarReserva() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Reserva de " + cliente.getNombre() +
                " para el libro: " + libro.getTitulo() +
                " | Fecha: " + formato.format(fecha));
    }
}