# ecampus-mobile

Appli Android autonome pour eCampus (Moodle de Paris-Saclay, IUT de Vélizy) : les fonctions d'ecampus-open, sans serveur,
avec un vrai mode hors ligne. Interface en français. Dépôt destiné à devenir public : aucune donnée personnelle, aucun secret.

## Décisions

- Android seulement pour l'instant (iOS demande un Mac). Capacitor 9 + Svelte 5, écrans repris de `ecampus-open/web/src`.
- SQLite local = seule source des écrans. Les écrans appellent toujours `/api/*` ; `app/src/main.js` détourne ces appels vers
  la couche locale `core/api.mjs` (Hono, mêmes formats JSON que le serveur d'ecampus-open). Aucune route ne lit le réseau,
  sauf la connexion ; la synchro (`core/sync.mjs`) met la base à jour à côté.
- Cœur asynchrone (`core/`) avec ports injectés (`rt.db`, `rt.net`) : conçu pour être partagé plus tard avec ecampus-open
  (le propriétaire accepte qu'ecampus-open soit modifié tant que rien ne casse).
- Token : jamais gardé en JS. La connexion se fait dans une WebView native (launch.php), le retour `moodlemobile://token=`
  est intercepté dans cette WebView (schéma NON déclaré dans le manifeste : conflit avec l'appli Moodle officielle),
  la signature `md5(site + passport)` est vérifiée (`core/token.mjs`), puis le token part dans le stockage chiffré natif
  (Android Keystore). Les appels web service passent par le code natif, qui ajoute le token.
- Retirés : mot de passe d'appli, Web Push, service worker, Cloudflare, mise à jour en un clic.
- Notes ScoDoc (décision du 28/12/2026, le propriétaire accepte de garder le mot de passe) : case « Garder mes
  identifiants » à la connexion. `LoginActivity` lit alors identifiant et mot de passe au moment de l'envoi du formulaire
  (script posé par page, nonce lié à l'hôte) et les garde chiffrés seulement si la connexion aboutit (`Credentials.java`,
  clé Keystore distincte du token). Le mot de passe ne passe jamais par le JS. Il sert à `Scodoc.java` (CAS puis
  `data.php`, état civil retiré, utilisé aussi par `SyncWorker` via `Grades.kt`, alerte « Nouvelle note ») et à
  `Renewer.java` (reconnexion automatique dans une WebView invisible quand eCampus refuse le token, une fois par synchro,
  pas avant 30 min après un échec). Envoyé seulement à l'hôte où il a été tapé ou, pour ScoDoc, au CAS fixé à la
  construction (`SCODOC_CAS`, `cas2.uvsq.fr`) ; un refus bloque tout envoi jusqu'à une nouvelle connexion. Onglet Notes toujours affiché (activation ou erreur
  lisible) ; « Oublier » (Réglages, Compte) et la déconnexion les effacent avec le bulletin.
  Site des bulletins : `buildConfigField SCODOC_URL` (IUT de Vélizy en réel, faux ScoDoc `/scodoc` en test). Notes réservées
  à l'IUT de Vélizy pour l'instant ; la passerelle Scodoc_Notes sert aussi Orsay, Mantes, Cachan, Évry et Sceaux (README
  du projet SebL68/Scodoc_Notes), dont les adresses de bulletins restent à vérifier avant d'ajouter un choix de l'IUT.
- Mise à jour à distance sans Play Store : le natif lit `update.json` sous `BuildConfig.UPDATE_BASE` (releases GitHub
  `latest/download/` en réel, faux eCampus `/__update/` en test), télécharge l'APK, vérifie l'empreinte SHA-256, le paquet,
  la version et la clé de signature, puis ouvre l'installateur Android (confirmation obligatoire). L'adresse ne vient jamais
  du JS. Les releases doivent être lisibles sans compte (pas de token GitHub dans l'appli) : tant que le dépôt est privé,
  l'appli affiche « Aucune version publiée ». Pas de mise à jour à chaud du JS.
- Public : tous les étudiants de Paris-Saclay. eCampus est le Moodle commun de l'université et de ses partenaires, le
  site reste donc fixé à ecampus.paris-saclay.fr (pas de choix d'un autre Moodle). L'emploi du temps accepte tout lien
  iCal (Celcat, ADE, Hyperplanning) : épreuves reconnues par mots-clés (`examKind`), cours retrouvé par code Celcat
  (préfixes lus dans les noms des cours) ou par le nom du cours dans l'intitulé (`matchCourse`).
- Versions prises en charge : Android 8 minimum (minSdk 26) et WebView Chrome 114 minimum (`minWebViewVersion` de
  `capacitor.config.json`, `MIN_CHROME` de `vite.config.js`) ; en dessous, page « mettre à jour Android System WebView ».
  Une WebView d'usine non mise à jour (Chrome 69 de l'image Android 8) n'est plus visée : Android 8 se teste avec une
  WebView à jour, ou seulement pour vérifier que la page de mise à jour s'affiche.
- Jamais d'envoi ni de soumission automatique d'un dépôt. Aucun test de dépôt sur le vrai eCampus sans accord explicite.

## Commandes

- Outils : `source tools/env.sh` (Node 24, JDK 21, SDK Android dans `~/build/android-toolchain`, `tools/setup-toolchain.sh`).
- Le dossier du dépôt est sur un montage synchronisé qui refuse les liens symboliques : on construit dans une copie locale.
  `bash tools/sync-work.sh` copie vers `~/build/ecampus-mobile/work` ; `npm install`, `npm test`, builds s'y lancent.
  Un `package-lock.json` modifié là-bas se recopie ici.
- Tests du cœur : `npm test` (Node, `node:sqlite`, faux eCampus `mock/mock-moodle.mjs` en mémoire).
- Faux eCampus en serveur : `npm run mock` (`MOCK_HOST`, `MOCK_PORT`). Commandes de test : `/__slow?ms=N`, `/__rotate`
  (token expiré), `/__badsig?on=1` (signature de connexion fausse). Identifiants du faux CAS : `etudiant` / `mot-de-passe-fictif`.

- APK : `bash tools/build-apk.sh test` (faux eCampus 10.0.2.2:8788, WebView inspectable) ou `bash tools/build-apk.sh reel`.
  Version : `versionCode`/`versionName` dans `android/app/build.gradle`, `VERSION` dans `core/api.mjs`, `package.json`.
- Essai sur le vrai eCampus et le vrai ScoDoc : `bash tools/build-apk.sh reeltest` (APK inspectable, paquet `.reel`), puis
  `E2E_PKG=io.github.sphyserx.ecampus.reel E2E_CREDS=<fichier hors dépôt> node tools/e2e-emulator.mjs reel`. Avec l'accord du
  propriétaire seulement ; ensuite, effacer le fichier et désinstaller `.reel`. Jamais de dépôt.
- Tests sur émulateur : `node tools/e2e-emulator.mjs [cas…]` (connexion, audit, arriereplan, depot, rappels, fichiers, ecrans,
  avion, expire, lent, tue ; « redemarrage » seul). Le faux eCampus se (re)lance par `bash tools/mock.sh`
  (après `bash tools/sync-work.sh`) : trouvé par son port, vérifié neuf ; à refaire après toute modification de `mock/mock-moodle.mjs`. Inspection de la WebView : `bash tools/webview.sh` puis `node tools/cdp.mjs`.
- Captures téléphone/tablette : `VITE_PREVIEW=1 npx vite build`, `node tools/preview.mjs`, `node tools/shots.mjs <dossier>`.
- Publier une version : monter `versionCode` (défaut de `ecampusVersionCode` dans `android/app/build.gradle`), `versionName`,
  `VERSION` (`core/api.mjs`) et `package.json`, puis `bash tools/release.sh "notes affichées dans l'appli"` (APK réel,
  `update.json`, release GitHub marquée latest).
- Essai de mise à jour sur émulateur : `ECAMPUS_VERSION_CODE=9000 bash tools/build-apk.sh test`, copier l'APK, reconstruire
  l'APK normal, puis `UPDATE_APK=<APK 9000> node tools/e2e-emulator.mjs maj` (installe vraiment la 9000 : réinstaller
  ensuite l'APK normal avec `adb install -r -d`).
- Lint Android : `bash gradlew lintDebug` dans `work/android` (attendu : 0 erreur ; restent les textes non traduits de
  `LoginActivity` et `res/xml/config.xml`, lu par Capacitor sans référence visible).
- Liste des tests à faire sur un vrai téléphone : `A_TESTER.md`. Audit de sécurité : `AUDIT.md`.

## Pièges

- Les scripts de `tools/` se lancent avec `bash tools/x.sh` (montage sans exécution). `sed -i` échoue aussi sur ce
  montage (erreur d'entrée/sortie) : éditer avec un outil qui réécrit le fichier en place.
- minSdk 26 : vérifier toute API Java récente avec le lint (`URLEncoder.encode(String, Charset)` n'existe qu'à partir
  d'Android 13 et plantait chaque appel web service sur Android 8 à 12).
- Dans une transaction (`rt.db.tx(async (t) => …)`), utiliser `t`, jamais `rt.db` : `rt.db` attendrait la fin de la transaction.
- Un message d'erreur ne contient jamais d'URL de fichier ni de corps de requête : le token y figure.
- Le site d'eCampus est fixé à la construction : `VITE_ECAMPUS_URL` (JS) et `buildConfigField ECAMPUS_URL` (natif) doivent
  être identiques, sinon le natif refuse le jeton et la connexion.
- Rappels : programmés par le natif (`Reminders.kt`), qui revérifie dans la base au moment de sonner ; le plugin
  local-notifications ne sert qu'aux autorisations. Un rappel porte `assignId` (et `pending` pour un dépôt non envoyé).
- Synchro appli fermée : `SyncWorker.kt` écrit dans la même base que le JS (même schéma) ; toute migration du schéma doit
  rester compatible avec ses requêtes.
- Capacitor branche les cookies de la WebView sur tous les `HttpURLConnection` (`CookieHandler`), même plugin désactivé :
  `MainActivity` le retire, sinon ScoDoc reçoit `PHPSESSID` en double et la connexion tourne en rond.
- CAS de l'UVSQ : bouton désactivé tant qu'aucun évènement `input` n'est reçu ; page de consentement à chaque connexion.
- Android 17 : joindre une adresse privée (faux eCampus) demande `ACCESS_LOCAL_NETWORK` (APK de test seulement).
- Les tests du cœur ne remplacent pas un essai sur un vrai Android : la WebView, le Keystore et le HTTP natif ne tournent
  que sur l'appareil ou l'émulateur.
