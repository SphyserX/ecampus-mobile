---
name: eCampus mobile
description: Un outil calme, béton clair, verre dépoli et un seul bleu pour agir.
colors:
  concrete: "#eceae6"
  concrete-rail: "#e5e2dd"
  card-white: "#ffffff"
  raise: "#f3f1ee"
  press: "#e9e6e1"
  hairline: "#e4e1dc"
  hairline-strong: "#d4d0c9"
  ink: "#1c1d1f"
  ink-muted: "#66625c"
  ink-faint: "#625e58"
  action-blue: "#2450b8"
  action-blue-tint: "#e1e7f5"
  late-red: "#c2342a"
  late-tint: "#f9e4e1"
  soon-amber: "#95560d"
  soon-tint: "#f6e9d6"
  done-green: "#1f7a4d"
  done-tint: "#e0f0e6"
  graphite: "#121211"
  graphite-card: "#1d1c1a"
  graphite-raise: "#252422"
  dark-ink: "#efede9"
  dark-action-text: "#8aa6f5"
  dark-action-fill: "#3563d6"
  dark-late: "#ff8378"
  dark-soon: "#eaae62"
  dark-done: "#74d3a0"
  dark-thumb: "#45433f"
typography:
  display:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "32px"
    fontWeight: 750
    lineHeight: 1.1
    letterSpacing: "-0.025em"
  headline:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "28px"
    fontWeight: 750
    lineHeight: 1.15
    letterSpacing: "-0.025em"
  title:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "19px"
    fontWeight: 700
    lineHeight: 1.25
    letterSpacing: "-0.015em"
  body:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "16px"
    fontWeight: 400
    lineHeight: 1.45
  label:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "14px"
    fontWeight: 600
    lineHeight: 1.3
  sheet-title:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "22px"
    fontWeight: 750
    lineHeight: 1.2
  time:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "26px"
    fontWeight: 750
    lineHeight: 1
  subtitle:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "18px"
    fontWeight: 650
    lineHeight: 1.3
  body-sm:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "15px"
    fontWeight: 550
    lineHeight: 1.4
  caption:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "13px"
    fontWeight: 600
    lineHeight: 1.35
  micro:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "12px"
    fontWeight: 600
    lineHeight: 1.2
  section:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "17px"
    fontWeight: 700
    lineHeight: 1.25
    letterSpacing: "-0.01em"
  count:
    fontFamily: "Figtree Variable, system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "30px"
    fontWeight: 750
    lineHeight: 1
    letterSpacing: "-0.03em"
rounded:
  xs: "6px"
  sm: "8px"
  smd: "12px"
  md: "14px"
  lg: "18px"
  xl: "22px"
  sheet: "24px"
  pill: "999px"
spacing:
  xs: "4px"
  sm: "8px"
  md: "12px"
  lg: "16px"
  xl: "20px"
  gutter: "32px"
components:
  button-primary:
    backgroundColor: "{colors.action-blue}"
    textColor: "{colors.card-white}"
    rounded: "{rounded.md}"
    padding: "0 20px"
    height: "48px"
    typography: "{typography.body}"
  button-secondary:
    backgroundColor: "{colors.card-white}"
    textColor: "{colors.ink}"
    rounded: "{rounded.md}"
    padding: "0 20px"
    height: "48px"
  button-danger:
    backgroundColor: "{colors.late-red}"
    textColor: "{colors.card-white}"
    rounded: "{rounded.md}"
    height: "48px"
  chip-filter:
    backgroundColor: "{colors.card-white}"
    textColor: "{colors.ink}"
    rounded: "{rounded.pill}"
    padding: "0 14px"
    height: "40px"
  chip-filter-active:
    backgroundColor: "{colors.ink}"
    textColor: "{colors.concrete}"
  chip-state-late:
    backgroundColor: "{colors.late-tint}"
    textColor: "{colors.late-red}"
    rounded: "{rounded.sm}"
    height: "28px"
  chip-state-soon:
    backgroundColor: "{colors.soon-tint}"
    textColor: "{colors.soon-amber}"
    rounded: "{rounded.sm}"
    height: "28px"
  chip-state-done:
    backgroundColor: "{colors.done-tint}"
    textColor: "{colors.done-green}"
    rounded: "{rounded.sm}"
    height: "28px"
  card-group:
    backgroundColor: "{colors.card-white}"
    textColor: "{colors.ink}"
    rounded: "{rounded.lg}"
  row-item:
    backgroundColor: "{colors.card-white}"
    textColor: "{colors.ink}"
    padding: "11px 16px"
    height: "64px"
  row-item-current:
    backgroundColor: "{colors.action-blue-tint}"
  field:
    backgroundColor: "{colors.raise}"
    textColor: "{colors.ink}"
    rounded: "{rounded.md}"
    height: "52px"
    padding: "0 16px"
  segmented:
    backgroundColor: "{colors.press}"
    rounded: "{rounded.md}"
    padding: "3px"
  home-card:
    backgroundColor: "{colors.card-white}"
    rounded: "{rounded.xl}"
    padding: "16px"
  sheet:
    backgroundColor: "{colors.card-white}"
    rounded: "{rounded.sheet}"
    padding: "0 20px 20px"
  tabbar:
    backgroundColor: "{colors.concrete}"
    height: "64px"
  grade-card:
    backgroundColor: "{colors.card-white}"
    rounded: "{rounded.xl}"
    padding: "16px"
    typography: "{typography.display}"
---

# Design System: eCampus mobile

## Overview

**Creative North Star: "Béton et verre"**

Un outil calme comme une salle de cours du plateau de Saclay : un fond béton chaud (#eceae6), des cartes blanches à grands rayons, deux cartes en tête pour ce qui compte maintenant (le prochain devoir, le prochain cours), et un seul bleu (#2450b8) réservé à l'action, à la sélection et à l'onglet actif. L'interface se lit en deux secondes : l'échéance la plus proche, puis le prochain cours, puis la liste. Le thème sombre est un graphite chaud, jamais un noir bleuté.

Le système refuse le tableau de bord sombre à pastilles de couleur par catégorie : la couleur dit l'état (en retard, bientôt, rendu), jamais la matière. Il s'inspire d'Apple pour la fluidité et la retenue sans copier le costume iOS : retour système, onglets en bas, repères Android. Une seule famille de caractères, Figtree, chiffres tabulaires. Le contenu reste le décor ; les ombres sont rares et douces.

**Key Characteristics:**
- Béton chaud, cartes blanches, une encre presque noire (#1c1d1f).
- Un seul bleu d'action ; l'ambre dit « bientôt », le rouge « en retard », le vert « rendu ».
- Verre dépoli (flou 20px) réservé aux barres fixées (onglets, barre d'action).
- Mouvement à ressort amorti, sans rebond ; en mouvement réduit, des fondus seulement.
- Icônes dessinées maison, trait de 1,7 arrondi, pleines quand elles sont actives.
- Cibles tactiles de 44 px minimum ; thème clair et sombre.

## Colors

Un béton neutre chaud porte des cartes blanches ; le bleu d'action est la seule teinte de marque, les trois couleurs d'état sont fonctionnelles.

### Primary
- **Bleu d'action** (#2450b8, `--ac` et `--pri`) : boutons principaux, interrupteurs actifs, jour choisi, onglet actif, liens, anneau de focus. Sa teinte (#e1e7f5, `--acbg`) marque la ligne courante, les icônes des cartes d'accueil et les étiquettes DS et Soutenance. En sombre, le texte d'action passe à #8aa6f5 et le fond plein à #3563d6.

### Neutral
- **Béton** (#eceae6, `--bg`) : fond de l'application. Rail de tablette #e5e2dd, surface relevée #f3f1ee, appui #e9e6e1.
- **Carte blanche** (#ffffff, `--surf`) : groupes de lignes, panneaux, feuilles.
- **Encre** (#1c1d1f, `--tx`) : texte et filtre actif. Encre secondaire #66625c (`--mu`), tertiaire #625e58 (`--mu2`).
- **Filets** (#e4e1dc, #d4d0c9) : séparateurs décalés de 16px, jamais pleine largeur.
- **Graphite** (sombre : fond #121211, carte #1d1c1a, relevé #252422, encre #efede9).

### Status
- **Rouge retard** (#c2342a, sombre #ff8378), fond #f9e4e1 : en retard, erreur, pastille de la barre d'onglets, déconnexion.
- **Ambre bientôt** (#95560d, sombre #eaae62), fond #f6e9d6 : échéance proche, brouillon, avertissement.
- **Vert rendu** (#1f7a4d, sombre #74d3a0), fond #e0f0e6 : rendu, hors ligne disponible, ajout.
- **Notes** : une moyenne ou une note sous 10 passe en rouge, toujours accompagnée de la mention « Sous 10 » ; au-dessus, l'encre normale (pas d'ambre : une note n'est pas une échéance). « Nouveau » prend la teinte bleue des étiquettes DS.
- **Pastilles de fichiers** (`--ft-*`, neuf teintes : doc, pdf, ppt, xls, zip, img, txt, code, média) : tuiles pleines à lettre blanche, identiques dans les deux thèmes.

### Named Rules
**The One Blue Rule.** Le bleu #2450b8 est la seule teinte qui invite à agir ; il ne sert jamais à décorer ni à distinguer un cours.
**The State Not Category Rule.** La couleur code un état (retard, bientôt, rendu), jamais une matière ou un cours. Les points de l'agenda suivent le même code (retard, épreuve en encre, cours en gris, devoir en bleu).

## Typography

**Famille unique :** Figtree Variable (embarquée), repli système. Chiffres tabulaires sur tout le corps. Une seule famille, la hiérarchie vient de la graisse (550 à 750) et de la taille, avec un interlettrage serré sur les grands titres.

### Hierarchy
- **Display** (750, 32px, 1.1, -0.025em) : grand titre « À rendre » de l'accueil.
- **Headline** (750, 28px, 1.15, -0.025em) : titre de page et de fiche.
- **Title** (700, 19px, 1.25, -0.015em) : devoir ou cours d'une carte d'accueil (18px quand les deux cartes sont côte à côte). Les titres de feuille font 22px.
- **Count** (750, 30px, 1, -0.03em) : décompte de la carte du devoir, ambre ou rouge selon l'urgence ; l'heure du cours en 26px.
- **Body** (400-600, 16px, 1.45) : lignes de liste (600), texte courant ; prose limitée à 66ch.
- **Section** (700, 17px, 1.25, -0.01em, encre) : titres de groupe de liste, sections d'une fiche, groupes des réglages ; toujours plus grands que les titres de ligne (16px, 600) qu'ils annoncent, avec le compte en 15px gris.
- **Label** (600-650, 14px) : sous-titres, méta ; pastilles d'état à 13px, onglets à 12px.

## Layout

Pensé pour le téléphone d'abord (environ 360 x 780). Un seul flux vertical ; les groupes sont des cartes à 12px de la marge ; en-têtes de groupe en retrait de 28px, alignés sur le texte des lignes (12 + 16px). Les écrans défilent sous une barre d'application collante de 56px et au-dessus d'une barre d'onglets de 64px.

- **Téléphone** (jusqu'à 599px) : cinq onglets en bas (quatre si les notes sont hors de portée), pager horizontal à accroche entre les vues, détail en plein écran.
- **Tablette portrait** (600 à 860px) : même mise en page, centrée sur une colonne de 640px.
- **Tablette paysage et PC** (861px et plus) : rail de 240px (76px entre 861 et 1100px), liste de 340 à 440px, détail à droite sur fond carte ; plus d'onglets en bas.
- **Rythme** : 4, 8, 12, 16, 20 et 32px ; lignes de liste de 64px minimum.

## Elevation & Depth

Presque plat : la profondeur vient d'abord du ton (béton, carte blanche, relevé) puis de deux matières seulement.

**Shadow Vocabulary**
- **Cartes d'accueil** : blanches et opaques, `0 1px 2px rgba(28,29,31,.05), 0 12px 32px -14px rgba(28,29,31,.22)` (`--shadow`).
- **Barres basses** (onglets, barre d'action) : fond béton à 82%, flou 20px saturé à 170%, filet haut.
- **Message court** (toast) : `0 10px 30px rgb(0 0 0 / .25)`.
- En sombre, les cartes se détachent par un filet intérieur d'1px plutôt que par une ombre.

### Named Rules
**The Glass Is Rare Rule.** Le verre ne sert qu'aux barres fixées (onglets, barre d'action) ; une carte de contenu est toujours blanche et opaque. Sous « transparence réduite » ou contraste élevé, le verre devient une surface pleine.

## Shapes

Grands rayons doux, cohérents avec les cartes d'un salon : cartes et panneaux 18px, cartes d'accueil 22px, feuilles 24px en haut, boutons et champs 14px, pastilles de filtre et d'onglet en pilule, pastilles d'état 8px (6px en petit). Aucun trait épais ; les contours sont des filets d'1 à 1,5px en ombre intérieure.

## Components

### Buttons
Pleins et francs, 48px de haut, rayon 14px, graisse 650. **Principal** : fond bleu, texte blanc, « Voir ce devoir » dans la carte du devoir. **Secondaire** : carte blanche avec filet intérieur #d4d0c9. **Danger** : fond rouge. Appui : léger rétrécissement (0,98) et assombrissement ; désactivé à 50%. Variante `sm` de 40px. Le bouton texte (`tbtn`) est bleu, 44px de haut.

### Chips
Filtres de cours : pilule blanche de 40px avec filet ; actif en encre pleine, texte béton, sans point de couleur. Pastilles d'état : 28px, rayon 8px, fond teinté et texte de la couleur d'état ; brouillon en contour ambre.

### Cards / Containers
Le groupe est une carte blanche à 18px de rayon qui contient des lignes séparées par un filet décalé. Le panneau de fiche est une carte blanche à 16px de remplissage. Pas de carte imbriquée dans une carte.

### Row Items
Ligne de 64px minimum : titre 600 sur 2 lignes maximum, sous-titre gris, échéance à droite (rouge ou ambre selon l'état), chevron gris ; la ligne courante prend la teinte bleue.

### Inputs
Champ de 52px, fond relevé, filet intérieur d'1px ; focus : filet bleu de 1,5px. Zone de note à rayon 16px, taille automatique.

### Navigation
Barre d'onglets de 64px, cinq entrées (À rendre, Cours, Agenda, Notes, Annonces ; Notes absent quand le bulletin est hors de portée), icône dans une pilule de 56 x 30, active en bleu avec icône pleine, pastille rouge de retard, pastille bleue du nombre de notes nouvelles. Les barres d'application restent collées en haut sur tous les écrans ; sur l'accueil, le grand titre défile et une barre compacte (titre 19px, recherche, réglages) prend sa place en haut dès qu'il sort de l'écran. La touche Retour d'Android remonte un niveau à la fois : feuille ouverte, recherche, fiche, onglet, puis seulement l'accueil quitte l'appli. Sur grand écran : rail à gauche, entrée active en carte blanche avec texte bleu. Ouvrir une fiche la fait arriver de la droite pendant que la liste recule de 25% et s'assombrit (0,42s) ; le retour refait le même chemin (0,34s). Changer d'onglet ou de thème est un fondu de 0,24s, l'ancienne image restant opaque dessous.

### Signature Component : les deux cartes d'accueil
Deux cartes blanches de même gabarit (22px de rayon, 16px de marge intérieure, 176px de haut minimum) en tête de l'accueil, empilées sur téléphone, côte à côte de 600 à 860px, empilées dans la colonne de liste au-delà. **Devoir** : tuile bleue à icône d'envoi, « À rendre », titre, décompte, cours et échéance, puis deux boutons, « Voir ce devoir » (principal) et « Voir la liste » (secondaire, fait défiler jusqu'à la liste). **Cours** : tuile bleue à icône d'agenda, « Prochain cours » (ou « Cours en cours »), matière, heure de début en grand, horaire, type, salle et enseignant, puis « Voir l'agenda » ; toute la carte ouvre l'Agenda sur le jour du cours. Le devoir de la carte n'est pas répété dans la liste ; quand sa fiche est ouverte sur tablette, la carte porte un anneau bleu de 2px. Sur grand écran, la liste est déjà visible : pas de « Voir la liste », et plus aucun bouton (ni hauteur réservée) quand la fiche du devoir est déjà ouverte à droite.

### Notes (bulletin ScoDoc)
Carte de la moyenne générale au gabarit des cartes d'accueil : moyenne en 32px, « Rang dans la promo » à droite en 26px, ligne « Bulletin ScoDoc · mis à jour … » dessous. Compétences en lignes (moyenne à droite, « promo » en gris), ressources et SAÉ en lignes dépliables dont les évaluations s'ouvrent sur fond relevé, décalées de 28px ; une mention (Absent, Excusé) est une pastille, une évaluation sans note dit « Pas de note » en gris. Une ressource qui contient une note nouvelle est dépliée d'office. Une légende en 13px explique « promo » et « moyenne indicative » en bas de l'écran.

### Mouvement
Une seule courbe pour les déplacements, `--spring` (cubic-bezier(.32,.72,0,1), ressort amorti critique, sans rebond). Feuilles : entrée par le bas en 0,44s, sortie par le même chemin en 0,26s accélérée, depuis la position affichée (doigt lâché compris, l'élan projeté décide de la fermeture). Pastille des contrôles segmentés : glissement de 0,36s. Retour tactile dès l'appui : rétrécissement de 0,98 à 0,985 et teinte. L'icône d'onglet qui devient active se resserre puis revient (0,42s). Sous `prefers-reduced-motion` : aucun déplacement ni mise à l'échelle, des fondus de 0,18 à 0,2s, les changements de couleur restent.

### Segmented control et interrupteur
Rail gris (`--press`) avec pastille blanche qui glisse ; interrupteur 51 x 31 qui devient bleu quand il est actif.

## Do's and Don'ts

### Do:
- **Do** réserver #2450b8 à l'action, à la sélection et à l'onglet actif.
- **Do** coder la couleur par l'état : ambre #95560d pour « bientôt », rouge #c2342a pour « en retard », vert #1f7a4d pour « rendu ».
- **Do** garder des cibles d'au moins 44px et des lignes de liste de 64px.
- **Do** dessiner les icônes sur grille de 24, trait de 1,7 arrondi, variante pleine pour l'état actif.
- **Do** séparer les lignes par un filet décalé de 16px sur une carte blanche à 18px de rayon.
- **Do** donner au thème sombre un graphite chaud (#121211) et remplacer les ombres par un filet intérieur.
- **Do** rendre le verre en surface pleine sous `prefers-reduced-transparency` ou `prefers-contrast: more`.
- **Do** faire sortir un élément par le chemin de son entrée, depuis sa position affichée.

### Don't:
- **Don't** colorer un cours, une matière ou une catégorie : pas de pastilles de couleur par cours.
- **Don't** utiliser un second bleu, un dégradé de marque ni un noir bleuté.
- **Don't** appliquer le verre à une carte de contenu ou en empiler deux.
- **Don't** introduire une deuxième famille de caractères ; la hiérarchie passe par la graisse et la taille.
- **Don't** imiter l'identité visuelle de l'Université Paris-Saclay ni de Moodle.
- **Don't** utiliser de glyphes de texte à la place des icônes dessinées.
- **Don't** faire rebondir une animation que rien n'a lancée avec élan, ni faire attendre une animation avant de rendre la main.
