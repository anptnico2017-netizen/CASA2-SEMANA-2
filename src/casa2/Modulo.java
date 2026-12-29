package casa2;

public class Modulo {
    public String nombre;
    public String lenguaje;
    String version;
    boolean terminado;

    public void mostrarInformacion() {
        System.out.println("[" + lenguaje + "] " + nombre + " v" + version + " - Terminado: " + terminado);
    }

    public void marcarTerminado() {
        terminado = true;
    }

    void mostrarEstado() {
        System.out.println(nombre + (terminado ? " está listo." : " sigue en desarrollo."));
    }

    void mostrarVersion() {
        System.out.println(nombre + " -> versión " + version);
    }
}
