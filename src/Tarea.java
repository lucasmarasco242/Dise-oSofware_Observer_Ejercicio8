public class Tarea {
    private String titulo;
    private String estado;
    private ObservadorTarea[] observadores = new ObservadorTarea[10];
    private int cantidad = 0;

    public Tarea(String titulo, String estadoInicial) {
        this.titulo = titulo;
        this.estado = estadoInicial;
    }

    public void suscribir(ObservadorTarea observador) {
        if (observador == null || cantidad >= observadores.length) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                return;
            }
        }
        observadores[cantidad] = observador;
        cantidad++;
    }

    public void desuscribir(ObservadorTarea observador) {
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                for (int j = i; j < cantidad - 1; j++) {
                    observadores[j] = observadores[j + 1];
                }
                observadores[cantidad - 1] = null;
                cantidad--;
                return;
            }
        }
    }

    public void cambiarEstado(String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.isEmpty()) {
            return;
        }
        String estadoAnterior = this.estado;
        this.estado = nuevoEstado;
        notificar(estadoAnterior, nuevoEstado);
    }

    private void notificar(String estadoAnterior, String estadoNuevo) {
        for (int i = 0; i < cantidad; i++) {
            observadores[i].alCambiarEstado(titulo, estadoAnterior, estadoNuevo);
        }
    }
}