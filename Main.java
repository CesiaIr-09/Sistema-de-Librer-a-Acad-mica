public class Main {
    public static void main(String[] args) {

        Libro libro = new Libro("POO en Java", "Autor X", "12345", 50, 5);
        Cliente cliente = new Cliente("Luis", "12345678", "correo@gmail.com");

        Venta venta = new Venta(cliente, libro, 2);

        if (venta.procesarVenta()) {
            System.out.println("✅ Venta realizada correctamente");
            venta.mostrarVenta();
        } else {
            System.out.println("❌ No hay stock suficiente");

            Reserva reserva = new Reserva(cliente, libro);
            reserva.mostrarReserva();
        }
    }
}