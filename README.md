Ejercicio 8 - Refactorización de Código Acoplado hacia el Patrón Observer

Explicación del programa

En este ejercicio se refactorizó el cambio de estado de una tarea hacia el patrón de diseño Observer, eliminando llamadas directas a módulos concretos de correo y estadísticas, sin utilizar librerías externas ni imports.
El programa cuenta con:
- Una interfaz ObservadorTarea con el método alCambiarEstado(String titulo, String estadoAnterior, String estadoNuevo).
- Dos clases observadoras (NotificadorCorreo y ModuloEstadisticas) que reaccionan ante cada cambio de estado.
- Una clase Tarea que gestiona su estado y notifica a su lista de observadores registrados.

Luego, dentro del método main, se crea una tarea, se suscriben ambos observadores y se cambia el estado de la tarea.

Lógica utilizada

La lógica del programa consiste en:
- Definir una interfaz común ObservadorTarea para desacoplar Tarea de los receptores concretos.
- Mantener en Tarea únicamente la gestión de su estado y la notificación a sus observadores.
- Evitar que Tarea o el cliente conozcan detalles internos de los observadores.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
[CORREO] Tarea 'Diseñar API' cambió de Pendiente a En progreso
[ESTADISTICAS] Actualizando métricas de 'Diseñar API' -> Estado: En progreso
[CORREO] Tarea 'Diseñar API' cambió de En progreso a Completada
[ESTADISTICAS] Actualizando métricas de 'Diseñar API' -> Estado: Completada

Captura de pantalla

<img width="652" height="195" alt="image" src="https://github.com/user-attachments/assets/ef065d05-6030-4606-b645-d00df432eca0" />
