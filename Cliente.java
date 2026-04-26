public class Cliente {
    private String nombre;
    private String dni;
    private String correo;

    public Cliente(String nombre, String dni, String correo) {
        setNombre(nombre);
        setDni(dni);
        setCorreo(correo);
    }

    // GETTERS
    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public String getCorreo() { return correo; }

    // SETTERS CON VALIDACIÓN
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isEmpty()) {
            this.nombre = nombre;
        }
    }

    public void setDni(String dni) {
        if (dni != null && dni.length() == 8) {
            this.dni = dni;
        }
    }

    public void setCorreo(String correo) {
        if (correo != null && correo.contains("@")) {
            this.correo = correo;
        }
    }
}