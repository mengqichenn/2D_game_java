# EPITECH Night Escape — The Last Commit

**Game Design Document** · Équipe Epic Tech · 2026-11-22

## 1. Vision

**EPITECH Night Escape — The Last Commit** est un escape-game 2D en vue de dessus, jouable au clavier, qui se déroule dans les locaux d'Epitech Montpellier pendant une nuit de 300 minutes (de 19h à minuit).

- **Pitch :** le joueur est un étudiant enfermé à l'école la nuit ; il doit enchaîner neuf quêtes, résoudre des énigmes et défendre le dernier commit avant minuit.
- **Genre :** escape-game / aventure narrative en 2D, exploration de salles, dialogues avec des PNJ, inventaire.
- **Cible :** étudiants et équipe pédagogique d'Epitech ; partie courte, lisible, sans prérequis.
- **Plateforme :** PC (Windows, macOS, Linux), clavier uniquement.
- **Technologie :** Java 21, libGDX, Gradle, JUnit 5 ; architecture MVC et orientée objet.
- **Équipe Epic Tech :** Christophe Malet (affichage libGDX), Meryeme, Mengqi, Léa.

## 2. Scénario

Pon, un étudiant, a disparu la nuit de Halloween ; Hugo, le responsable technique, prétend qu'il est rentré chez lui, mais le joueur va découvrir qu'il est enfermé au sous-sol.

**Contexte.** Le projet de l'école a été rendu avec du code non testé. Hugo, qui supervisait, connaissait les problèmes et n'a rien dit pour tenir les délais. Une mauvaise configuration verrouille des portes et bloque le système d'administration. Pon descend au sous-sol pour comprendre ; Hugo l'y rejoint, une dispute éclate, et il le laisse enfermé dans la zone technique.

**Déroulé en 7 phases :**

1. **Foyer — le badge disparu.** Bart prépare la soirée et a trouvé le badge de Pon près d'une porte de service. Il échange le badge de bénévole contre un gâteau.
2. **Hub — le terminal de Tara.** Tara demande de réparer son terminal ; pendant ce temps Adrien quitte son bureau.
3. **Salle TV — les journaux.** Avec la MasterKey prise chez Adrien, le joueur lit des journaux d'activité qui accusent Hugo.
4. **Meetup — le bug de Thomas et Kylian.** Corriger le bug sur le PC déclenche une diversion et donne un fichier de diagnostic.
5. **Salle Tolkien — le compte de Pascal.** Une énigme sur la carte de la Terre du Milieu donne le mot de passe qui débloque l'accès administrateur.
6. **21h — le rassemblement.** Tout le monde va au Meetup, les couloirs se vident, le sous-sol devient accessible.
7. **Sous-sol — la confrontation.** Hugo et Pon : le joueur affronte la défense finale, trois épreuves de programmation.

**Deux fins :**

- **Victoire** (3 bonnes réponses) : Pon est libéré, il témoigne, Hugo avoue.
- **Game over** (une mauvaise réponse, ou le temps écoulé) : le verrouillage reste actif, le joueur et Pon sont bloqués.

La règle d'écriture : le joueur ne retrouve pas seulement Pon, il comprend ce qui s'est passé pendant la nuit du dernier commit.

## 3. Boucle de jeu et mécaniques

Chaque action coûte des minutes sur une horloge de 300 minutes (19h à minuit) : le joueur doit enchaîner ses neuf quêtes avant la fin de la nuit, sinon c'est le game over.

| Mécanique | Règle | Classe |
|---|---|---|
| Horloge | 300 minutes, de 19h00 à minuit ; chaque action dépense du temps | `GameClock`, `ActionCost` |
| Changer de salle | 1 minute ; l'escalier couloir 4 ↔ couloir 5 : 3 minutes | `GameManager.enterRoom` |
| Mini-jeux | terminal 15 min, bug 15 min, diversion 10 min | `ActionCost` |
| Lire la carte de Tolkien | 5 minutes, une seule fois | `GameManager.readMap` |
| Rassemblement | à partir de 21h (minute 120), Tara et Adrien vont au Meetup ; Bart et Pascal aussi une fois le compte de Pascal restauré | `TimeEvent.GATHERING` |
| Rappels | messages de l'organisation à 22h et 22h30, affichés 6 secondes | `ReminderNotifier`, `HudClock` |
| Portes à objet | une sortie peut exiger un objet (badge, MasterKey) | `RoomExit.requiredItemId` |
| Indices | le journal de quêtes (J) est gratuit ; Bart donne un indice sur trois niveaux (vague, précis, action) | `QuestLog`, `HintLevel` |
| État de la partie | en cours, victoire ou game over | `GameStatus` |

Le rythme a été réglé après des essais : le rassemblement est passé de 23h à 21h parce que les testeurs attendaient trop. `GameDurationTest` mesure une partie parfaite et vérifie qu'on n'attend pas trop avant le rassemblement.

## 4. Les 9 quêtes

Les quêtes sont linéaires : chacune exige que la précédente soit terminée (pattern State : non commencée, en cours, terminée).

| # | Quête | Lieu | Condition de réussite | Récompense |
|---|---|---|---|---|
| 1 | Obtenir le badge (`VolunteerBadgeQuest`) | Open space, Foyer | Donner le gâteau à Bart | `VolunteerBadge`, `StudentBadge` de Pon |
| 2 | Réparer le terminal (`TerminalQuest`) | Hub | Réussir le mini-jeu `ls`, `cat`, `grep` ; Adrien quitte son bureau 40 minutes | `TerminalHistory` |
| 3 | Récupérer la MasterKey (`MasterKeyQuest`) | Bureau d'Adrien | Fouiller pendant qu'Adrien est absent | `MasterKey` |
| 4 | Examiner les journaux (`ActivityLogsQuest`) | Salle TV | Lire les fichiers d'activité | `LogFile` |
| 5 | Aider Thomas et Kylian (`DiversionQuest`) | Meetup | Corriger le bug sur le PC ; la diversion se lance toute seule | `DiagnosticFile` |
| 6 | Compte de Pascal (`PascalAccountQuest`) | Salle Tolkien | Résoudre l'énigme de la carte (réponse MORDOR) et taper le mot | `PasswordNote` |
| 7 | Descendre au sous-sol (`BasementAccessQuest`) | Couloir 4 | Attendre 21h, puis passer la porte de sécurité | Accès à la zone technique |
| 8 | Retrouver Pon (`FindPonQuest`) | Sous-sol | Fouiller l'espace de travail de Pon | `ProjectCopy`, `ErrorFile`, `PonNotes`, `VoiceMessage` |
| 9 | Défense finale (`FinalDefenseQuest`) | Sous-sol | Réussir les trois épreuves devant Hugo | Victoire ou game over |

## 5. Personnages

Chaque personnage non joueur est une sous-classe de `Npc` : le jeu les fait parler par la même méthode, chacun répond à sa façon (polymorphisme).

| Personnage | Rôle dans l'histoire | Fonction dans le jeu | Classe |
|---|---|---|---|
| Joueur | Étudiant qui aide aux préparatifs | Personnage principal, déplacé au clavier | `Player` |
| Bart | Organisateur du Foyer | Donne le badge, puis des indices | `OrganizerNpc` |
| Adrien | Responsable du bureau | Quitte son bureau 40 minutes : on y prend la MasterKey | `DirectorNpc` |
| Tara | Responsable de la logistique | Accueille le joueur, donne la quête du terminal au Hub | `LogisticsNpc` |
| Thomas et Kylian | Organisateurs de l'activité Halloween | Donnent la quête du bug et le fichier de diagnostic | `PrankNpc` |
| Pascal | Responsable administratif | Son compte bloqué empêche d'ouvrir le sous-sol | `AdminNpc` |
| Pon | Étudiant disparu | À retrouver et libérer ; témoigne contre Hugo | `CaptiveNpc` |
| Hugo | Responsable technique | Antagoniste : confrontation et défense finale | `AntagonistNpc` |
| Christophe, Mengqi, Meryeme, Léa | L'équipe du projet | Apparitions bonus (caméos) dans la salle LAN | `CameoNpc` |

Où se trouve un personnage à un instant donné est décidé par le modèle (`GameManager.isNpcIn`) : l'affichage ne fait que demander.

## 6. Le monde

Le jeu compte 11 salles : l'open space d'entrée, les étages 4 et 5 (plans réels de l'école) et un sous-sol inventé ; les couloirs relient les salles d'un étage.

*(schéma : plan logique du bâtiment, voir le GDD en ligne)*

L'open space est la salle de départ ; le Hub s'ouvre depuis l'open space avec le badge, la salle TV et la salle LAN avec la MasterKey, la salle Tolkien avec le badge. Le sous-sol (en bleu) est la salle finale. Chaque salle est un objet du modèle (`Room`) associé à une fiche d'affichage (`RoomLayout`) ; les murs et obstacles sont des rectangles de collision.

## 7. Objets et mini-jeux

Les objets servent de clés (portes) ou d'indices (documents) ; les mini-jeux sont des interfaces `MiniGame` qui donnent chacune une épreuve différente.

| Objet | Obtention | Utilisation |
|---|---|---|
| Gâteau (`Cake`) | Grande table de l'open space, après le départ de Tara | Échangé à Bart contre le badge |
| `VolunteerBadge` | Bart | Ouvre le Hub et la salle Tolkien |
| `StudentBadge` de Pon | Donné avec le badge de bénévole | Indice : Bart le montre et parle de Pon |
| `TerminalHistory` | Terminal du Hub | Indice logistique |
| `MasterKey` | Bureau d'Adrien | Ouvre la salle TV et la salle LAN |
| `LogFile` | Salle TV | Journaux qui accusent Hugo |
| `DiagnosticFile` | Thomas et Kylian | Pon, Hugo et le verrouillage |
| `PasswordNote` | Carte de la salle Tolkien | Réponse à saisir pour Pascal |
| `ProjectCopy`, `ErrorFile`, `PonNotes`, `VoiceMessage` | Sous-sol | Preuves de la vérité |

| Mini-jeu | Où | Principe |
|---|---|---|
| Terminal (`TerminalMiniGame`) | Hub | Taper `ls`, `cat` et `grep` pour retrouver une information |
| Bug de code (`CodeBugMiniGame`) | PC du Meetup | Corriger le bug de Thomas et Kylian ; réussir lance la diversion |
| Énigme de la carte | Salle Tolkien | Agrandir la carte (touche E), lire le post-it, taper le mot MORDOR |
| Défense finale (`FinalDefenseMiniGame`) | Sous-sol, grand écran | Trois épreuves à choix numérotés : bug dans une fonction, relations entre classes, gestion d'erreurs |

Un easter egg déclenché par la réussite du bug (Michael Jackson, Hugo change d'image) récompense les curieux sans bloquer la progression.

## 8. Interface et commandes

Tout se joue au clavier ; l'interface reste sobre : l'horloge en haut, une boîte de dialogue en bas, et des fenêtres qui s'ouvrent par-dessus la salle.

| Touche | Action |
|---|---|
| Z, Q, S, D | Déplacer le joueur (lues par position : fonctionne en AZERTY et QWERTY) |
| E | Interagir (porte, objet, PNJ, carte) et passer à la réplique suivante |
| I | Ouvrir / fermer l'inventaire |
| J | Ouvrir / fermer le journal de quêtes : quête en cours et indice précis |
| Entrée | Envoyer une réponse (terminal, bug, défense finale) |
| F2 | Fermer une fenêtre de mini-jeu |
| F1 | Afficher les contours de collision (outil de développement) |
| Échap | Retour au menu depuis les Réglages (plus de fermeture en jeu) |

- **HUD :** horloge `HudClock` (heure de la nuit) et messages de rappel de 6 secondes.
- **Dialogues :** `DialogueBox`, une réplique par appui sur E.
- **Inventaire :** liste en colonnes de six objets, qui reste dans le cadre.
- **Écrans :** menu (trois boutons : Jouer, Réglages, Quitter, surlignés au survol ; l'écran Réglages permet de régler le volume, de couper le son et de passer en plein écran), partie, écran de fin (victoire ou game over) puis retour au menu.

Les vues dessinent seulement : elles lisent le modèle et ne le modifient jamais.

## 9. Direction artistique et son

Le jeu a l'ambiance d'une soirée d'Halloween dans l'école : les vraies salles, redessinées la nuit, avec guirlandes de fantômes, citrouilles et fenêtres sur la lune.

- **Décors :** une image plein écran de 1920 × 1080 par salle, vue de face ; des images de premier plan (tables, chaises) passent devant le joueur pour donner de la profondeur.
- **Personnages :** sprites 2D debout dans leur zone de dialogue ; Pon est teinté en bleu dans sa cellule.
- **Interface :** fenêtres adaptées au décor (le grand écran du sous-sol sert de fenêtre à la défense finale) ; police de l'interface `hud.fnt`.
- **Écrans de fin :** une image pour la victoire (texte vert), une pour le game over (teinte rouge).
- **Plans :** les salles reprennent les plans réels des niveaux 4 et 5 de l'école ; le sous-sol est inventé.
- **Son :** Deux sons seulement : l'easter egg du Meetup et le message vocal de Pon. Pas de musique de fond ni de bruitages : limite connue.
- **Origine des images :** décors, sprites et interfaces ont été générés avec ChatGPT ; l'usage de l'IA est déclaré dans le README et le journal gardé / jeté.

## 10. Architecture et qualité

Le jeu suit le modèle MVC : le modèle décide, le contrôleur lit le clavier, les vues dessinent. Cette séparation, demandée par l'équipe pédagogique, permet de tester toutes les règles en JUnit sans lancer libGDX.

| Rôle | Classes | Règle |
|---|---|---|
| Modèle | `GameManager`, `GameClock`, `QuestLog`, `Npc`, `Room` | Décide de tout, ne connaît pas libGDX |
| Contrôleur | `GameController` | Lit le clavier, appelle le modèle, ne dessine rien |
| Vues | `RoomView`, `PlayerView`, `DialogueBox`, `HudClock`, `QuestLogView` | Dessinent, ne modifient jamais le modèle |
| Données de salle | `RoomLayout` et une classe `*Layout` par salle | Rectangles de collision, sorties, PNJ placés |

**Principes orientés objet, avec la classe qui le prouve :**

- **Héritage :** `Room` → `CorridorRoom` et `InteractiveRoom` → une classe par salle (11 salles).
- **Polymorphisme :** `Npc.interact()` ; `Room.allows(InteractionType)`.
- **Encapsulation :** attributs privés, inventaire en lecture seule.
- **State :** avancement des quêtes (`QuestState`).
- **Observer :** `GameClock` prévient salles, PNJ et rappels (`ClockObserver`).
- **Factory :** `NpcFactory`, `RoomFactory`.
- **Composition :** `GameManager` possède joueur, bâtiment, horloge et journal de quêtes.

**Qualité :** 254 tests JUnit 5 (`./gradlew test`), dont un test qui joue les 9 quêtes de bout en bout ; Javadoc en français ; intégration continue GitHub Actions avec couverture JaCoCo. Le diagramme UML complet est dans `docs/uml-escape-game.md`.

## 11. Équipe, IA et limites connues

Le travail s'est fait en trois semaines, par petites branches fusionnées dans `main` par pull request, après une CI personnelle verte.

| Membre | Contributions principales |
|---|---|
| Christophe Malet (Dev 4) | Dev 4, affichage libGDX : tout ce qu'on voit et entend (salles, déplacement, dialogues, HUD, menu, fin du jeu) |
| Meryeme | Dev 1, monde et temps : bâtiment et salles, horloge, GameManager, portes, rappels |
| Mengqi | Dev 2, quêtes et objets : les 9 quêtes, indices, inventaire, objets et documents |
| Léa | Dev 3, PNJ, mini-jeux et qualité : personnages et dialogues, mini-jeux, CI GitHub Actions et JaCoCo |

**Usage de l'IA.** Autorisé par l'école. ChatGPT a généré décors, sprites et interfaces ; Claude a aidé pour les explications, relectures, tests et documents. Chaque décision est tracée dans `docs/journal-garde-jete.md` (gardé, jeté, édité), et l'équipe sait expliquer chaque classe.

**Limites connues :**

- `GameManager` (~1330 lignes) et `GameController` (~800 lignes) sont trop gros ; pistes de découpage : `DialogueManager`, `EndingScript`, un gestionnaire par fenêtre.
- Le package `commands/` n'est que partiellement utilisé par le jeu.
- Le bonbon du Hub est un décor sans quête.
- Les collisions de la salle LAN ont été réglées à l'œil, avec F1.
- Les vues libGDX sont testées à la main, pas en JUnit.
