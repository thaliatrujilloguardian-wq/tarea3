package tarea1;

public class Biblioteca {
    private String nombre;
    private String direccion;
    private int cantidadLibros;

    public Biblioteca(String nombre, String direccion, int cantidadLibros) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.cantidadLibros = cantidadLibros;
    }
    public void agregarLibro() {
        cantidadLibros++;
        System.out.println("Se ha agregado un libro. Total: " + cantidadLibros);
    }
    public void mostrarInformacion() {
        System.out.println("Biblioteca: " + nombre);
        System.out.println("Dirección: " + direccion);
        System.out.println("Cantidad de libros: " + cantidadLibros);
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

    public int getCantidadLibros() {
        return cantidadLibros;
    }

    public void setCantidadLibros(int cantidadLibros) {
        this.cantidadLibros = cantidadLibros;
    }
}
