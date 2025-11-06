package tarea3;

public class Lucas extends Concesionario {
    private int cantidadVehiculos;
    private double ingresosTotales;

    public Lucas(String nombre, String direccion, String telefono, int cantidadVehiculos, double ingresosTotales) {
        super(nombre, direccion, telefono);
        this.cantidadVehiculos = cantidadVehiculos;
        this.ingresosTotales = ingresosTotales;
    }

    public void registrarVenta(double monto) {
        if (cantidadVehiculos > 0) {
            cantidadVehiculos--;
            ingresosTotales += monto;
            System.out.println("Venta registrada por $" + monto);
        } else {
            System.out.println("No hay vehículos disponibles para vender.");
        }

    }
    public void mostrarTotales() {
        System.out.println("Vehículos disponibles: " + cantidadVehiculos);
        System.out.println("Ingresos totales: $" + ingresosTotales);
    }
}
