package com.epitech.nightescape.game;

import com.epitech.nightescape.entities.AdminNpc;
import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.LogisticsNpc;
import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.OrganizerNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.factories.RoomFactory;
import com.epitech.nightescape.items.Candy;
import com.epitech.nightescape.items.PasswordNote;
import com.epitech.nightescape.quests.*;        // toutes les 9 quêtes
import com.epitech.nightescape.minigames.MiniGame;
import com.epitech.nightescape.world.Building;
import com.epitech.nightescape.world.Room;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;


/**
 * Chef d'orchestre de la partie : relie le joueur, le bâtiment,
 * l'horloge, le journal de quêtes et les réglages.
 * Il porte aussi les règles de la partie jouable (bonbon, Bart, changement de salle).
 * Ne contient aucun import libGDX : il peut être testé avec JUnit.
 */
public class GameManager {

    private Player player;  // Le joueur et son inventaire.
    private Building building;  // Le bâtiment (salles et escaliers).
    private GameClock clock;    // L'horloge du jeu.
    private QuestLog questLog;  // Le journal de quêtes.
    private Settings settings;  // Les réglages.
    private GameStatus status;  // L'état de la partie.
    private DirectorNpc director;   // Le directeur (Adrien).
    private LogisticsNpc tara;  // Tara, au hub.
    private OrganizerNpc bart;  // Bart, l'organisateur du foyer.
    private AdminNpc pascal;    // Pascal, dans la salle Tolkien.
    private Map<NpcId, Npc> npcs;   // Tous les PNJ, retrouvés par leur nom.
    private Candy candy;    // Le bonbon, une fois ramassé.
    private boolean candyPickedUp;  // Vrai quand le bonbon a été ramassé.
    private boolean passwordNoteTaken;  // Vrai quand le post-it de la carte a été récupéré.
    private NpcId talkingTo;    // Le PNJ avec qui le joueur parle (null = personne).
    private int npcLine;    // Numéro de la réplique en cours (0 = pas de dialogue).
    private boolean bartMet;    // Vrai quand le joueur a déjà parlé une fois à Bart.
    private boolean bartTradePending = false; // Pour mémoriser l'échange de bonbon avec Bart contre le badge 
    private RoomId currentRoom; // La salle où se trouve le joueur (côté affichage).
    private RoomId taraRoom;    // La salle où se trouve Tara (open space au début, puis hub).
    private boolean terminalDialoguePending = false; // Quand c'est vrai, le jeu du terminal est gangé mais reste encore les répliques de Tara à lire .


    /** Crée la partie et la lance à 19h00. */
    public GameManager() {
        restart();
    }

    /**
     * Met à jour la partie à chaque image.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    public void update(float delta) {
        // TODO : mettre à jour le joueur et les PNJ, puis appeler checkEnd()
    }

    /**
     * Vérifie si la partie est terminée.
     * Minuit sans victoire donne GAME_OVER.
     */
    public void checkEnd() {
        // TODO : si clock.isTimeUp() et status != VICTORY, status = GAME_OVER
    }

    /**
     * Relance une nouvelle partie à 19h00, dans l'open space.
     */
    public void restart() {
        clock = new GameClock();
        player = new Player();
        building = RoomFactory.createBuilding();

        director = new DirectorNpc();
        building.getRoom("adrien_office").addNpc(director);
        clock.addObserver(director);

        tara = new LogisticsNpc(director, clock);
        building.getRoom("hub").addNpc(tara);

        questLog = new QuestLog(player, clock, director);

        bart = new OrganizerNpc();
        pascal = new AdminNpc();
        npcs = new EnumMap<>(NpcId.class);
        npcs.put(NpcId.BART, bart);
        npcs.put(NpcId.PASCAL, pascal);
        npcs.put(NpcId.TARA, tara);
        npcs.put(NpcId.ADRIEN, director);
        candy = null;
        candyPickedUp = false;
        passwordNoteTaken = false;
        talkingTo = null;
        npcLine = 0;
        bartMet = false;
        bartTradePending = false;
        currentRoom = RoomId.OPEN_SPACE;
        taraRoom = RoomId.OPEN_SPACE;
        terminalDialoguePending = false;

        status = GameStatus.RUNNING;
    }

    /** @return le joueur */
    public Player getPlayer() {
        return player;
    }

    /** @return l'horloge du jeu */
    public GameClock getClock() {
        return clock;
    }

    /** @return la salle où se trouve le joueur */
    public RoomId getCurrentRoom() {
        return currentRoom;
    }

    /** @return Tara, au hub */
    public LogisticsNpc getTara() {
        return tara;
    }

    /**
     * Le joueur peut-il franchir une porte ?
     * Une porte libre (aucun objet exigé) est toujours ouverte ;
     * sinon le joueur doit avoir l'objet dans son inventaire.
     *
     * @param requiredItemId id de l'objet exigé, ou {@code null} si la porte est libre
     * @return vrai si le joueur peut passer
     */
    public boolean canEnter(String requiredItemId) {
        return requiredItemId == null || player.getInventory().has(requiredItemId);
    }

    /**
     * Le joueur entre dans une autre salle. Ça coûte une minute.
     *
     * @param room la salle où entre le joueur
     */
    public void enterRoom(RoomId room) {
        if (currentRoom == RoomId.OPEN_SPACE && room != RoomId.OPEN_SPACE) {
            taraRoom = RoomId.HUB;
        }
        currentRoom = room;
        clock.spend(ActionCost.ENTER_ROOM);
    }

    /**
     * Le PNJ est-il dans cette salle ? Seule Tara bouge ;
     * les autres sont toujours là où la salle les place.
     *
     * @param id un PNJ
     * @param room une salle
     * @return vrai si le PNJ est dans cette salle
     */
    public boolean isNpcIn(NpcId id, RoomId room) {
        return id != NpcId.TARA || taraRoom == room;
    }

    /** @return vrai si le bonbon a déjà été ramassé */
    public boolean isCandyPickedUp() {
        return candyPickedUp;
    }

    

    /**
     * Le joueur ramasse le bonbon : il l'ajoute à son inventaire
     * et l'action coûte une minute.
     *
     * @return vrai si le bonbon vient d'être ramassé, faux s'il l'était déjà
     */
    public boolean pickUpCandy() {
        if (candyPickedUp) {
            return false;
        }
        candyPickedUp = true;
        candy = new Candy();
        player.getInventory().add(candy);
        clock.spend(ActionCost.USE_ITEM);
        return true;
    }

    /**
     * Le joueur lit la carte de la salle Tolkien : la première fois,
     * il récupère le post-it (PasswordNote) et l'action coûte 5 minutes
     * (comme une fouille).
     *
     * @return vrai si le post-it vient d'être récupéré, faux s'il l'était déjà
     */
    public boolean readMap() {
        if (passwordNoteTaken) {
            return false;
        }
        passwordNoteTaken = true;
        player.getInventory().add(new PasswordNote());
        clock.spend(ActionCost.SEARCH);
        return true;
    }

    /**
     * Le joueur parle à un PNJ. Chaque appel renvoie la réplique suivante.
     * Au début de la conversation, le PNJ réagit (interact) et 2 minutes passent.
     *
     * @param id le PNJ à qui le joueur parle
     * @return la réplique, ou {@code null} quand le dialogue est fini
     */
    public String talkTo(NpcId id) {
        if (npcLine == 0 || talkingTo != id) {
            startConversation(id);
        }
        List<String> lines = npcs.get(id).getLastLines();
        if (npcLine < lines.size()) {
            String line = lines.get(npcLine);
            npcLine++;
            return line;
        }

        if (id == NpcId.ADRIEN && director.giveCandy(player)) {
            candy = new Candy();
            player.getInventory().add(candy);
            candyPickedUp = true;
        }

        if (id == NpcId.BART && bartTradePending) {
            Quest currentQuest = questLog.getCurrent();

            if (currentQuest instanceof VolunteerBadgeQuest) {
                questLog.complete(currentQuest);
                bartTradePending = false;
            }
        }

        if (id == NpcId.TARA && terminalDialoguePending) {
            terminalDialoguePending =false;     // Toutes les répliques de Tara ont été lues.
        }
        
        npcLine = 0;
        return null;
    }

    /**
     * Début d'une conversation. Cas particulier de Bart : la première fois,
     * il se présente (il demande à manger) ; ensuite il échange le bonbon
     * contre le badge si le joueur l'a.
     *
     * @param id le PNJ à qui le joueur parle
     */
    private void startConversation(NpcId id) {
        talkingTo = id;
        npcLine = 0;

        // Parler à Bart dans l'open space déclenche la quête du badge (VolunteerBadgeQuest).
        if (id == NpcId.BART && !bartMet) {
            for (Quest quest : questLog.getAvailable()) {
                if (quest instanceof VolunteerBadgeQuest) {
                    questLog.start(quest);
                    break;
                }
            }
        }

        // Parler à Tara dans le hub déclenche la quête du terminal (TerminalQuest) si le joueur rentre dans le hub avec son badge.
        if (id == NpcId.TARA && currentRoom == RoomId.HUB) {
            for (Quest quest : questLog.getAvailable()){
                if (quest instanceof TerminalQuest) {
                    questLog.start(quest);
                    break;
                }
            }
        }

        if (id == NpcId.TARA && terminalDialoguePending) {
            // Le jeu est terminé : 
            // on conserve les répliques de Tara.
        }else if (id == NpcId.BART && bartTradePending) {
            // L'échange est déjà fait : 
            // on conserve les répliques de Bart.
        } else if (id == NpcId.BART && bartMet && questLog.getCurrent() instanceof VolunteerBadgeQuest && player.getInventory().has("candy")) {
            if (bart.trade(candy, player) != null) {
                player.getInventory().remove(candy);
                bartTradePending = true;
            }
        } else {
            npcs.get(id).interact(player);
        }

        if (id == NpcId.BART) {
            bartMet = true;
        }
        clock.spend(ActionCost.TALK);
    }

    /**
     * Raccourci : le joueur parle à Bart.
     *
     * @return la réplique de Bart, ou {@code null} quand le dialogue est fini
     */
    public String talkToBart() {
        return talkTo(NpcId.BART);
    }

    /**
     * @param id un PNJ
     * @return son nom (affiché dans la boîte de dialogue)
     */
    public String getNpcName(NpcId id) {
        return npcs.get(id).getName();
    }

    /**
     * L'accès au mini-jeu du terminal uniquement quand la quête TerminalQuest est en cours, que le joueur est dans le hub et qu'il parle à Tara.
     * @return
     */
    public MiniGame openTerminal() {
        if (currentRoom != RoomId.HUB || talkingTo != NpcId.TARA || npcLine != 0 || !(questLog.getCurrent() instanceof TerminalQuest)) {
            return null;
        }

        MiniGame terminal = tara.startTerminal();

        if (terminal.isFinished()) {
            return null;
        }

        return terminal;
    }


    /**
     * Soumet une commande au mini-jeu du terminal uniquement quand la quête TerminalQuest est en cours, que le joueur est dans le hub et qu'il parle à Tara.
     * @param command
     * @return le prompt suivant, ou null si le mini-jeu est terminé ou si les conditions ne sont pas remplies
     */
    public String submitTerminalCommand(String command) {

        Quest currentQuest = questLog.getCurrent();

        if (currentRoom != RoomId.HUB || !(currentQuest instanceof TerminalQuest)){
            return null;
        }
        
        MiniGame terminal = tara.startTerminal();

        // Une fois gagné, le résultat final est conservé
        if (!terminal.isFinished()) {
            tara.submitTerminalAnswer(command);
        }

        if (terminal.isWon()) {
            questLog.complete(currentQuest);    // Le jeu gangé, la quête TerminalQuest est terminée
            terminalDialoguePending = true;
        }
        return terminal.getPrompt();
    }


    /**
     * Vérifie si le dialogue du terminal est terminé.
     *
     * @return vrai si le dialogue du terminal est en attente, faux sinon
     */
    public boolean hasterminalDialoguePending() {
        return terminalDialoguePending;

    }


    /**
     * Tente de récupérer la MasterKey : seulement dans le bureau d'Adrien,
     * quand il est absent et que la quête est en cours.
     *
     * @return vrai si la quête est terminée
     */
    public boolean tryRecoveryMasterKey() {
        Room room = player.getCurrentRoom();
        Quest currentQuest = questLog.getCurrent();

        if (room == null || !"adrien_office".equals(room.getId()) || director.isPresent()
                || !(currentQuest instanceof MasterKeyQuest)) {
            return false;
        }

        questLog.complete(currentQuest);
        return currentQuest.isDone();
    }
}
