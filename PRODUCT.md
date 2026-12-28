# Product

<!-- impeccable:product-schema 1 -->

## Platform

web

(Interface web servie dans une coque Android Capacitor ; la même interface doit servir à la version web ecampus-open.)

## Users

Étudiants de l'Université Paris-Saclay qui utilisent eCampus (le Moodle de l'université), à commencer par ceux de l'IUT de
Vélizy. Ils ouvrent l'appli plusieurs fois par jour, souvent quelques secondes, sur leur téléphone : dans les transports,
entre deux cours, parfois sans réseau. Leur travail : savoir ce qu'il reste à rendre et pour quand, retrouver un document
de cours, déposer un devoir à temps, voir l'emploi du temps et les DS, lire les annonces des professeurs.

## Product Purpose

Remplacer l'usage quotidien d'eCampus par une appli rapide et lisible hors ligne. Après une synchro, tous les devoirs,
cours, annonces et l'agenda se lisent sans réseau ; les fichiers de cours peuvent être gardés sur le téléphone ; un dépôt
se prépare hors ligne et ne part que sur geste explicite. Réussite : l'étudiant ne rate plus une échéance et n'a plus
besoin d'ouvrir le site d'eCampus pour son usage courant.

## Positioning

Appli indépendante et non officielle : elle ne reprend ni l'identité de l'université ni celle de Moodle. Sans serveur :
le téléphone parle directement à eCampus, le mot de passe universitaire n'est tapé que sur la vraie page de l'université.
Par défaut l'appli ne le garde pas ; avec « Garder mes identifiants », elle le garde chiffré sur le téléphone pour le
bulletin ScoDoc et la reconnexion automatique, et l'efface sur demande. Vraie lecture hors ligne de tout ce qui a été synchronisé, et jamais d'envoi
automatique d'un dépôt.

## Operating Context

Téléphone Android surtout, tablette parfois (liste et détail côte à côte en paysage). Réseau souvent mauvais ou absent.
Ouvertures courtes et répétées ; rappels locaux avant les échéances et les DS. Utilisé à côté du site eCampus, de l'appli
Moodle officielle et de l'emploi du temps Celcat (lien iCal personnel).

## Capabilities and Constraints

- Écrans : À rendre (devoirs groupés par échéance, DS et soutenances), fiche d'un devoir (consigne, fichiers, note perso,
  dépôt), Cours (sections, fichiers, liens, téléchargement hors ligne), Agenda, Annonces, Réglages ; feuilles Connexion et
  Emploi du temps.
- Toujours afficher l'heure de la dernière synchro. Un dépôt préparé non envoyé est signalé « PAS ENCORE RENDU ».
- Le HTML venu d'eCampus est nettoyé ; CSP stricte, aucune ressource externe (polices et icônes embarquées).
- Interface en français. Même look visé pour l'appli Android et la version web ecampus-open.
- Bulletin de notes (ScoDoc) hors périmètre.

## Brand Commitments

Nom : « eCampus ». Appli indépendante : ne pas imiter les couleurs, logos ou gabarits de l'Université Paris-Saclay ni de
Moodle.

## Evidence on Hand

Aucune donnée réelle utilisable dans les maquettes : le faux eCampus (`mock/mock-moodle.mjs`) fournit des cours, devoirs,
annonces et un emploi du temps fictifs. Pas de témoignages, chiffres d'usage ni captures publiques à citer.

## Product Principles

1. Lisible en deux secondes : l'échéance la plus proche et ce qui manque se voient sans chercher.
2. Le hors ligne est l'état normal, pas une erreur : l'appli dit ce qu'elle sait et de quand date l'information.
3. Rien d'irréversible sans geste explicite : pas d'envoi, de soumission ni d'effacement automatiques.
4. La vie privée par construction : pas de serveur, pas de pistage, rien d'externe chargé.

## Accessibility & Inclusion

Cibles tactiles d'au moins 44 px, contrastes lisibles en plein soleil, thème clair et sombre, respect de la réduction des
animations. Pas d'autre exigence formelle connue.
