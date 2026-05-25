# DungeonQuest

Juego por consola de exploración de mazmorras desarrollado en **Java**, aplicando los principios de la Programación Orientada a Objetos: herencia, polimorfismo, encapsulación y composición.

## Clases principales

| Clase | Rol |
|---|---|
| `DungeonTester` | Punto de entrada del juego — controla el bucle principal. |
| `Masmorra` | Estructura de la mazmorra (conjunto de salas conectadas). |
| `Sala` | Habitación individual con su contenido (monstruos, trampas, tesoros). |
| `Personatge` | Personaje del jugador con estadísticas y acciones. |
| `Monstre` | Enemigos que habitan las salas. |
| `Trampa` | Trampas que infligen daño o efectos. |
| `Tresor` | Recompensas que el jugador puede recoger. |

## Conceptos aplicados

- **Herencia** y **polimorfismo** para entidades del juego.
- **Estructuras de datos** para gestionar la mazmorra y el inventario.
- **Encapsulación** de estados y validaciones.
- Bucle de juego basado en input por consola.

## Cómo ejecutarlo

```bash
javac *.java
java DungeonTester
```

Requiere Java 11 o superior.

## Contexto

Proyecto académico del módulo de **Programación** del CFGS de Desarrollo de Aplicaciones Web.
