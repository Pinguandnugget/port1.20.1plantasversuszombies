# Plants & Zombies -> Minecraft 1.20.1 Forge (port notes)

Origen: jar `plants-and-zombies-1.5.2` (mod v1.5.2, **Fabric, Minecraft 26.3, Kotlin, Java 25**).
Autor en el metadata del jar: joshxviii, licencia MPL-2.0 (ver LICENSE; los archivos derivados deben conservarla).
Destino: Forge 1.20.1, Java 17, GeckoLib 4.x, Java en vez de Kotlin.

## Hecho
- `src/main/resources/assets/plantz/geo/*.geo.json`: 70 modelos reconstruidos desde el bytecode
  (plants 35, zombies 19, projectiles 9, misc 7). Generados con `tools/model2geo.py`.
  Conversión: pivotes absolutos, x invertida, y = 24 - y, rotación (-rx,-ry,rz) en grados. NO verificado en el juego.
- textures/, sounds/, sounds.json, lang/ copiados tal cual (formato compatible con 1.20.1).
- 31 sonidos estaban corruptos en el jar (ver MISSING_SOUNDS_corrupt_in_jar.txt): imp, pirate_captain,
  pirate_captain_ghost, robo_zombie y una música de raid. sounds.json los sigue referenciando.

## Pendiente (en orden)
1. 
2. Proyecto Gradle (ForgeGradle 1.20.1 MDK + GeckoLib) y clase principal.
3. Núcleo jugable: Sun, Sunflower, PeaShooter (+ proyectil Pea), WallNut, CherryBomb, PotatoMine, Browncoat, SeedPacket, recetas.
4. Datos: `data/plantz/recipe/` -> `recipes/`, `loot_table/` -> `loot_tables/`, `tags/` rutas en singular -> plural; el formato de recetas/loot cambió.
5. Assets de items: `assets/plantz/items/*.json` (26.x) no existe en 1.20.1; hay que escribir `models/item/*.json`.
6. Resto por fases: demás plantas/zombies, raids, almanaque, buzón, máquina del tiempo, partículas.

## Código escrito (sin compilar)
Proyecto ForgeGradle 6 / Forge 47.3.0 / GeckoLib 4.4.9; paquete `com.zxkstudio.plantz`. Entidades: PeaShooter, Sunflower, WallNut, BrownCoat, PeaProjectile; items: Sun + 4 spawn eggs.
Valores (vida, daño 2.0, intervalo de disparo 30 ticks, sol cada 600 ticks) son provisionales, no los del original.
Animaciones (fase 2): idle/action/init/sleep(/dance) extraídas del jar para Peashooter, Sunflower y Wall-nut; `paz_zombie` trae idle/emerge/balloon_float/retreat extraídas más un `walk` de piernas escrito a mano. Solo `idle` y `action` están conectadas en el Java; init/sleep/dance/emerge/retreat están convertidas pero sin usar. Signos de rotación/posición convertidos por derivación, no verificados en el juego.

## Bloqueo del entorno de trabajo
Desde la sesión de Claude no hay acceso a maven.minecraftforge.net, libraries.minecraft.net ni Maven Central,
así que el código Java de 1.20.1 no se puede compilar ahí. Hay que compilar en tu PC.
