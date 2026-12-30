# Plants & Zombies — Forge 1.20.1 port (work in progress)

Port of *Plants & Zombies* (original Fabric mod for Minecraft 26.3 by **joshxviii**, MPL-2.0,
https://github.com/joshxviii/plants-and-zombies) to **Minecraft 1.20.1 / Forge 47.x**, Java 17, GeckoLib 4.4.9.
Files derived from the original stay under MPL-2.0 (see `LICENSE`).

## Estado
Primer lote jugable (spawn eggs en la pestaña de huevos): Peashooter (dispara guisantes), Sunflower (suelta el ítem Sun),
Wall-nut, Browncoat (camina y ataca plantas), proyectil Pea. Modelos GeckoLib de 70 entidades ya convertidos en `assets/plantz/geo`.
Fase 3: Sun (entidad), Cherry Bomb, Potato Mine, paquetes de semillas, recetas/tags/loot convertidos.
Fase 2: animaciones del original convertidas a GeckoLib (idle en bucle y `action` al disparar / soltar sol).
Ver `PORTING.md` para el detalle y lo pendiente.

**Este código nunca se ha compilado ni ejecutado.** Es el primer build; pueden aparecer errores.

## Compilar
Necesitas JDK 17 y Gradle 8.8 (o genera el wrapper con `gradle wrapper --gradle-version 8.8`):

    gradle build          # jar en build/libs/
    gradle runClient      # abrir Minecraft de prueba

Al subir el repo a GitHub, el workflow `.github/workflows/build.yml` compila con JDK 17 y publica el jar como artifact.
