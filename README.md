# NightChord

Lecteur de musique Android, fork de [BitChord](https://github.com/TeamBitChord/BitChord) v1.12.

Non affilié à BitChord, YouTube ou Google.

## Ce qui change

- Nouvelle identité : palette nocturne, icône lune et note, police Inter.
- Application téléphone uniquement : les modules TV et Wear OS ne sont pas compilés.
- Discord et Spotify désactivés (`NightChordFeatures.kt`).
- Pas de recherche de mise à jour tant que le fork n'a pas ses propres releases.

## Compiler

JDK 17, SDK Android 37, NDK et CMake 3.22.1 :

```bash
./gradlew testDevDebugUnitTest assembleDevDebug
```

## Licence

GPLv3, comme BitChord : voir [LICENSE](LICENSE). Toute distribution doit fournir le code source.
Modifié à partir de BitChord v1.12 en décembre 2026. Police Inter : [licence OFL](licenses/Inter-OFL.txt).
