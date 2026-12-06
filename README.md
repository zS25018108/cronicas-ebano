# Crónicas de Ébano (Java 17, Maven, JUnit 5)

Ejecutar: `mvn test` y `mvn compile exec:java -Dexec.mainClass=cronicas.Main`
(o abrir en el IDE y correr `cronicas.Main`).

## Paquetes
- `cronicas.entidades`: Combatiente (abstracta), Personaje (abstracta), Guerrero, Mago, Arquero, Enemigo (abstracta), Orco, Dragon, Equipo, EquipoLlenoException
- `cronicas.objetos`: Objeto (abstracta), Arma, Pocion, Inventario, CapacidadExcedidaException
- `cronicas.mundo`: Mazmorra, RegistroCombate (record inmutable), Suelo

## Decisiones de diseño
- Herencia: `Combatiente` es la superclase común (relación "es un", estado y métodos compartidos). `Personaje` y `Enemigo` heredan de ella; así se ataca por el tipo base, sin `instanceof` ni casting.
- Inventario: composición Personaje–Inventario (lo crea el propio personaje; al morir pasa a `null`). Inventario–Objeto: agregación (los objetos sobreviven y caen al Suelo).
- Equipo–Personaje: agregación. Mazmorra → RegistroCombate: composición.
- Sobrecarga: `Combatiente.atacar(Combatiente)` y `atacar(Combatiente, int bonus)`; `Inventario.agregar(Objeto)` y `agregar(List<Objeto>)`.
- Fórmulas extra: Orco = 8 + 2×nivel; Dragón = 20 + 3×nivel. Un Arma equipada suma su daño base al ataque (si el ataque base es 0 no hay ataque).
- `calcularAtaque()` del Mago y del Arquero consume maná/flechas.
