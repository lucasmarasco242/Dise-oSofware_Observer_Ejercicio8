public class ModuloEstadisticas implements ObservadorTarea {
    public void alCambiarEstado(String titulo, String estadoAnterior, String estadoNuevo) {
        System.out.println("[ESTADISTICAS] Actualizando métricas de '" + titulo + "' -> Estado: " + estadoNuevo);
    }
}