# MuzziQ

Application musicale personnelle en français pour Android et Windows. La recherche, le lecteur, les playlists, les paroles et l’écoute hors ligne sont intégrés à l’application.

## Télécharger

Chaque [version MuzziQ](https://github.com/dj41ph4/muzziq/releases) regroupe l’installateur Windows x64, le ZIP portable et l’APK Android signé dans un seul tag. L’installation Windows ouvre les futures mises à jour depuis les réglages de l’application.

## Construire pour Windows

Installez un JDK 25, le SDK .NET indiqué dans `metro-wv2-helper/global.json` et Inno Setup 6. Le workflow `.github/workflows/muzziq-release.yml` compile, teste et assemble les paquets Windows et Android à partir du même tag.

## Construire la version de test

Installez le SDK Android et un JDK 25. Depuis ce dossier, initialisez les dépendances avec `git submodule update --init --recursive`, puis lancez `gradlew.bat :androidApp:assembleDebug` sous Windows ou `./gradlew :androidApp:assembleDebug` sous Linux et macOS. L’APK de test est généré dans `androidApp/build/outputs/apk/debug` et peut cohabiter avec l’application signée.

## Licence

Le code est distribué sous [GNU GPL v3](LICENSE). Consultez la [notice d’attribution](NOTICE.md) pour la provenance et les crédits.
