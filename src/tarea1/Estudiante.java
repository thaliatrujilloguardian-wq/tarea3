package tarea1;

public class Estudiante extends Biblioteca {
    private String horaAtencion;
    private int cantidadSocios;

    public Estudiante(String nombre, String direccion, int cantidadLibros, int cantidadSocios, String horaAtencion) {
        super(nombre, direccion, cantidadLibros);
        this.cantidadSocios = cantidadSocios;
        this.horaAtencion = horaAtencion;
    }

    public void MostraHorario(){
        System.out.println("el horario de atencion es :"+ horaAtencion);
    }
    public void registrarSocio() {
        cantidadSocios++;
        System.out.println("Nuevo socio registrado. Total de socios: " + cantidadSocios);
}   }
