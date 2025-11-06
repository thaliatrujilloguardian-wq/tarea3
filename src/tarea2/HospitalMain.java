package tarea2;

public class HospitalMain {
    static void main() {
        Hospital hospital1 = new Hospital("hermilio valdizan","huanuco",12);
        Hospital hospital2 = new Hospital("san bartolo","chorrillos",15);
        Hospital hospital3 = new Hospital("tingo maria","leocio prado",14);

        hospital1.mostrarInformacion();
        hospital1.registrarDoctor();
    }
}
