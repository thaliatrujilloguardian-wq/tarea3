package tarea1;

public class BibliotecaMain {
    public static void main(String[] args) {
        Biblioteca biblioteca1 = new Biblioteca("Lucy","Jr.Amazonas",100);
        Biblioteca biblioteca2 = new Biblioteca("Katy","Aucayacu",200);
        Biblioteca biblioteca3 = new Biblioteca("Genius","Jr.Monzon",300);


        biblioteca1.mostrarInformacion();
        biblioteca1.agregarLibro();

    }
}
