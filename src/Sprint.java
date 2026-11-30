import java.util.ArrayList;

public class Sprint {

    private String nombre;
    // Composición: el sprint crea y administra sus propias tareas
    private ArrayList<Tarea> tareas;

    public Sprint(String nombre) {
        this.nombre = nombre;
        this.tareas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    // Desafío: retorna false si el código ya existe
    public boolean crearTarea(String codigo, String titulo, double horas) {
        if (buscarTarea(codigo) != null) {
            return false;
        }
        tareas.add(new Tarea(codigo, titulo, horas));
        return true;
    }

    public boolean completarTarea(String codigo) {
        Tarea tarea = buscarTarea(codigo);
        if (tarea == null) {
            return false;
        }
        tarea.completar();
        return true;
    }

    public Tarea buscarTarea(String codigo) {
        for (Tarea t : tareas) {
            if (t.getCodigo().equals(codigo)) {
                return t;
            }
        }
        return null;
    }

    public int contarCompletadas() {
        int contador = 0;
        for (Tarea t : tareas) {
            if (t.isCompletada()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularHorasPendientes() {
        double suma = 0;
        for (Tarea t : tareas) {
            if (!t.isCompletada()) {
                suma += t.getHoras();
            }
        }
        return suma;
    }

    public String mostrarTareas() {
        String resultado = "Sprint: " + nombre + "\n";
        for (Tarea t : tareas) {
            resultado += t.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
