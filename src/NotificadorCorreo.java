public class NotificadorCorreo implements ObservadorTarea {
    public void alCambiarEstado(String titulo, String estadoAnterior, String estadoNuevo) {
        System.out.println("[CORREO] Tarea '" + titulo + "' cambió de " + estadoAnterior + " a " + estadoNuevo);
    }
}