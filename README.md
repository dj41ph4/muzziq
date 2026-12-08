# MuzziQ

MuzziQ est une application musicale personnelle pour Android et navigateur. Elle réunit la recherche, la lecture, les playlists et la bibliothèque.

## Android

L’[APK signé est disponible sur GitHub](https://github.com/dj41ph4/muzziq/releases/tag/v0.6.0). La mise à jour par-dessus MuzziQ 0.5.27 a été testée sur émulateur avec le même certificat. Les favoris, playlists, téléchargements et réglages de la 0.5.27 ne sont pas importés automatiquement.

La version Android prend en charge les téléchargements pour l’écoute hors ligne, les paroles et la file de lecture. Les notes de chaque version précisent les vérifications faites sur Cast et Android Auto.

## Web

L’interface Web s’adapte aux ordinateurs et aux smartphones. Pour la lancer localement, installez les dépendances avec `npm ci`, puis démarrez le serveur avec `npm run dev` et ouvrez [localhost:9910](http://localhost:9910).

## Confidentialité et services

L’historique, les réglages et les téléchargements de l’application Android peuvent être stockés sur l’appareil. Les fonctions de recherche et de lecture font des requêtes aux services musicaux utilisés. Les fonctions facultatives qui se connectent à un service externe, comme la synchronisation du compte, les paroles ou le scrobbling, utilisent les services configurés dans l’application.

Les réglages de confidentialité de MuzziQ permettent de gérer les options disponibles pour l’historique et les diagnostics.

## Code source Android

Le code source correspondant à l’APK signé, les sous-modules et les notices de licence sont joints à la [préversion Android 0.6.0](https://github.com/dj41ph4/muzziq/releases/tag/v0.6.0).
