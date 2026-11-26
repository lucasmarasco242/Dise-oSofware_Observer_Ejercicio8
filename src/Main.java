public class Main {
    public static void main(String[] args) {
        Tarea tarea = new Tarea("Diseñar API", "Pendiente");

        ObservadorTarea correo = new NotificadorCorreo();
        ObservadorTarea estadisticas = new ModuloEstadisticas();

        tarea.suscribir(correo);
        tarea.suscribir(estadisticas);

        tarea.cambiarEstado("En progreso");
        tarea.cambiarEstado("Completada");
    }
}