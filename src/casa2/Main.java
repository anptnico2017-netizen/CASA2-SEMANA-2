package casa2;

public class Main {
    public static void main(String[] args) {
        Modulo m1 = new Modulo();
        m1.nombre = "Login";
        m1.lenguaje = "Java";
        m1.version = "1.2";
        m1.terminado = false;

        Modulo m2 = new Modulo();
        m2.nombre = "Inventario";
        m2.lenguaje = "Python";
        m2.version = "0.9";
        m2.terminado = false;

        Modulo m3 = new Modulo();
        m3.nombre = "Reportes";
        m3.lenguaje = "SQL";
        m3.version = "2.0";
        m3.terminado = false;

        m1.marcarTerminado();
        m1.mostrarInformacion();
        m2.mostrarInformacion();
        m3.mostrarInformacion();
        m1.mostrarEstado();
        m2.mostrarVersion();
    }
}
