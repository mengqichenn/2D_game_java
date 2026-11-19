package com.epitech.nightescape.game;

import com.epitech.nightescape.entities.AdminNpc;
import com.epitech.nightescape.entities.AntagonistNpc;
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
import com.epitech.nightescape.world.Door;
import com.epitech.nightescape.world.SecurityDoor;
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
    private AntagonistNpc hugo;
    /** Thomas et Kylian (un seul PNJ partagé), au meetup. */
    private PrankNpc prank;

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

    private boolean bartTradePending = false; // Pour mémoriser l'échange de bonbon avec Bart contre le badge 
    private RoomId currentRoom;
    private RoomId taraRoom;
    private boolean terminalDialoguePending = false; // Quand c'est vrai, le jeu du terminal est gangé mais reste encore les répliques de Tara à lire .

    /** Vrai quand le bug est réparé mais que Thomas et Kylian ont encore des répliques à dire. */
    private boolean bugDialoguePending = false;


    /** Crée une nouvelle partie à 19h00. */
    public GameManager() {
        this.settings = new Settings();
        restart();
    }

    /**
     * Met à jour la partie.
     *
     * @param delta temps écoulé depuis la dernière image
     */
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

        director = new DirectorNpc();

        Room adrienOffice = building.getRoom("adrien_office");
        if (adrienOffice != null) {
            adrienOffice.addNpc(director);
        }

        NpcFactory npcFactory = new NpcFactory(clock, director);

        tara = (LogisticsNpc) npcFactory.createNpc("tara");

        Room openSpace = building.getRoom("open_space");
        if (openSpace != null) {
            openSpace.addNpc(tara);
        }

        bart = (OrganizerNpc) npcFactory.createNpc("bart");

        Room foyer = building.getRoom("foyer");
        if (foyer != null) {
            foyer.addNpc(bart);
        }

        pascal = new AdminNpc();

        npcs = new EnumMap<>(NpcId.class);
        npcs.put(NpcId.BART, bart);
        npcs.put(NpcId.PASCAL, pascal);
        npcs.put(NpcId.TARA, tara);
        npcs.put(NpcId.ADRIEN, director);
        hugo = new AntagonistNpc();
        npcs.put(NpcId.HUGO, hugo);
        prank = new PrankNpc();
        npcs.put(NpcId.THOMAS, prank);
        npcs.put(NpcId.KYLIAN, prank);

        player = new Player();
        player.setCurrentRoom(openSpace);

        currentRoom = RoomId.OPEN_SPACE;
        taraRoom = RoomId.OPEN_SPACE;

        for (Room room : building.getRoomsOfFloor(5)) {
            clock.addObserver(room);
        }

        for (Room room : building.getRoomsOfFloor(4)) {
            clock.addObserver(room);
        }

        for (Room room : building.getRoomsOfFloor(-1)) {
            clock.addObserver(room);
        }

        clock.addObserver(director);
        clock.addObserver(tara);
        clock.addObserver(bart);

        questLog = new QuestLog(player, clock, director);

        candy = null;
        candyPickedUp = false;
        cake = null;
        cakePickedUp = false;
        passwordNoteTaken = false;

        talkingTo = null;
        npcLine = 0;
        bartMet = false;
        bartTradePending = false;
        taraMet = false;
        terminalDialoguePending = false;
        bugDialoguePending = false;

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

    /** @return la salle actuelle côté affichage */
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
     *
     * @param requiredItemId identifiant de l'objet requis
     * @return true si le joueur peut entrer
     */
    public boolean canEnter(String requiredItemId) {
        return requiredItemId == null
                || player.getInventory().has(requiredItemId);
    }

    /**
     * Change la salle du joueur.
     * Entrer dans une salle coûte une minute.
     *
     * @param room salle de destination
     */
    public void enterRoom(RoomId room) {
        if (room == null) {
            return;
        }

        Room destination = building.getRoom(room.getRoomId());

        if (destination == null) {
            return;
        }

        if (currentRoom == RoomId.OPEN_SPACE
                && room != RoomId.OPEN_SPACE) {
            taraRoom = RoomId.HUB;
        }

        currentRoom = room;
        player.setCurrentRoom(destination);
        if (room == RoomId.BASEMENT) {
            hugo.arrive();
        }

        clock.spend(ActionCost.ENTER_ROOM);
    }

    /**
     * Vérifie si un PNJ se trouve dans une salle.
     *
     * @param id identifiant du PNJ
     * @param room identifiant de la salle
     * @return true si le PNJ est présent
     */
    public boolean isNpcIn(NpcId id, RoomId room) {
        if (id == NpcId.TARA) {
            return taraRoom == room;
        }
        
        if (id == NpcId.ADRIEN) {
            return room == RoomId.ADRIEN_OFFICE && director.isPresent();
        }
        return npcs.containsKey(id); 
    }

    /** @return true si le bonbon a déjà été ramassé */
    public boolean isCandyPickedUp() {
        return candyPickedUp;
    }

    /** @return vrai si le joueur a déjà parlé à Tara */
    public boolean isTaraMet() {
        return taraMet;
    }

    /** @return vrai si Adrien est présent */
    public boolean isDirectorPresent() {
        return director.isPresent();
    }

    /** @return vrai si le gâteau a déjà été ramassé */
    public boolean isCakePickedUp() {
        return cakePickedUp;
    }

    /** 
     * @return vrai si le gâteau et visible et ramassable : Tara a quitté l'open space et le gâteau n'a pas encore été pris
     */
    public boolean isCakeAvailable() {
        return !cakePickedUp && !isNpcIn(NpcId.TARA, RoomId.OPEN_SPACE);
    }

    /**
     * Ramasse le bonbon.
     *
     * @return true si le bonbon vient d'être ramassé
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
     * Le joueur ramasse le gâteau de l'open space.
     *
     * @return true si le gâteau vient d'être ramassé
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
     *
     * @return true si le post-it vient d'être récupéré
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
     * Le joueur tape un mot devant Pascal
     * 
     * @param word le mot tapé
     * @return vrai si le compte de Pascal est restauré
     */
    public boolean tryRestorePascalAccount(String word) {
        PasswordNote note = null; 
        if (player.getInventory().has("password_note")) {
            note = new PasswordNote();
        }
        clock.spend(ActionCost.USE_ITEM);
        return pascal.restoreAccount(note, word);
    }

    /**
     * Donne la dernière réplique de Pascal.
     *
     * @return ses dernières lignes, jointes en un seul texte
     */
    public String getPascalReply() {
        return String.join(" ", pascal.getLastLines());
    }

    /**
    * Dit si le compte de Pascal est encore bloqué.
    *
    * @return vrai tant que le joueur n'a pas donné le bon mot
    */
    public boolean isPascalAccountLocked() {
        return pascal.isAccountLocked();
    }

    /**
     * Dit si le joueur peut prendre l'ascenseur vers le sous-sol.
     * Les règles (4 objets, verrou de Pascal, 23h) restent dans la porte de sécurité.
     * 
     * @return vrai si la porte du sous-sol s'ouvre pour le joueur
     */
    public boolean canEnterBasement() {
        for (Door door : building.getRoom("corridor4").getDoors()) {
            if (door instanceof SecurityDoor) {
                return door.canPass(player);
            }
        }
        return false;
    }






    /**
     * Le joueur parle à un PNJ.
     *
     * @param id identifiant du PNJ
     * @return la prochaine réplique ou null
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


        if (id == NpcId.BART && bartTradePending) {
            Quest currentQuest = questLog.getCurrent();

            if (currentQuest instanceof VolunteerBadgeQuest) {
                questLog.complete(currentQuest);
                bartTradePending = false;
            }
        }

        if (id == NpcId.TARA && terminalDialoguePending) {
            terminalDialoguePending =false;     // Toutes les répliques de Tara ont été lues.

            if (tara.callDirector(director, clock.getMinutesElapsed())) {
                // Tara appelle le directeur et la quête MasterKeyQuest est déclenchée.
                for (Quest quest : questLog.getAvailable()){
                    if (quest instanceof MasterKeyQuest){
                        questLog.start(quest);
                        break;
                    }
                }
                npcLine = 1;    // Réglage de la prochaine réplique de Tara : la deuxième réplique dans lastLines dans callDirector()
                return tara.getLastLines().get(0);  
            }
        }
        
        if ((id == NpcId.THOMAS || id == NpcId.KYLIAN) && bugDialoguePending) {
            bugDialoguePending = false;     // Toutes les répliques de Thomas et Kylian ont été lues.
        }

        npcLine = 0;
        return null;
    }

    /**
     * Démarre une conversation.
     *
     * @param id identifiant du PNJ
     */
    private void startConversation(NpcId id) {
        talkingTo = id;
        npcLine = 0;

        // Parler à Bart dans l'open space déclenche la quête du badge (VolunteerBadgeQuest).

        // Bart échange le gâteau contre le badge.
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

        // Parler à Thomas ou Kylian déclenche la quête de la diversion (DiversionQuest).
        if (id == NpcId.THOMAS || id == NpcId.KYLIAN) {
            for (Quest quest : questLog.getAvailable()) {
                if (quest instanceof DiversionQuest) {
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
        } else if ((id == NpcId.THOMAS || id == NpcId.KYLIAN) && bugDialoguePending) {
            // Le bug est réparé : leurs répliques annoncent le fichier et la diversion.
            prank.startDiversion();
        } else if (id == NpcId.BART && bartMet && questLog.getCurrent() instanceof VolunteerBadgeQuest && player.getInventory().has("cake")) {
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

    /**
     * Raccourci pour parler à Bart.
     *
     * @return la réplique de Bart
     */
    public String talkToBart() {
        return talkTo(NpcId.BART);
    }

    /**
     * @param id identifiant du PNJ
     * @return nom du PNJ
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
     * Ouvre le mini-jeu du bug, seulement si le joueur est devant le PC du Meetup
     * (la salle autorise USE_MEETUP_PC), que la quête DiversionQuest est en cours
     * et que le bug n'est pas déjà réparé.
     *
     * @return le mini-jeu, ou null si les conditions ne sont pas remplies
     */
    public MiniGame openBugGame() {
        Room room = player.getCurrentRoom();

        if (room == null || !room.allows(InteractionType.USE_MEETUP_PC)) {
            return null;
        }
        if (!(questLog.getCurrent() instanceof DiversionQuest)) {
            return null;
        }

        MiniGame bugGame = prank.startBugGame();

        if (bugGame.isFinished()) {
            return null;
        }

        return bugGame;
    }

    /**
     * Envoie une réponse au mini-jeu du bug.
     *
     * <p>Quand le bug est réparé, la quête DiversionQuest est terminée (le joueur reçoit
     * le DiagnosticFile), le temps du mini-jeu est dépensé et Thomas et Kylian ont
     * encore des répliques à dire.</p>
     *
     * @param answer la réponse du joueur
     * @return le texte suivant à afficher, ou null si les conditions ne sont pas remplies
     */
    public String submitBugAnswer(String answer) {
        Quest currentQuest = questLog.getCurrent();

        if (!(currentQuest instanceof DiversionQuest)) {
            return null;
        }

        MiniGame bugGame = prank.startBugGame();

        if (!bugGame.isFinished()) {
            bugGame.submit(answer);

            if (bugGame.isWon()) {
                questLog.complete(currentQuest);    // récompense : le DiagnosticFile
                clock.spend(ActionCost.CODE_BUG);   // 10 minutes
                bugDialoguePending = true;          // Thomas et Kylian le disent
            }
        }

        return bugGame.getPrompt();
    }

    /**
     * Vérifie si Thomas et Kylian ont encore des répliques à dire après le bug.
     *
     * @return vrai si le bug est réparé et que leur dialogue n'est pas fini
     */
    public boolean hasBugDialoguePending() {
        return bugDialoguePending;
    }

    /**
     * Tente de récupérer la MasterKey dans le bureau d'Adrien.
     *
     * @return true si la quête est terminée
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
}