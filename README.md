# MuzziQ Android

Application musicale personnelle en français avec recherche, lecteur, playlists, paroles et écoute hors ligne. Les [versions Android signées sont publiées sur GitHub](https://github.com/dj41ph4/muzziq/releases).

## Construire la version de test

Installez le SDK Android et un JDK 25. Depuis ce dossier, initialisez les dépendances avec `git submodule update --init --recursive`, puis lancez `gradlew.bat :androidApp:assembleDebug` sous Windows ou `./gradlew :androidApp:assembleDebug` sous Linux et macOS. L’APK de test est généré dans `androidApp/build/outputs/apk/debug` et peut cohabiter avec l’application signée.

## Licence

Le code est distribué sous [GNU GPL v3](LICENSE). Consultez la [notice d’attribution](NOTICE.md) pour la provenance et les crédits.
