package tarea3;

public class Concesionario {
    private String nombre;
    private String direccion;
    private String telefono;

    public Concesionario(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }
    public void mostrarInformacion() {
        System.out.println("Concesionario: " + nombre);
        System.out.println("Dirección: " + direccion);
        System.out.println("Teléfono: " + telefono);
    }
    public void actualizarDireccion(String nuevaDireccion) {
        this.direccion = nuevaDireccion;
        System.out.println("La dirección del concesionario ha sido actualizada a: " + nuevaDireccion);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
