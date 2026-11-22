# Journal de bord « gardé / jeté / édité » — EPITECH Night Escape

Demandé par Bart. Pour chaque décision : ce qu'on a gardé, ce qu'on a jeté, et pourquoi.
Ordre chronologique. Comment lire : une ligne = une décision ; la colonne « Gardé » dit ce qui est dans le jeu, « Jeté » ce qu'on a essayé ou écarté. Les lignes marquées *(à confirmer)* viennent de la mémoire de Christophe : l'équipe doit valider.

## 1. Conception (octobre – début novembre)

| Date | Décision | Gardé | Jeté | Pourquoi |
|---|---|---|---|---|
| Oct. | Type de jeu | Escape game 2D sur l'école Epitech Montpellier, de nuit, équipe pédagogique en personnages | Jeu incrémental (idle / clicker) | Scénario validé, plus riche (plans de l'école, PNJ, indices) |
| Oct. | Bibliothèque graphique | libGDX | autres options *(à confirmer)* | Choix du groupe |
| Nov. | Fabriques | `NpcFactory`, `RoomFactory` (fabriques simples) | Abstract Factory, MenuFactory | Pas de familles de produits à créer |
| Nov. | Règle d'architecture | Seul `screens` importe libGDX | libGDX dans le modèle | Le modèle reste testable sans écran |
| Nov. | Patterns | State (quêtes), Observer (`GameClock`), Command, Composite léger (défense finale) | — | Voir `docs/uml-escape-game.md` |
| 4 nov. | Encapsulation de `Hint` | Attributs privés, accessibles par `getLevel()` et `getText()` | Accès direct aux attributs | Protéger l’état de l’indice |
| 5–10 nov. | Contrat des quêtes | `isAvailable()` vérifie l’état et les prérequis ; `start(...)` renvoie un booléen ; récompenses dans une `List<Item>` ; `QuestLog` reçoit le joueur et l’horloge et ne permet qu’une quête active à la fois | Quêtes sans règles communes de disponibilité ni de démarrage | Clarifier le contrat partagé et conserver une progression simple |
| 5 nov | Rythme | Une seule quête active à la fois | Quêtes en parallèle | Décision d'équipe |
| 6 nov | Titre | « Night Escape » | autres titres *(à compléter)* | Sondage Teams |
| 6 nov. | Badges | `VolunteerBadge` et `StudentBadge` ; le `StudentBadge` est une récompense de la quête 1 et Bart remet le `VolunteerBadge` | Confondre le badge reçu de Bart et la récompense de quête | Distinguer l’objet obtenu pendant l’échange de la récompense de quête |
| 7 nov. | `MasterKey` | Récupérée dans le bureau d’Adrien ; elle n’est pas une récompense de `MasterKeyQuest` | Attribuer la clé automatiquement à la fin de la quête | La clé est ramassée dans le monde du jeu |
| 9 nov | Classe `Entity` | Fusion dans `Character` (option B) | Garder `Entity` ; tout supprimer | `Entity` n'avait qu'une fille : couche inutile |

## 2. Organisation Git / CI (5 – 6 nov)

| Date | Décision | Gardé | Jeté | Pourquoi |
|---|---|---|---|---|
| 5 nov | CI | Dépôt école = officiel ; CI sur le dépôt perso (`perso`) | Tout déplacer sur le perso | L'école n'a plus de crédits Actions (croix rouge sur `origin` = normale) |
| 5 nov | Git | Une branche par tâche, `git add` fichier par fichier, PR en français | Commits directs sur `main` | Relecture, pas de fichiers parasites |
| 6 nov | Intégration 1 | Fusion branche par branche, compilation avant push ; PR n°13 (36 commits) | Fusion directe sur `main` | Chaque branche n'apporte que son paquet |
| 6 nov | Classes de Mengqi cassées | Mengqi corrige ses classes ; `Inventory.java` restauré depuis son commit d'origine | Réécrire ses classes à sa place | Chacun défend ses patterns |
| 6 nov | `chore/shared-contracts` | Ignorée | Fusionnée | Erreur d'analyse de l'IA corrigée (elle portait aussi des classes annulées par un revert) |
| 6 nov | Nettoyage des branches | `git branch -d` (refuse si du travail manque) | `-D` forcé | Sécurité |

## 3. Interface et affichage (6 – 14 nov)

| Date | Décision | Gardé | Jeté | Pourquoi |
|---|---|---|---|---|
| 6 nov | Fond du menu | Image finale de Mengqi (décor + titre + boutons dessinés) ; zones de clic dans le code | Sprite sheets en Python (v1, v2), 6 essais ChatGPT, polices Pixelify / Creepster, logos Epitech dessinés par code | Rendu validé par l'équipe ; essais rangés hors dépôt comme preuves |
| 6 nov | Touches | `Keys.W/A/S/D` (= ZQSD sur AZERTY) | `Keys.Z/Q` | libGDX lit la **place** de la touche, pas la lettre |
| 9 nov | Boîte de dialogue | Bleu Epitech, cadre doré, nom, flèche ; `DialogueBox` | Noir transparent | Sondage Teams + maquette de Meryeme |
| 9 nov | Horloge HUD | Police Poppins 48 px + cadre image | Police par défaut agrandie (« bouillie de pixels ») | Lisibilité |
| 9 nov | Cartes des étages | Une image de fond par salle | Cartes Tiled (rendu « trop simple ») | Décision de Christophe après essai ; fichiers `.tmx` gardés comme plans |
| 10 nov | Collisions | `CollisionLayer` (rectangles, axes X/Y séparés = glissement) ; F1 = affichage debug | Collisions testées « à l'aveugle » | On voit où sont les murs |
| 10 nov | Premier gameplay du hub | Zones de porte, ramassage, dialogue avec Bart, horloge reliée à `ActionCost` | Nombres écrits en dur | Première liaison vue ↔ modèle |
| 12 nov | Sprites | Planche v3 de l'héroïne dans la DA de Bart ; tri d'affichage ; calques de premier plan (`FrontLayer`) pour passer derrière les meubles | Planche « chibi » ; réduction à 150 px (flou) ; découpe par rectangles | Cohérence visuelle |
| 12 nov | Décor du Foyer | `foyer.png`, vue de face | 4 essais ChatGPT infidèles, vues de dessus inventées | Aucune IA ne recopie un lieu : une photo à la fois, compromis assumé |
| 12 nov (soir) | Remarque de Bart : séparer vue et modèle | `GameSession` (modèle), `RoomLayout`, `GameController`, `RoomView`, `GameScreen` ; 6 tests | `GameScreen` qui fait tout | Architecture MVC ; refactor écrit par Claude sur autorisation de Christophe, testé par lui |
| 13 nov | Changement de salle | `RoomId` (enum du modèle), `RoomExit`, `enterRoom`, une classe de salle par pièce | Textes `"hub"` / `"open_space"` | Une faute de frappe n'est pas vue par Java |
| 13 nov | Javadoc | 13 fichiers d'affichage + menu, aucun code modifié | — | Demande du sujet |
| 14 nov | Foyer et tables | Bart dans le Foyer ; tables redessinées devant le joueur | Bart dans l'open space (erreur de l'IA) | Fidélité au plan |
| 16 nov | Périmètre des étages | Étages 4 et 5, plus le sous-sol | Étage 3 et ses salles | Réduire le périmètre à réaliser avant la fin du projet, faute de temps pour intégrer et tester un étage supplémentaire |
| 16 nov. | Salle des journaux | Nom usuel « salle TV » ; nom officiel « Kernighan & Ritchie » ; identifiant `tv_room` | Employer uniquement un nom générique ou un identifiant différent | Conserver le nom officiel de la salle tout en gardant un nom usuel clair |

## 4. Règles du jeu (17 – 19 nov)

| Date | Décision | Gardé | Jeté | Pourquoi |
|---|---|---|---|---|
| 14–15 nov. | Disponibilité de `MasterKeyQuest` | Dépend de l’absence d’Adrien et réutilise la même instance de `DirectorNpc` que le reste du jeu | Créer une instance indépendante d’Adrien dans la quête | La disponibilité de la quête doit suivre l’état réel du PNJ |
| 16 nov. | `PasswordNote` et Pascal | Le post-it trouvé sur la carte est un `PasswordNote` ; `restoreAccount(PasswordNote, String)` compare la réponse saisie à `MORDOR` | Garder l’énigme séparée du post-it ou fournir la réponse automatiquement | Le joueur doit trouver le post-it puis saisir la réponse |
| 16 nov. | `DiagnosticFile` | Récompense de `DiversionQuest`, décision prise avec Léa | Fichier sans obtention ni rôle défini | Le diagnostic sert d’indice et participe à la progression vers le sous-sol |
| 17 nov | Parler à Tara avant de sortir | `taraMet` dans le modèle ; le contrôleur bloque la sortie | Règle dans la vue | Le modèle sait, le contrôleur décide |
| 17 nov | Objet de Bart : gâteau | `Cake` ramassable dans l'open space, après le départ de Tara (`isCakeAvailable`) | Bonbon d'Adrien comme objet d'échange | Évite un blocage à la porte du hub |
| 17 nov | Badge exigé à la porte du hub | Donnée `RoomExit` + règle déjà testée | `if` dans le contrôleur | Les salles sont des données |
| 17 nov | Mur de Tara | `CollisionLayer.addIf(condition, …)` relu à chaque appel | Mur fixe ; booléen copié | Une seule source de vérité (`isNpcIn`) |
| 17 nov | Pascal : mot MORDOR | Modèle `restoreAccount` + saisie dans le contrôleur | Saisie par touches physiques QWERTY | Défaut AZERTY connu, corrigé plus tard |
| 17–19 nov. | Branchement des premières quêtes | Démarrage des quêtes relié aux interactions avec Bart et Tara ; intégration du terminal de Tara | Déclencheurs de quête indépendants du déroulement joué | Faire correspondre la progression des quêtes aux interactions du scénario |
| 18–19 nov. | Fin de `DiversionQuest` | Le bug se joue sur le PC ; Thomas et Kylian donnent le diagnostic après sa réussite ; la diversion devient un easter egg automatique | Terminer la quête en récupérant le diagnostic sur le PC pendant la diversion | Le diagnostic est remis après la réussite du mini-jeu |
| 17 nov | Traces de l'IA dans les images | Documenter (deux images portent une étiquette C2PA « Claude ») | Effacer les métadonnées pour cacher | L'école autorise l'IA : on documente |
| 19 nov | Remarques du jury | Polymorphisme des salles : `Room` → `CorridorRoom` / `InteractiveRoom` → une classe par salle ; `InteractionType` + `allows()` ; classes d'affichage renommées `*Layout` ; `Room.search()` et code mort retirés | `HubRoom` d'affichage qui « hérite » sans polymorphisme ; Abstract Factory (trop lourd) | Réponse directe au jury ; 161 tests verts |

## 5. Fin du jeu (20 nov)

| Date | Décision | Gardé | Jeté | Pourquoi |
|---|---|---|---|---|
| 20 nov | Fin | Victoire (Pon libéré, dialogues, écran VICTOIRE) et défaite (réplique de Hugo, GAME OVER) ; `EndScreen`, `freePon()` dans le modèle | Fin sans dialogue | La fin doit raconter l'histoire |
| 20 nov | Images de fin | ChatGPT « edit the attached image » sur le sous-sol d'origine | Retouches Python ; images au décor différent | Fidélité |
| 20 nov | Découpage | PR 4a (modèle + tests), PR 4b (contrôleur + vue) | Une grosse PR | PR relisibles |

## 6. Rythme, tests et finitions (21 – 22 nov)

| Date | Décision | Gardé | Jeté | Pourquoi |
|---|---|---|---|---|
| 21 nov | Rythme de la partie | Rassemblement et débriefing au Meetup à **21h** (`TimeEvent.GATHERING`, 120 min) ; coûts rééquilibrés (`ActionCost`) ; `GameDurationTest` mesure une partie parfaite | Rassemblement à 23h (trop d'attente) | Retours de testeurs ; le joueur dispose de temps pour progresser après le rassemblement |
| 21 nov | Journal de quêtes | Touche `J` (`QuestLogView`) : quête en cours + indice précis | Indices vagues | Le joueur ne doit pas se perdre |
| 21–22 nov | Accès progressifs | Foyer et Meetup inaccessibles avant la rencontre avec Adrien ; le Meetup reste ensuite verrouillé jusqu'à la fin de la quête des journaux d'activité dans la salle TV | Accès immédiat aux deux lieux ou au Meetup avant d'avoir consulté les journaux | Les lieux se débloquent au moment où le scénario y conduit le joueur |
| 22 nov | Déclenchement des quêtes | Quête du badge au terme de la conversation avec Adrien ; `DiversionQuest` après lecture des journaux d'activité ; `PascalAccountQuest` après le mini-jeu et l'easter egg de Thomas et Kylian au Meetup | Démarrer ces quêtes dès la première conversation avec Bart, Thomas/Kylian ou Pascal | Le journal de quêtes donne le lieu et l'objectif quand le joueur a les informations nécessaires |
| 22 nov | Dialogues de Pascal | Pascal ne révèle son problème de compte bloqué qu'après la rencontre avec Thomas et Kylian | Révéler le problème dès la première interaction avec Pascal | Respecter l'ordre des révélations et éviter de donner une information trop tôt |
| 22 nov | README | Réécrit : lancer, commandes, architecture MVC, patterns, tests, CI, limites | README minimal | Dépôt à rendre |
| 22 nov | Salle LAN (Openspace MSC) | Nouvelle salle `OpenspaceMscRoom` au 5e étage : porte exigeant la clé maître, équipe (Christophe, Mengqi, Meryeme, Léa) en caméos ; image ChatGPT « laptops + chaises Corsair grises » (nos sprites debout : de la place) ; 243 tests | Salle néon / PC fixes (« c'est une école ») ; caméos dans l'open space (restent Tara seule) | Cohérence avec l'école ; test de la clé maître |
| 22 nov | Nettoyage | Javadoc complétée (`HintLevel`, `QuestState`, `QuestLogView`…) ; commentaire « BLABLA » remplacé ; « clé principale » ; champ `thomas_Kylian` → `prank` ; classes utilitaires `final` | — | Code simple et explicable |
| 22 nov | Raccourcis de test | F3 (téléportation LAN) retiré ; F1 (collisions) gardé | — | F3 était temporaire ; F1 aide à régler les zones |
| 22 nov | Images inutilisées | `openspace_msc_lan.png` gardée ; supprimées : `openspace_msc.png` (image de l'équipe), `salle_de_cours.png`, `adrien.png`, `hugo_sans_biere.png`, `hugo_sans_sourire.png`, `joueuse.png`, `libgdx.png` | Garder des images mortes « au cas où » | Dépôt propre ; décision de Christophe *(prévenir l'équipe pour `openspace_msc.png`)* |
| 22 nov | Menu et réglages | Surlignage du bouton survolé ; écran `SettingsScreen` (volume, son coupé, plein écran) ; `Settings` partagé via `EscapeGame` | Musique de fond et bruitages | Pas eu le temps de s'en occuper avant le gel du code : repoussé |
| 22 nov | Bonbon du hub, pattern Command, F1 | Bonbon gardé (décor) ; `commands/` gardé (pattern « partiellement utilisé », assumé) ; F1 gardé (outil de réglage, documenté dans le README) ; F3 retiré | Suppression du bonbon et de `commands/` | Pas de retrait de gameplay ni de pattern la veille du freeze |

## 7. À décider ensemble (garder / jeter)

- `hugo_colere.png` : image non utilisée, gardée pour l'instant (scène possible) ; à trancher.
- Enum `Gender` et méthode `gender()` : abandonnés, ne sont plus utilisés.
- Enum `Direction` et méthode `direction()` : conservés pour l'instant ; décider si on les garde ou si on les retire.
- `BuildingTest` vide ; notes `PrankType` / `DiversionMiniGame` abandonnées.
- Pas de musique de fond ni de bruitages (deux sons seulement) : limite connue, documentée dans le README et l'UML.
- `GameManager` (~1330 lignes) et `GameController` (~800 lignes) : trop gros, **assumé à l'oral** (piste : `DialogueManager`, `EndingScript`).

## 8. Traçabilité de l'IA

L'école autorise l'IA. Chaque usage est consigné ici.

- **ChatGPT** : décors (hub, open space, Foyer, sous-sol, fins, salle LAN), menu, cadres, sprites, gâteau, bonbon. Prompts écrits avec Claude. Essais rejetés conservés comme preuves.
- **Direction artistique des décors** (fiche ChatGPT) : illustration 2D cartoon, contours noirs épais, couleurs chaudes, vue de face légèrement en hauteur, 1920 × 1080, aucun personnage dans les fonds, touche Halloween. Chaque décor part d'une photo réelle de la salle, puis est itéré dans ChatGPT : disposition réelle, style commun, mobilier, zones de circulation libres pour le joueur. Six salles décrites : hub 3D Printing, Tolkien, bureau du directeur, couloir, Meet Up, salle LAN.
- **Claude** : code d'affichage écrit par Christophe avec l'aide de Claude, pas à pas (Christophe a tapé la grande majorité) ; UML, README, journal, Javadoc ; traitement d'images (Pillow) ; tests. Quelques parties du code ont été écrites par Claude à la demande de Christophe ; pour chacune, Christophe a relu le code, relancé Gradle, testé le jeu et fait lui-même les commits. Le détail est présenté à l'oral.
- **Whisper / Gemini** : transcription et résumé du suivi avec Bart (erreurs de Gemini corrigées).
- **GitHub Copilot** : un commit de README (test de CI), pas Claude.
- **Erreurs de l'IA corrigées** : analyse de `chore/shared-contracts`, heure de départ 22:00, Bart placé dans l'open space, zones de collision estimées trop vite, tests ignorés silencieusement après un merge (`@Test` perdu).
- **Règle** : Christophe doit pouvoir expliquer chaque partie ; les zones écrites par l'IA sont relues avec lui avant l'oral.

## 9. À compléter par l'équipe

- Meryeme : choix et rejets sur `GameClock`, `Command`, `Factory`, `Settings`.
- Mengqi : `State` des quêtes, outil et prompt du fond du menu.
- Léa : `Composite`, mini-jeux, CI.
- Tous : captures des essais ratés.
