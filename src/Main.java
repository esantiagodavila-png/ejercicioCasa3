//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Sprint sprint = new Sprint("Sprint 1");

        // Crear: las tareas nacen dentro del sprint
        sprint.crearTarea("T01", "Diseñar base de datos", 8);
        sprint.crearTarea("T02", "Crear pantalla de login", 5);
        sprint.crearTarea("T03", "Programar API de usuarios", 10);
        sprint.crearTarea("T04", "Pruebas unitarias", 6);
        sprint.crearTarea("T05", "Documentar módulo", 3);

        System.out.println("=== Tareas creadas ===");
        System.out.println(sprint.mostrarTareas());

        // Completar
        System.out.println("=== Completar ===");
        System.out.println("Completar T01: " + sprint.completarTarea("T01"));
        System.out.println("Completar T04: " + sprint.completarTarea("T04"));
        System.out.println("Completar T99: " + sprint.completarTarea("T99"));
        System.out.println();

        // Buscar
        System.out.println("=== Buscar ===");
        Tarea encontrada = sprint.buscarTarea("T03");
        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.mostrarInformacion());
        }
        if (sprint.buscarTarea("T10") == null) {
            System.out.println("T10: no existe (retornó null)");
        }
        System.out.println();

        // Conteo y horas pendientes
        System.out.println("Tareas completadas: " + sprint.contarCompletadas());
        System.out.println("Horas pendientes: " + sprint.calcularHorasPendientes());
        System.out.println();

        // Desafío: código duplicado
        System.out.println("=== Desafío ===");
        boolean creada = sprint.crearTarea("T02", "Tarea repetida", 2);
        System.out.println("Crear T02 otra vez: " + (creada ? "creada" : "rechazada, código duplicado"));
        System.out.println();

        System.out.println(sprint.mostrarTareas());
    }
}
