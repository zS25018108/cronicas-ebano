# Crónicas de Ébano

Juego de rol de consola hecho en Java con Programación Orientada a Objetos.
Un equipo de personajes entra a una mazmorra y pelea por rondas contra enemigos.

## Requisitos
- Java 17 o superior
- Maven
- JUnit 5

## Cómo ejecutar
Desde la carpeta que contiene el `pom.xml`:

    mvn compile exec:java -Dexec.mainClass=cronicas.Main

Para correr las pruebas unitarias:

    mvn test

## Paquetes
- `cronicas.combatientes`: Combatiente, Personaje, Guerrero, Mago, Arquero, Enemigo, Orco, Dragon
- `cronicas.objetos`: Objeto, Arma, Pocion, Inventario, CapacidadExcedidaException
- `cronicas.mundo`: Equipo, EquipoLlenoException, Mazmorra, RegistroCombate, Suelo

## Decisiones de diseño
- **Herencia:** `Combatiente` es la clase base de `Personaje` y `Enemigo`, porque comparten nombre, vida, nivel y la capacidad de atacar. Así un personaje y un enemigo se atacan por el tipo base, sin `instanceof` ni casting.
- **Polimorfismo:** cada subtipo calcula su ataque de forma distinta mediante el método abstracto `calcularAtaque()`.
- **Composición:** el `Personaje` crea su propio `Inventario`. Si el personaje es eliminado, el inventario deja de existir.
- **Agregación:** los `Objeto` siguen existiendo aunque el inventario desaparezca, y caen al `Suelo`. Un `Equipo` agrupa personajes que existen sin él.
- **Sobrecarga:** `atacar(Combatiente)` y `atacar(Combatiente, int bonus)`; también `agregar(Objeto)` y `agregar(List<Objeto>)` en `Inventario`.

## Fórmulas de ataque
| Tipo | Ataque |
|---|---|
| Guerrero | fuerza + 2 × nivel |
| Mago | 2 × poderMagico + nivel (gasta 10 de maná; sin maná, 0) |
| Arquero | punteria + nivel (gasta 1 flecha; sin flechas, 0) |
| Orco | 8 + 2 × nivel |
| Dragón | 20 + 3 × nivel |

Un arma equipada suma su daño base al ataque. Si el ataque base es 0, no hay ataque.

## Reglas principales
- La vida nunca baja de 0 ni supera la vida máxima.
- Una poción restaura vida y se elimina del inventario al usarse.
- Agregar un objeto que excede la capacidad del inventario lanza `CapacidadExcedidaException`.
- Un equipo admite hasta 3 personajes; el cuarto lanza `EquipoLlenoException`.
- Al agregar un personaje a otro equipo, deja el anterior.
- Al terminar la mazmorra, el equipo se disuelve y los personajes siguen existiendo.
- El historial se consulta como lista de solo lectura de objetos `RegistroCombate` inmutables.

## Enlace al video
https://docs.google.com/videos/d/1PF_a2PaymenlbfmgPr1rTsG-lJ1pywKLGvv2jXMsvTk/play?usp=sharing
