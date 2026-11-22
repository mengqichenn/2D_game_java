# EPITECH Night Escape — UML final et choix de conception

Version de rendu (22 nov. 2026). Les diagrammes sont en Mermaid : GitHub les affiche directement.
Ils montrent l'architecture et les classes clés, pas chaque méthode (voir la Javadoc pour le détail).

## 1. Vue d'ensemble : MVC

Règle d'or : **le modèle n'importe rien de libGDX**. Seul le paquet `screens` connaît libGDX.

```mermaid
flowchart LR
  Joueur((Joueur)) -->|touches| C[GameController]
  C -->|demande| M[GameManager<br/>modèle]
  M -->|réponse| C
  C -->|met à jour| V[Vues<br/>RoomView, DialogueBox, HudClock…]
  V -->|lit sans modifier| M
  L[*Layout<br/>données de salle] --> V
  L --> C
```

| Rôle | Classes | libGDX ? |
|---|---|---|
| Modèle | `GameManager`, `GameClock`, quêtes, salles du monde, PNJ, objets, mini-jeux | Non (testé avec JUnit) |
| Contrôleur | `GameController` (clavier → modèle) | Oui |
| Vue | `GameScreen`, `RoomView`, `PlayerView`, `DialogueBox`, `HudClock`, `InventoryView`, `QuestLogView`… | Oui |
| Données d'affichage | `RoomLayout` et une classe `*Layout` par salle (fond, collisions, sorties, PNJ) | Oui |

## 2. Le monde : salles polymorphes

Chaque salle est une classe. Les actions possibles sont déclarées par la salle (`InteractionType`), le manager demande `room.allows(...)` au lieu de tester un nom.

```mermaid
classDiagram
  direction TB
  class Room {
    -String id
    -int floor
    +getInteractions() List~InteractionType~
    +allows(InteractionType) boolean
    +onTimeChanged(int)
  }
  class CorridorRoom { <<abstract>> }
  class InteractiveRoom { <<abstract>> +getInteractions()* }
  Room <|-- CorridorRoom
  Room <|-- InteractiveRoom
  Room <|-- BasementRoom
  CorridorRoom <|-- Corridor4Room
  CorridorRoom <|-- Corridor5Room
  InteractiveRoom <|-- OpenSpaceRoom
  InteractiveRoom <|-- FoyerRoom
  InteractiveRoom <|-- HubRoom
  InteractiveRoom <|-- MeetupRoom
  InteractiveRoom <|-- AdrienOfficeRoom
  InteractiveRoom <|-- TvRoom
  InteractiveRoom <|-- TolkienRoom
  InteractiveRoom <|-- OpenspaceMscRoom
  class InteractionType {
    <<enumeration>>
    TALK
    READ_MAP
    TAKE_MASTER_KEY
    TAKE_CANDY
    TAKE_CAKE
    USE_TERMINAL
    READ_ACTIVITY_LOGS
    USE_MEETUP_PC
  }
  Room ..> InteractionType
  class Door { +canPass(Player) boolean }
  class SecurityDoor
  Door <|-- SecurityDoor
  Room *-- Door
  class Building { +getRoom(String) Room }
  Building *-- Room
  class RoomFactory { +createBuilding() Building }
  RoomFactory ..> Building
```

**11 salles** : étage 0 (open space) ; étage 4 (couloir, Foyer, hub, Meetup) ; étage 5 (couloir, bureau d'Adrien, salle TV, Tolkien, **salle LAN « Openspace MSC »**) ; sous-sol.

Nouveauté du 22 nov. : `OpenspaceMscRoom` (TALK uniquement). Sa porte, depuis le couloir 5, exige la `MasterKey` ; l'équipe (Christophe, Mengqi, Meryeme, Léa) y apparaît en caméos.

## 3. Les personnages (polymorphisme)

```mermaid
classDiagram
  direction TB
  class Character { <<abstract>> #name #x #y #speed }
  class Player
  class Npc { <<abstract>> +interact(Player)* +getLastLines()* List~String~ }
  Character <|-- Player
  Character <|-- Npc
  Npc <|-- OrganizerNpc
  Npc <|-- LogisticsNpc
  Npc <|-- DirectorNpc
  Npc <|-- AdminNpc
  Npc <|-- PrankNpc
  Npc <|-- CaptiveNpc
  Npc <|-- AntagonistNpc
  Npc <|-- CameoNpc
```

| PNJ | Rôle dans le jeu |
|---|---|
| Bart (`OrganizerNpc`) | Échange le gâteau contre le badge ; donne des indices |
| Tara (`LogisticsNpc`) | Accueil, terminal à réparer |
| Adrien (`DirectorNpc`) | Part 40 min, laisse la clé maître |
| Pascal (`AdminNpc`) | Mot MORDOR, déverrouille le sous-sol |
| Thomas & Kylian (`PrankNpc`) | Bug de code, easter egg |
| Pon (`CaptiveNpc`), Hugo (`AntagonistNpc`) | Fin du jeu |
| Équipe (`CameoNpc`) | Caméos dans la salle LAN |

`GameManager.talkTo(NpcId)` parle à n'importe quel PNJ sans savoir lequel : c'est le polymorphisme de `Npc.interact`.

## 4. Quêtes : pattern State

```mermaid
stateDiagram-v2
  direction LR
  [*] --> NotStarted
  NotStarted --> InProgress : start()
  InProgress --> Completed : complete()
  Completed --> [*]
```

9 quêtes enchaînées, chacune avec ses prérequis (`Quest.prerequisites`) :

```mermaid
flowchart LR
  Q1[1 Badge] --> Q2[2 Terminal] --> Q3[3 Clé maître] --> Q4[4 Journaux] --> Q5[5 Diversion] --> Q6[6 Compte Pascal] --> Q7[7 Sous-sol] --> Q8[8 Retrouver Pon] --> Q9[9 Défense finale]
```

`QuestLog` crée les 9 quêtes et donne la quête courante. Le journal de quêtes (touche `J`, `QuestLogView`) affiche son titre et un indice précis.

## 5. Temps : pattern Observer

```mermaid
classDiagram
  class GameClock {
    -int minutesElapsed
    -int deadline = 300
    +spend(ActionCost)
    +addObserver(ClockObserver)
    +isTimeUp() boolean
  }
  class ClockObserver { <<interface>> +onTimeChanged(int) }
  class ActionCost { <<enumeration>> ENTER_ROOM STAIRS TALK QUEST_TALK SEARCH USE_ITEM TERMINAL CODE_BUG DIVERSION HINT PACMAN WAIT FINAL_DEFENSE }
  class TimeEvent { <<enumeration>> GATHERING REMINDER_1 REMINDER_2 DEADLINE }
  GameClock o-- ClockObserver
  GameClock ..> ActionCost
  ClockObserver <|.. Room
  ClockObserver <|.. Npc
  ClockObserver <|.. ReminderNotifier
```

- La partie dure **300 minutes** (19h → minuit). Le temps n'avance que quand le joueur agit.
- **Rassemblement à 21h** (`TimeEvent.GATHERING`, minute 120), rappels à 22h et 22h30.
- Coûts principaux : entrer dans une salle 1, escalier 3, parler 2, quête 5, fouiller 5, terminal 15, bug 15, diversion 10, indice 5. `WAIT` (15) et `PACMAN` (5) existent dans l'énumération mais aucune action du jeu ne les déclenche.
- `GameDurationTest` mesure une partie parfaite et vérifie que le joueur n'attend pas trop avant 21h.

## 6. Patterns utilisés

| Pattern | Où | Pourquoi |
|---|---|---|
| State | Quêtes | Chaque état est une classe, pas de `if (état == …)` |
| Observer | `GameClock` → salles, PNJ, rappels | L'horloge ne connaît pas ses abonnés |
| Factory | `NpcFactory`, `RoomFactory` | Création centralisée (fabriques simples) |
| Command | `commands/` | Actions du joueur (partiellement utilisé) |
| Composite (léger) | `FinalDefenseMiniGame` = 3 épreuves `Trial` | Une épreuve = une question |
| Polymorphisme | `Npc.interact`, `Room.allows`, `Trial.check` | Éviter les `instanceof` et les tests de noms |

**Choix assumé :** pas d'Abstract Factory (une fabrique simple suffit : pas de familles de produits).

## 7. Données d'affichage d'une salle

```mermaid
classDiagram
  class RoomLayout { -background -collisions -exits -npcs -frontLayers }
  class RoomExit { -zone -targetRoom -spawn -requiredItemId }
  class NpcSpot { -npc -zone -sprite }
  class CollisionLayer { +add() +addIf(condition) +blocks() }
  class FrontLayer { -image -depthY }
  RoomLayout *-- RoomExit
  RoomLayout *-- NpcSpot
  RoomLayout *-- CollisionLayer
  RoomLayout *-- FrontLayer
  class OpenspaceMscLayout { +create() RoomLayout$ }
  OpenspaceMscLayout ..> RoomLayout
```

Une salle est une **donnée** : ajouter une salle = une classe `*Layout` + un `case` dans `GameScreen.buildRoom`, sans toucher au contrôleur. Les portes à clé sont une donnée (`RoomExit.requiredItemId`) ; la règle (`GameManager.canEnter`) est dans le modèle.

## 8. Tests

- **Tests JUnit 5** (`./gradlew test`) : le nombre exact est dans le rapport Gradle.
- `FullGameWalkthroughTest` joue les 9 quêtes jusqu'à la victoire, plus la défaite et la fin du temps.
- `RoomPolymorphismTest`, `RoomFactoryTest` (11 salles, portes et clés), `GameManagerTest`, tests de chaque PNJ et quête.
- CI : GitHub Actions + rapport JaCoCo.
- Les vues libGDX se vérifient à la main en jeu ; les règles sont dans le modèle pour rester testables.

## 9. Répartition de l'équipe

| Rôle | Membre | Périmètre |
|---|---|---|
| Dev 1 — Monde et temps | Meryeme | Bâtiment et salles, portes, horloge, `GameManager`, rappels, `Settings`, `Command`, fabriques |
| Dev 2 — Quêtes et objets | Mengqi | Les 9 quêtes (State), indices, `Inventory`, objets et documents |
| Dev 3 — PNJ, mini-jeux et qualité | Léa | Personnages et dialogues, mini-jeux et épreuves, CI GitHub Actions, JaCoCo |
| Dev 4 — Affichage libGDX | Christophe | Tout ce qu'on voit et entend : écrans, vues, salles (`*Layout`), contrôleur, fin du jeu |

Chacun écrit les tests JUnit et la Javadoc de son propre code.

## 10. Limites connues (assumées)

À noter : le menu surligne le bouton survolé et ouvre l'écran `SettingsScreen` (volume, son coupé, plein écran). Les réglages sont partagés par `EscapeGame` (`getSettings()`).


- `GameManager` (~1330 lignes) et `GameController` (~800 lignes) sont trop gros. Piste de découpage : `DialogueManager` (répliques), `EndingScript` (script de fin).
- Le pattern Command est en partie inutilisé.
- Le bonbon du hub est conservé (jeu), du code lié à un ancien usage reste à nettoyer.
- Les rectangles de collision de la salle LAN sont des estimations, réglées à l'œil avec la touche de debug.
- **Son :** deux sons seulement (easter egg du Meetup, message vocal de Pon) ; pas de musique de fond ni de bruitages.

## 11. Historique

La trace de chaque choix (gardé, jeté, pourquoi) est dans `docs/journal-garde-jete.md` ; le scénario et les règles du jeu sont dans le Game Design Document.
