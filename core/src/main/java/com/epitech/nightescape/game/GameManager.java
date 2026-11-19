package com.epitech.nightescape.game;

import com.epitech.nightescape.entities.AdminNpc;
import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.LogisticsNpc;
import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.OrganizerNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.entities.PrankNpc;
import com.epitech.nightescape.factories.NpcFactory;
import com.epitech.nightescape.factories.RoomFactory;
import com.epitech.nightescape.items.Candy;
import com.epitech.nightescape.items.Cake;
import com.epitech.nightescape.items.PasswordNote;
import com.epitech.nightescape.items.LogFile;
import com.epitech.nightescape.quests.*;        // toutes les 9 quêtes
import com.epitech.nightescape.minigames.MiniGame;
import com.epitech.nightescape.world.Building;
import com.epitech.nightescape.world.InteractionType;
import com.epitech.nightescape.world.Room;
import com.epitech.nightescape.entities.AntagonistNpc;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Chef d'orchestre de la partie.
 * Relie le joueur, le bâtiment, l'horloge et les quêtes.
 */
public class GameManager {

    private Player player;
    private Building building;
    private GameClock clock;
    private QuestLog questLog;
    private Settings settings;
    private GameStatus status;

    private DirectorNpc director;
    private LogisticsNpc tara;
    private OrganizerNpc bart;
    private AdminNpc pascal;
    private PrankNpc thomas_Kylian;
    private AntagonistNpc hugo;

    private Map<NpcId, Npc> npcs;

    private Candy candy;
    private boolean candyPickedUp;

    private Cake cake;
    private boolean cakePickedUp;

    private boolean passwordNoteTaken;

    private NpcId talkingTo;
    private int npcLine;

    private boolean bartMet;
    private boolean taraMet;
    private boolean bartTradePending;

    private RoomId currentRoom;
    private RoomId taraRoom;

    private boolean terminalDialoguePending;

    private ReminderNotifier reminderNotifier;


    /** Crée une nouvelle partie à 19h00. */
    public GameManager() {
        settings = new Settings();
        restart();
    }


    /** Met à jour la partie. */
    public void update(float delta) {
        checkEnd();
    }


    /** Vérifie si le temps est écoulé. */
    public void checkEnd() {
        if (clock.isTimeUp() && status != GameStatus.VICTORY) {
            status = GameStatus.GAME_OVER;
        }
    }


    /** Relance une nouvelle partie à 19h00 dans l'open space. */
    public void restart() {

        clock = new GameClock();
        building = RoomFactory.createBuilding();

        reminderNotifier = new ReminderNotifier();
        clock.addObserver(reminderNotifier);

        // Création des PNJ
        director = new DirectorNpc();

        NpcFactory npcFactory = new NpcFactory(clock, director);

        tara = (LogisticsNpc) npcFactory.createNpc("tara");
        bart = (OrganizerNpc) npcFactory.createNpc("bart");
        thomas_Kylian = (PrankNpc) npcFactory.createNpc("thomas_kylian");
        pascal = new AdminNpc();
        hugo = (AntagonistNpc) npcFactory.createNpc("hugo");

        // Placement des PNJ dans les salles
        Room adrienOffice = building.getRoom("adrien_office");
        if (adrienOffice != null) {
            adrienOffice.addNpc(director);
        }

        Room openSpace = building.getRoom("open_space");
        if (openSpace != null) {
            openSpace.addNpc(tara);
        }

        Room foyer = building.getRoom("foyer");
        if (foyer != null) {
            foyer.addNpc(bart);
        }

        Room tolkien = building.getRoom("tolkien");
        if (tolkien != null) {
            tolkien.addNpc(pascal);
        }

        Room meetup = building.getRoom("meetup");
        if (meetup != null) {
            meetup.addNpc(thomas_Kylian);
        }

        Room basement = building.getRoom("basement");
        if (basement != null) {
        basement.addNpc(hugo);
        }   

        // Association des PNJ à leurs identifiants
        npcs = new EnumMap<>(NpcId.class);

        npcs.put(NpcId.BART, bart);
        npcs.put(NpcId.PASCAL, pascal);
        npcs.put(NpcId.TARA, tara);
        npcs.put(NpcId.ADRIEN, director);
        npcs.put(NpcId.THOMAS_KYLIAN, thomas_Kylian);
        npcs.put(NpcId.HUGO, hugo);

        // Initialisation du joueur
        player = new Player();
        player.setCurrentRoom(openSpace);

        currentRoom = RoomId.OPEN_SPACE;
        taraRoom = RoomId.OPEN_SPACE;

        // Enregistrement des salles comme observateurs de l'horloge
        for (Room room : building.getRoomsOfFloor(5)) {
            clock.addObserver(room);
        }

        for (Room room : building.getRoomsOfFloor(4)) {
            clock.addObserver(room);
        }

        for (Room room : building.getRoomsOfFloor(-1)) {
            clock.addObserver(room);
        }

        // Enregistrement des PNJ comme observateurs
        clock.addObserver(director);
        clock.addObserver(tara);
        clock.addObserver(bart);

        // Initialisation du journal des quêtes
        questLog = new QuestLog(player, clock, director);

        // Initialisation des objets
        candy = null;
        candyPickedUp = false;

        cake = null;
        cakePickedUp = false;

        passwordNoteTaken = false;

        // Réinitialisation des dialogues
        talkingTo = null;
        npcLine = 0;

        bartMet = false;
        taraMet = false;

        bartTradePending = false;
        terminalDialoguePending = false;

        status = GameStatus.RUNNING;
    }


    /** @return le joueur */
    public Player getPlayer() {
        return player;
    }


    /** @return le bâtiment */
    public Building getBuilding() {
        return building;
    }


    /** @return l'horloge */
    public GameClock getClock() {
        return clock;
    }


    /** @return la salle actuelle */
    public RoomId getCurrentRoom() {
        return currentRoom;
    }


    /** @return Tara */
    public LogisticsNpc getTara() {
        return tara;
    }


    /** @return l'état de la partie */
    public GameStatus getStatus() {
        return status;
    }


    /**
     * Vérifie si le joueur possède l'objet nécessaire pour entrer.
     */
    public boolean canEnter(String requiredItemId) {
        return requiredItemId == null
                || player.getInventory().has(requiredItemId);
    }


    /**
     * Change la salle du joueur.
     * Entrer dans une salle coûte une minute.
     */
    public void enterRoom(RoomId room) {

        if (room == null) {
            return;
        }

        Room destination = building.getRoom(room.getRoomId());

        if (destination == null) {
            return;
        }

        // Tara quitte l'open space lorsque le joueur en sort.
        if (currentRoom == RoomId.OPEN_SPACE&& room != RoomId.OPEN_SPACE) {
            taraRoom = RoomId.HUB;
        }

        if (room == RoomId.BASEMENT && !hugo.isPresent()) {
             hugo.arrive();
}

        currentRoom = room;
        player.setCurrentRoom(destination);

        clock.spend(ActionCost.ENTER_ROOM);
    }


    /**
     * Vérifie si un PNJ se trouve dans une salle.
     */
    public boolean isNpcIn(NpcId id, RoomId room) {

        if (id == null || room == null) {
            return false;
        }

        switch (id) {

            case TARA:
                return taraRoom == room;

            case ADRIEN:
                return room == RoomId.ADRIEN_OFFICE
                        && director.isPresent();

            case BART:
                return room == RoomId.FOYER;

            case PASCAL:
                return room == RoomId.TOLKIEN;

            case THOMAS_KYLIAN:
                return room == RoomId.MEETUP;

            case HUGO:
                 return room == RoomId.BASEMENT && hugo.isPresent();

            default:
                return false;

        }
    }


    /** @return true si le bonbon a déjà été ramassé */
    public boolean isCandyPickedUp() {
        return candyPickedUp;
    }


    /** @return true si le joueur a déjà parlé à Tara */
    public boolean isTaraMet() {
        return taraMet;
    }


    /** @return true si Adrien est présent */
    public boolean isDirectorPresent() {
        return director.isPresent();
    }


    /** @return true si le gâteau a déjà été ramassé */
    public boolean isCakePickedUp() {
        return cakePickedUp;
    }


    /**
     * Vérifie si le gâteau est visible et ramassable.
     * Le gâteau devient disponible lorsque Tara quitte l'open space.
     */
    public boolean isCakeAvailable() {
        return !cakePickedUp
                && !isNpcIn(NpcId.TARA, RoomId.OPEN_SPACE);
    }


    /**
     * Ramasse le bonbon.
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
     * Ramasse le gâteau.
     * La disponibilité doit être vérifiée par le contrôleur ou la vue
     * avec isCakeAvailable().
     */
    public boolean pickUpCake() {

        if (cakePickedUp) {
            return false;
        }

        cakePickedUp = true;
        cake = new Cake();

        player.getInventory().add(cake);
        clock.spend(ActionCost.USE_ITEM);

        return true;
    }


    /**
     * Lit la carte de la salle Tolkien et récupère le post-it.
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
     * Le joueur parle à un PNJ.
     *
     * @param id identifiant du PNJ
     * @return la prochaine réplique ou null
     */
    public String talkTo(NpcId id) {

        // Vérification de l'identifiant et de l'existence du PNJ
        if (id == null || npcs == null || npcs.get(id) == null) {
            return null;
        }

        // Le PNJ doit être dans la salle actuelle
        if (!isNpcIn(id, currentRoom)) {
            return null;
        }

        if (npcLine == 0 || talkingTo != id) {
            startConversation(id);
        }

        List<String> lines = npcs.get(id).getLastLines();

        if (lines == null) {
            return null;
        }

        // Lecture des répliques
        if (npcLine < lines.size()) {
            String line = lines.get(npcLine);
            npcLine++;
            return line;
        }

        // Fin de l'échange entre Bart et le joueur
        if (id == NpcId.BART && bartTradePending) {

            Quest currentQuest = questLog.getCurrent();

            if (currentQuest instanceof VolunteerBadgeQuest) {
                questLog.complete(currentQuest);
                bartTradePending = false;
            }
        }

        // Fin du dialogue de Tara après la réussite du terminal
        if (id == NpcId.TARA && terminalDialoguePending) {

            terminalDialoguePending = false;

            if (tara.callDirector(director, clock.getMinutesElapsed())) {

                // Démarrage de la quête MasterKeyQuest
                for (Quest quest : questLog.getAvailable()) {

                    if (quest instanceof MasterKeyQuest) {
                        questLog.start(quest);
                        break;
                    }
                }

                // La prochaine réplique sera la deuxième réplique de Tara
                npcLine = 1;

                return tara.getLastLines().get(0);
            }
        }

        npcLine = 0;
        return null;
    }


    /**
     * Démarre une conversation.
     */
    private void startConversation(NpcId id) {

        talkingTo = id;
        npcLine = 0;

        // Première rencontre avec Bart : démarrage de la quête du badge
        if (id == NpcId.BART && !bartMet) {

            for (Quest quest : questLog.getAvailable()) {

                if (quest instanceof VolunteerBadgeQuest) {
                    questLog.start(quest);
                    break;
                }
            }
        }

        // Rencontre avec Tara dans le hub : démarrage de la quête du terminal
        if (id == NpcId.TARA && currentRoom == RoomId.HUB) {

            for (Quest quest : questLog.getAvailable()) {

                if (quest instanceof TerminalQuest) {
                    questLog.start(quest);
                    break;
                }
            }
        }

        // Si les dialogues sont en attente, on les conserve
        if (id == NpcId.TARA && terminalDialoguePending) {
            // On conserve les répliques de Tara.

        } else if (id == NpcId.BART && bartTradePending) {
            // On conserve les répliques de Bart.

        } else if (id == NpcId.BART
                && bartMet
                && questLog.getCurrent() instanceof VolunteerBadgeQuest
                && player.getInventory().has("cake")) {

            // Bart échange le gâteau contre le badge
            if (bart.trade(cake, player) != null) {
                player.getInventory().remove(cake);
                bartTradePending = true;
            }

        } else {
            npcs.get(id).interact(player);
        }

        if (id == NpcId.BART) {
            bartMet = true;
        }

        if (id == NpcId.TARA) {
            taraMet = true;
        }

        clock.spend(ActionCost.TALK);
    }


    /** Raccourci pour parler à Bart. */
    public String talkToBart() {
        return talkTo(NpcId.BART);
    }


    /**
     * Retourne le nom du PNJ.
     */
    public String getNpcName(NpcId id) {

        if (id == null || npcs == null || npcs.get(id) == null) {
            return null;
        }

        return npcs.get(id).getName();
    }


    /**
     * Ouvre le mini-jeu du terminal.
     */
    public MiniGame openTerminal() {

        if (currentRoom != RoomId.HUB
                || talkingTo != NpcId.TARA
                || npcLine != 0
                || !(questLog.getCurrent() instanceof TerminalQuest)) {
            return null;
        }

        MiniGame terminal = tara.startTerminal();

        if (terminal == null || terminal.isFinished()) {
            return null;
        }

        return terminal;
    }


    /**
     * Soumet une commande au mini-jeu du terminal.
     */
    public String submitTerminalCommand(String command) {

        Quest currentQuest = questLog.getCurrent();

        if (currentRoom != RoomId.HUB
                || talkingTo != NpcId.TARA
                || !(currentQuest instanceof TerminalQuest)
                || terminalDialoguePending) {
            return null;
        }

        MiniGame terminal = tara.startTerminal();

        if (terminal == null) {
            return null;
        }

        // Soumission de la commande uniquement si le jeu n'est pas terminé
        if (!terminal.isFinished()) {
            tara.submitTerminalAnswer(command);
        }

        // La quête est complétée une seule fois après la victoire
        if (terminal.isWon() && !terminalDialoguePending) {
            questLog.complete(currentQuest);
            terminalDialoguePending = true;
        }

        return terminal.getPrompt();
    }


    /**
     * Vérifie si le dialogue du terminal est en attente.
     */
    public boolean hasterminalDialoguePending() {
        return terminalDialoguePending;
    }


    /**
     * Tente de récupérer la MasterKey dans le bureau d'Adrien.
     */
    public boolean tryRecoveryMasterKey() {

        Room room = player.getCurrentRoom();
        Quest currentQuest = questLog.getCurrent();

        if (room == null
                || !room.allows(InteractionType.TAKE_MASTER_KEY)
                || director.isPresent()
                || !(currentQuest instanceof MasterKeyQuest)) {
            return false;
        }

        // La quête MasterKeyQuest est terminée
        questLog.complete(currentQuest);

        // La quête ActivityLogsQuest est déclenchée
        for (Quest quest : questLog.getAvailable()) {
            if (quest instanceof ActivityLogsQuest) {
                questLog.start(quest);
                break;
            }
        }

        return currentQuest.isDone();
    }

    /**
     * Vérifie si le joueur peut ouvrir les journaux d'activité (LogFile).
     * @return
     */
    public boolean canOpenActivityLogs(){
        // Le joueur peut ouvrir les journaux d'activité si la quête ActivityLogsQuest est en cours ou si le joueur possède déjà le document LogFile.
        return questLog.getCurrent() instanceof ActivityLogsQuest || player.getInventory().has("activity_logs");
    }


    /**
     * Lecture des journaux d'activité (LogFile) termine la quête ActivityLogsQuest si elle est en cours.
     * @return
     */
    public String readActivityLogs() {
        if (!canOpenActivityLogs()) {
            return null;
        }

        Quest currentQuest = questLog.getCurrent();
        if (currentQuest instanceof ActivityLogsQuest) {
            questLog.complete(currentQuest);
        }

        return new LogFile().read();
    }

    /** @return les réglages du jeu */
    public Settings getSettings() {
        return settings;
    }

    /**
    * Retourne le gestionnaire des notifications de rappel.
    *
    * @return le ReminderNotifier associé à l'horloge du jeu
    */
    public ReminderNotifier getReminderNotifier() {
    return reminderNotifier;
    }
}