package tarea3;

public class ConcesionarioMain {
    public static void main(String[] args) {
        Concesionario concesionario1 = new Concesionario("toyotas","jr.Aucayacu","963258778");
        Concesionario concesionario2 = new Concesionario("motor plus","tocache","911256324");
        Concesionario concesionario3 = new Concesionario("ruedas libres","tacna","900014253");



        concesionario2.mostrarInformacion();
        concesionario2.actualizarDireccion("av.las flores,tacna");

    }
}
