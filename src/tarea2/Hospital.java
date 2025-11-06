package tarea2;

public class Hospital {
    private String nombre;
    private String direccion;
    private int cantidadDoctores;

    public Hospital(String nombre, String direccion, int cantidadDoctores) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.cantidadDoctores = cantidadDoctores;
    }
    public void mostrarInformacion() {
        System.out.println("Hospital: " + nombre);
        System.out.println("Dirección: " + direccion);
        System.out.println("Cantidad de doctores: " + cantidadDoctores);
    }
    public void registrarDoctor() {
        cantidadDoctores++;
        System.out.println("Se ha registrado un nuevo doctor. Total: " + cantidadDoctores);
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

    public int getCantidadDoctores() {
        return cantidadDoctores;
    }

    public void setCantidadDoctores(int cantidadDoctores) {
        this.cantidadDoctores = cantidadDoctores;
    }

    @Override
    public String toString() {
        return "Hospital{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", cantidadDoctores=" + cantidadDoctores +
                '}';
}  }
