# Buscaminas en consola (POO)

#### Ejecutar


mvn test                  # pruebas unitarias
mvn package
java -cp target/classes buscaminas.Main




#### Comandos de juego

Comando---Acción

A5     --- Descubrir la casilla (columna A, fila 5)

M A5   --- Marcar / desmarcar con `F`

G      --- Guardar la partida (`partida.dat`)

S      --- Volver al menú




#### Estructura (MVC)

* `modelo`: `Casilla` (abstracta) → `CasillaMina` / `CasillaSegura`, `Tablero`, `Jugador`, `Juego`, `EstadoJuego`, interfaz `Representable`.
* `vista`: `VistaConsola`.
* `controlador`: `ControladorJuego`, `Coordenada`.
* `excepciones`: `JuegoException` → `CasillaYaDescubiertaException`, `CasillaMarcadaException`, `CoordenadaInvalidaException`.
* `persistencia`: interfaz `RepositorioPartida` + `RepositorioArchivo` (serialización binaria).
* Diagrama UML: `docs/diagrama-clases.mermaid` (pégalo en https://mermaid.live para exportarlo como imagen).

#### Técnica de código limpio elegida: KISS (+ DRY)

* Cada clase tiene una responsabilidad simple; métodos cortos y con nombres descriptivos.
* DRY: el formato de coordenadas está en un solo lugar (`JuegoException.etiqueta`) y la validación de estado en `Casilla.descubrir()`.

#### TDD

Ciclo sugerido por funcionalidad: 1) escribir la prueba en `src/test` (rojo), 2) implementar lo mínimo (verde), 3) refactorizar. Los commits pueden reflejarlo: `test: ...` → `feat: ...` → `refactor: ...`.

## 

