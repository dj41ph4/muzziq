# MuzziQ Android

Fork de [Metrolist v14.0.1](https://github.com/MetrolistGroup/Metrolist/tree/c7b6590d3b45d5acd1875608794fb8aef37b8d49), commit amont `c7b6590d3b45d5acd1875608794fb8aef37b8d49`. Les avis et la [licence GNU GPL v3](LICENSE) de Metrolist sont conservés.

Le 5 décembre 2026, le nom, l’icône, la palette sombre, les libellés de navigation et le mini-lecteur par défaut ont été adaptés à MuzziQ. L’identifiant `com.muzziq.mobile.fork` permet une installation distincte. La mise à jour automatique vers les APK de Metrolist est désactivée pour ce fork.

## Construire l’APK de débogage

Depuis ce dossier, avec le SDK Android et un JDK 25 disponibles, initialiser les deux dépendances épinglées par `git submodule update --init --recursive`. Exécuter ensuite `gradlew.bat :androidApp:assembleDebug` sous Windows ou `./gradlew :androidApp:assembleDebug` sur macOS et Linux. L’APK se trouve dans `androidApp/build/outputs/apk/debug`.

## Validation Android

Le build de débogage s’installe sous `com.muzziq.mobile.fork.debug`. L’écran d’accueil et la navigation ont été vérifiés sur l’émulateur. « La mala (feat. Soprano) » (`Or4-2TESkg8`) a joué, a été mise en pause à 30,817 s puis a repris jusqu’à 36,900 s. Le prélude de Bach (`f60iTfdQrR0`) a joué jusqu’à 62,792 s. Les deux titres ont été lus dans le fork.
