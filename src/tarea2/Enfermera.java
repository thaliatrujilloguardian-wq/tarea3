package tarea2;

    class Enfermera extends Hospital {

        private int cantidadPacientes;
        private int cantidadCamas;

        public Enfermera(String nombre, String direccion, int cantidadDoctores, int cantidadPacientes, int cantidadCamas) {
            super(nombre, direccion, cantidadDoctores);
            this.cantidadPacientes = cantidadPacientes;
            this.cantidadCamas = cantidadCamas;
        }

        public void MostrarPaciente() {
            cantidadPacientes++;
            System.out.println("Se agrego un nuevo paciente. Total de pacientes: " + cantidadPacientes);
        }

        public void verificarDisponibilidadCamas() {
            if (cantidadCamas > 0) {
                System.out.println("Hay " + cantidadCamas + " camas disponibles.");
            } else {
                System.out.println("El hospital no tiene camas disponibles en este momento.");
            }
        }
    }