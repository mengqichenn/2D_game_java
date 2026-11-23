# 🌙 EPITECH Night Escape — The Last Commit

[![CI](https://github.com/EpitechMscProPromo2029/T-JAV-501-MPL-5-1-2d_game-2/actions/workflows/ci.yml/badge.svg)](https://github.com/EpitechMscProPromo2029/T-JAV-501-MPL-5-1-2d_game-2/actions/workflows/ci.yml)

Jeu d'évasion (escape game) en 2D, en **Java 21 + libGDX**, dont l'action se passe dans les locaux d'Epitech Montpellier.
Il est 19h : tu as jusqu'à minuit pour mener l'enquête, réunir les indices et défendre ton projet **avant la deadline**.
Chaque action fait avancer l'horloge, donc chaque choix compte.

![Capture d'écran du jeu](docs/images/screenshot.png)

## ▶️ Lancer le jeu

Prérequis : **JDK 21**.

```bash
./gradlew lwjgl3:run
```

## 🎮 Commandes

| Touche | Action |
|---|---|
| `W` `A` `S` `D` (ZQSD sur AZERTY) | Se déplacer |
| `E` | Interagir / parler / passer à la ligne suivante |
| `I` | Ouvrir / fermer l'inventaire |
| `J` | Ouvrir / fermer le journal de quêtes |
| `Entrée` | Valider |
| `Échap` ou `F2` | Fermer une fenêtre (terminal, mini-jeu, carte de Tolkien, journal) |
| `F1` | Afficher / masquer les zones de collision (outil de réglage pour les développeurs) |
| `Échap` | Dans les Réglages : retour au menu. Il ne ferme plus le jeu : on quitte en fermant la fenêtre |
| Souris | Menu : cliquer sur Jouer, Réglages ou Quitter (le bouton survolé est surligné) |
| `↑` `↓` `←` `→` `Entrée` | Écran Réglages : choisir une ligne, régler le volume, activer son coupé / plein écran |

## 🧭 Le jeu en bref

- **9 quêtes enchaînées** : badge de bénévole → terminal → clé maître → journaux d'activité → diversion → compte de Pascal → accès au sous-sol → retrouver Pon → défense finale.
- **Une horloge de 300 minutes** (19h → 00h). Le temps n'avance que quand tu agis (`ActionCost`) : entrer dans une salle, parler, fouiller, réparer un terminal…
- **Des PNJ vivants** : leur position dépend de l'heure (à 21h, l'équipe se rassemble dans la salle de réunion).
- **Une salle LAN secrète** (« Openspace MSC », 5e étage) : une porte à clé maître, où l'équipe apparaît en caméos.
- **Des mini-jeux** : terminal à réparer, bug de code à corriger, défense finale.
- **Des indices** : Bart peut te donner un coup de pouce (au prix de quelques minutes).

## 🏗️ Architecture (MVC)

Le projet respecte l'orienté objet et sépare strictement la logique du jeu de l'affichage.

```
core/src/main/java/com/epitech/nightescape/
├── entities/    Player, PNJ (Npc et ses sous-classes : AdminNpc, DirectorNpc, …)
├── game/        Modèle : GameManager (état du jeu), GameClock, TimeEvent, ActionCost
├── quests/      Quêtes (pattern State : NotStarted → InProgress → Completed)
├── world/       Bâtiment, salles (Room → CorridorRoom / InteractiveRoom → une classe par salle), portes, escaliers
├── items/       Objets et inventaire
├── minigames/   Mini-jeux (terminal, bug de code, défense finale)
├── commands/    Actions du joueur (pattern Command)
├── factories/   NpcFactory, RoomFactory (pattern Factory)
└── screens/     Vue + contrôleur libGDX (seul paquet qui importe libGDX)
```

- **Modèle** : `GameManager` décide de tout (c'est lui qui sait où est chaque PNJ). Il ne dépend pas de libGDX, donc il se teste sans écran.
- **Contrôleur** : `GameController` lit les touches et transmet au modèle.
- **Vue** : `GameScreen`, `RoomView`, `*Layout`… ne font que dessiner.

### Patterns de conception utilisés

| Pattern | Où |
|---|---|
| **State** | Les quêtes (`NotStarted`, `InProgress`, `Completed`) |
| **Observer** | `GameClock` prévient les `ClockObserver` (salles, PNJ, rappels) |
| **Command** | Package `commands/` |
| **Factory** | `NpcFactory`, `RoomFactory` |
| **Composite (léger)** | Défense finale |
| **Polymorphisme / héritage** | `Npc.interact`, `Room.allows(...)`, une classe par salle |

## ✅ Tests, couverture et intégration continue

```bash
./gradlew test jacocoTestReport
```

- Tests unitaires **JUnit 5** de la logique du jeu (entités, quêtes, horloge, salles, parcours complet du jeu).
- `GameDurationTest` mesure la durée d'une partie parfaite et vérifie que le joueur n'attend pas trop avant le rassemblement de 21h (`TimeEvent.GATHERING`).
- Rapport de couverture **JaCoCo** : `core/build/reports/jacoco/test/html/index.html`.
- **GitHub Actions** (`.github/workflows/ci.yml`) lance les tests et publie le rapport à chaque push et pull request.

## 📚 Documentation

- Javadoc en français sur les classes et méthodes publiques.
- [Game Design Document (GDD)](docs/gdd.md) : vision, scénario, quêtes, personnages, monde, interface
- [Diagramme UML et choix de conception](docs/uml-escape-game.md)
- [Journal de bord : ce qu'on a gardé, jeté, modifié](docs/journal-garde-jete.md)

## 👥 Équipe Epic Tech

Meryeme, Mengqi, Léa et Christophe (affichage libGDX).

## 🤖 Usage de l'IA

Nous avons utilisé des assistants IA : ChatGPT pour générer les décors, sprites et interfaces ; Claude comme aide (explications, relecture, tests, documents). Les choix de conception, le code intégré et leur compréhension restent ceux de l'équipe. Le journal de bord trace ce qui a été gardé ou rejeté.

## ⚠️ Limites connues

- `GameManager` (~1330 lignes) et `GameController` (~800 lignes) sont trop gros. Piste : extraire un `DialogueManager` et un `EndingScript`.
- Le pattern Command (`commands/`) n'est utilisé qu'en partie.
- Pas de musique de fond ni de bruitages (deux sons seulement : easter egg du Meetup et message vocal de Pon), faute de temps (les réglages de volume sont prêts pour les ajouter).
- Le bonbon du hub est ramassable mais ne sert plus à une quête.
- Les zones de collision sont réglées à l'œil (touche `F1` pour les vérifier) : un sprite peut parfois chevaucher un meuble.
