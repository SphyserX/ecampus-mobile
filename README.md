# ecampus-mobile

Appli Android pour eCampus (Moodle de l'université Paris-Saclay), qui fonctionne **sans serveur** et **hors ligne** :
devoirs à rendre, cours et leurs fichiers, agenda (avec l'emploi du temps Celcat), annonces, notes perso, rappels avant
les échéances et les DS, dépôt des devoirs (préparé hors ligne, envoyé seulement sur demande). Version Android de
[ecampus-open](https://github.com/SphyserX/ecampus-open).

- Connexion sur la vraie page de l'université : l'appli ne voit ni ne garde le mot de passe. Seul le jeton d'accès
  renvoyé par eCampus est gardé, chiffré par le Keystore Android.
- Toutes les données restent sur le téléphone. Rien n'est envoyé ailleurs qu'à eCampus (et à Celcat pour l'emploi du temps).

Construction, tests et décisions : `CLAUDE.md`. Sécurité : `AUDIT.md`. Licence : MIT.
