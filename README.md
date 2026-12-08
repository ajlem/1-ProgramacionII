# Puzzle con temporizador en Java Swing

Práctica de la asignatura **Programación II** del **Grado en Ingeniería Informática** (curso 1, 2022-23).

![Captura del juego](ProgII.png)

## Descripción

Este proyecto implementa un juego de puzzle con temporizador utilizando **Java Swing**. El jugador debe recomponer una imagen dividida en piezas antes de que se agote el tiempo. La aplicación permite:

- Crear una partida indicando nombre de jugador y número de subdivisiones horizontales y verticales.
- Seleccionar aleatoriamente una imagen de una carpeta configurable.
- Intercambiar piezas haciendo clic sobre ellas.
- Detectar automáticamente cuándo el puzzle está resuelto.
- Guardar y consultar el historial de partidas (general o filtrado por jugador).
- Cambiar la carpeta de imágenes desde la interfaz.

El historial se almacena en un fichero de objetos serializados (`resultados.dat`) utilizando un centinela para marcar el final.

## Estructura del proyecto

```text
.
├── src/
│   └── prog2_final/
│       ├── Prog2_FINAL.java          # Clase principal (main)
│       ├── IO/
│       │   ├── FileIn.java           # Lectura del fichero de partidas
│       │   └── FileOut.java          # Escritura del fichero de partidas
│       ├── Swing/
│       │   ├── MainWindow.java       # Ventana principal y gestión de eventos
│       │   ├── panelSubImagenes.java # Panel que contiene las piezas del puzzle
│       │   ├── SubImagen.java        # Pieza individual del puzzle
│       │   ├── PartidaDialog.java    # Diálogo para crear una partida
│       │   └── BarraTemporal.java    # Barra de progreso del temporizador
│       └── utils/
│           ├── Partida.java          # Objeto serializable con los datos de una partida
│           └── CambioImagenesEv.java # Gestor de eventos para intercambiar piezas
├── iconos/                           # Iconos de la interfaz
├── imatges/                          # Imágenes de ejemplo para los puzzles
├── resultados.dat                    # Historial de partidas (generado)
├── dist/
│   └── Prog2_FINAL.jar               # Ejecutable empaquetado
└── build.xml                         # Script de compilación de NetBeans
```

## Funcionamiento general

1. Al iniciar la aplicación se muestra una ventana principal con un menú, una barra de iconos y varios botones.
2. Al crear una nueva partida, se solicita:
   - Nombre del jugador.
   - Número de subdivisiones horizontales (filas).
   - Número de subdivisiones verticales (columnas).
3. Se selecciona una imagen aleatoria de la carpeta `imatges` (o la que se haya configurado).
4. La imagen se escala manteniendo la relación de aspecto y se divide en piezas.
5. Las piezas se desordenan aleatoriamente.
6. El jugador hace clic en dos piezas para intercambiarlas.
7. Si todas las piezas quedan en su posición original, la partida termina con victoria y se otorgan puntos.
8. Si el temporizador llega a cero, la partida termina con derrota y se otorgan 0 puntos.
9. El resultado se guarda en `resultados.dat`.
10. El historial puede consultarse de forma general o filtrando por nombre de jugador.

## Ejecución

### Desde NetBeans

1. Abrir el proyecto en NetBeans.
2. Compilar y ejecutar la clase principal `prog2_final.Prog2_FINAL`.

### Desde línea de comandos

También se puede compilar manualmente por comandos. Una vez se dispone del JAR empaquetado:

```bash
java -jar dist/Prog2_FINAL.jar
```

## Tecnologías utilizadas

- Java
- Java Swing