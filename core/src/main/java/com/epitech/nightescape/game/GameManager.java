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
import com.epitech.nightescape.entities.CaptiveNpc;
import com.epitech.nightescape.entities.CameoNpc;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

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
    /** Thomas et Kylian (un seul PNJ partagé), au meetup. */
    private PrankNpc prank;
    private AntagonistNpc hugo;
    private CaptiveNpc pon;
    private CameoNpc christophe;
    private CameoNpc mengqi;
    private CameoNpc meryeme;
    private CameoNpc lea;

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

    /** Vrai si le joueur a donné un mauvais mot à Pascal : Bart lui donnera alors un indice. */
    private boolean pascalWordFailed;
    private boolean ponBadgePending;

    private boolean directorMet = false;

    private RoomId currentRoom;
    private RoomId taraRoom;

    private boolean terminalDialoguePending;
    private ReminderNotifier reminderNotifier;

    /**Vrai quand les journaux d'activité dans la salle TV ont été lus. */
    private boolean activityLogsRead = false;

    /** Vrai quand le meetup est débloqué. */
    private boolean meetupUnlocked = false;

    /** Vrai quand le bug est réparé mais que Thomas et Kylian ont encore des répliques à dire. */
    private boolean bugDialoguePending = false;

    /** Vrai quand l'easter egg de Hugo doit s'afficher (une seule fois, à la fin du dialogue de Thomas et Kylian). */
    private boolean easterEggPending = false;


    /** Les répliques de fin (victoire ou défaite), lues une par une. */
    private List<String> endingLines = new ArrayList<>();

    /** Qui dit chaque réplique de fin (même ordre que endingLines). */
    private List<String> endingSpeakers = new ArrayList<>();

    /** Numéro de la prochaine réplique de fin à lire. */
    private int endingIndex = 0;


    /** Nombre de documents à lire sur le PC de Hugo pour finir la quête 8. */
    private static final int BASEMENT_DOCUMENT_COUNT = 4;

    /** Les documents du PC de Hugo déjà lus (quête 8), rangés par id. */
    private Set<String> basementDocumentsRead = new HashSet<>();

    /** Vrai quand Hugo est arrivé et doit parler au joueur (fin de la quête 8). */
    private boolean hugoConfrontPending = false;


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

        // Réinitialisation des variables de la partie
        activityLogsRead = false;
        meetupUnlocked = false;

        clock = new GameClock();
        building = RoomFactory.createBuilding();

        reminderNotifier = new ReminderNotifier();
        clock.addObserver(reminderNotifier);

        // Création des PNJ
        director = new DirectorNpc();

        NpcFactory npcFactory = new NpcFactory(clock, director);

        tara = (LogisticsNpc) npcFactory.createNpc("tara");
        bart = (OrganizerNpc) npcFactory.createNpc("bart");
        prank = (PrankNpc) npcFactory.createNpc("thomas_kylian");
        pascal = new AdminNpc();
        hugo = (AntagonistNpc) npcFactory.createNpc("hugo");
        pon = (CaptiveNpc) npcFactory.createNpc("pon");
        christophe = (CameoNpc) npcFactory.createNpc("christophe");
        mengqi = (CameoNpc) npcFactory.createNpc("mengqi");
        meryeme = (CameoNpc) npcFactory.createNpc("meryeme");
        lea = (CameoNpc) npcFactory.createNpc("lea");

        // Placement des PNJ dans les salles
        Room adrienOffice = building.getRoom("adrien_office");
        if (adrienOffice != null) {
            adrienOffice.addNpc(director);
        }

        Room openSpace = building.getRoom("open_space");
        if (openSpace != null) {
            openSpace.addNpc(tara);
        }

        // les quatre membres de l'équipe sont dans la salle LAN (openspace MSC)
        Room openspaceMsc = building.getRoom("openspace_msc");
        if (openspaceMsc != null) {
            openspaceMsc.addNpc(christophe);
            openspaceMsc.addNpc(mengqi);
            openspaceMsc.addNpc(meryeme);
            openspaceMsc.addNpc(lea);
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
            meetup.addNpc(prank);
        }

        Room basement = building.getRoom("basement");
        if (basement != null) {
        basement.addNpc(hugo);
        basement.addNpc(pon);   
        }  

        // Association des PNJ à leurs identifiants
        npcs = new EnumMap<>(NpcId.class);

        npcs.put(NpcId.BART, bart);
        npcs.put(NpcId.PASCAL, pascal);
        npcs.put(NpcId.TARA, tara);
        npcs.put(NpcId.ADRIEN, director);
        npcs.put(NpcId.HUGO, hugo);
        npcs.put(NpcId.PON, pon);
        npcs.put(NpcId.CHRISTOPHE, christophe);
        npcs.put(NpcId.MENGQI, mengqi);
        npcs.put(NpcId.MERYEME, meryeme);
        npcs.put(NpcId.LEA, lea);   
        // Thomas et Kylian sont un seul PNJ : trois identifiants, un même objet
        npcs.put(NpcId.THOMAS, prank);
        npcs.put(NpcId.KYLIAN, prank);
        npcs.put(NpcId.THOMAS_KYLIAN, prank);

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
        directorMet = false;

        bartTradePending = false;
        pascalWordFailed = false;
        ponBadgePending = false;
        terminalDialoguePending = false;
        bugDialoguePending = false;
        easterEggPending = false;
        endingLines = new ArrayList<>();
        endingSpeakers = new ArrayList<>();
        endingIndex = 0;
        basementDocumentsRead = new HashSet<>();
        hugoConfrontPending = false;

        status = GameStatus.RUNNING;
    }


    /** @return le joueur */
    public Player getPlayer() {
        return player;
    }

    /**
     * Donne le journal de quêtes.
     *
     * @return le journal de quêtes de la partie
     */
    public QuestLog getQuestLog() {
        return questLog;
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

        // Les escaliers relient les couloirs des étages 4 et 5 : ils coûtent plus cher qu'une porte
        boolean usesStairs = (currentRoom == RoomId.CORRIDOR_4 && room == RoomId.CORRIDOR_5)
                || (currentRoom == RoomId.CORRIDOR_5 && room == RoomId.CORRIDOR_4);

        currentRoom = room;
        player.setCurrentRoom(destination);

        clock.spend(usesStairs ? ActionCost.STAIRS : ActionCost.ENTER_ROOM);
        updateBasementQuest(room);
    }

    /**
     * Fait arriver Hugo au sous-sol. Il n'est pas là quand le joueur entre : il
     * arrive pendant que le joueur découvre les preuves (message vocal de Pon).
     * Sans effet s'il est déjà arrivé.
     */
    public void hugoArrives() {
        if (!hugo.isPresent()) {
            hugo.arrive();
        }
    }


    /**
     * Le joueur lit un document sur le PC de Hugo (quête 8).
     * Quand les 4 documents sont lus : la quête 8 se termine (les preuves vont
     * dans l'inventaire), Hugo arrive et la quête 9 (défense finale) démarre.
     *
     * @param documentId l'id du document lu
     */
    public void readBasementDocument(String documentId) {
        Quest currentQuest = questLog.getCurrent();
        if (currentRoom != RoomId.BASEMENT || !(currentQuest instanceof FindPonQuest)) {
            return;
        }

        basementDocumentsRead.add(documentId);   // un Set : relire ne compte qu'une fois

        if (basementDocumentsRead.size() == BASEMENT_DOCUMENT_COUNT) {
            questLog.complete(currentQuest);
            hugoArrives();
            hugoConfrontPending = true;   // Hugo parlera au joueur dès qu'il quitte le PC
            for (Quest quest : questLog.getAvailable()) {
                if (quest instanceof FinalDefenseQuest) {
                    questLog.start(quest);
                    break;
                }
            }
        }
    }

    /**
     * Dit si Hugo doit parler au joueur tout de suite (il vient d'arriver).
     * Reste vrai jusqu'à la fin de sa conversation.
     *
     * @return vrai si Hugo attend d'affronter le joueur
     */
    public boolean hasHugoConfrontPending() {
        return hugoConfrontPending && currentRoom == RoomId.BASEMENT;
    }

    /**
    * Gère la quête 7 (accéder au sous-sol) : elle démarre dès qu'elle est disponible
    * (compte de Pascal restauré et 21h passées), et elle se termine quand le joueur
    * entre au sous-sol.
    *
    * @param room la salle que le joueur vient d'atteindre
    */
    private void updateBasementQuest(RoomId room) {
        // Démarrage
        for (Quest quest : questLog.getAvailable()) {
            if (quest instanceof BasementAccessQuest) {
                questLog.start(quest);
                break;
            }
        }

        // Fin : le joueur est arrivé au sous-sol
        Quest currentQuest = questLog.getCurrent();

                if (room == RoomId.BASEMENT && currentQuest instanceof BasementAccessQuest) {
            questLog.complete(currentQuest);

            // Quête 8 : retrouver Pon, elle démarre dès l'arrivée au sous-sol
            for (Quest quest : questLog.getAvailable()) {
                if (quest instanceof FindPonQuest) {
                    questLog.start(quest);
                    break;
                }
            }
        }
    }

    


    /**
     * Dit si c'est l'heure du rassemblement : à 21h00, les étudiants se retrouvent au Meetup
     * et les couloirs se vident.
     *
     * @return vrai à partir de la minute {@link TimeEvent#GATHERING}
     */
    private boolean hasGathered() {
        return clock.getMinutesElapsed() >= TimeEvent.GATHERING.getMinute();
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
                if (hasGathered()) {
                    return room == RoomId.MEETUP;
                }
                return taraRoom == room;

            case ADRIEN:
                if (hasGathered()) {
                    return room == RoomId.MEETUP;
                }
                return room == RoomId.ADRIEN_OFFICE
                        && director.isPresent();

            case BART:
                // Bart reste au Foyer tant que Pascal est bloqué : il donne l'indice du mot
                if (hasGathered() && !pascal.isAccountLocked()) {
                    return room == RoomId.MEETUP;
                }
                return room == RoomId.FOYER;

            case PASCAL:
                // Pascal reste dans sa salle tant que son compte est bloqué (sinon le joueur serait coincé)
                if (hasGathered() && !pascal.isAccountLocked()) {
                    return room == RoomId.MEETUP;
                }
                return room == RoomId.TOLKIEN;

            case THOMAS:
            case KYLIAN:
            case THOMAS_KYLIAN:
                return room == RoomId.MEETUP;

            case HUGO:
                 return room == RoomId.BASEMENT && hugo.isPresent();

            case PON:
                 return room == RoomId.BASEMENT && pon.isPresent();

            case CHRISTOPHE:
            case MENGQI:
            case MERYEME:
            case LEA:
                return room == RoomId.OPENSPACE_MSC;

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

    /** @return true si le joueur a déjà vu Adrien */
    public boolean isDirectorMet() {
        return directorMet;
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
        boolean restored = pascal.restoreAccount(note, word);

        // Mauvais mot avec le post-it en main : Bart pourra aider
        if (!restored && note != null) {
            pascalWordFailed = true;
        }

        if (restored) {
        // La quête 6 est terminée
        Quest currentQuest = questLog.getCurrent();

        if (currentQuest instanceof PascalAccountQuest) {
        questLog.complete(currentQuest);
        }

        // Pascal lève le verrou administratif de la porte du sous-sol
        SecurityDoor door = findBasementDoor();

        if (door != null) {
            pascal.unlockBasement(door);
        }
    }

    return restored;
    }

    /**
    * Dit si le joueur peut donner le mot à Pascal : compte bloqué, post-it en main
    * et quête 6 en cours.
    *
    * @return vrai si la saisie du mot est permise
    */
    public boolean canGiveWordToPascal() {
        return pascal.isAccountLocked()
                && player.getInventory().has("password_note")
                && questLog.getCurrent() instanceof PascalAccountQuest;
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
    * Cherche la porte de sécurité du sous-sol dans le couloir de l'étage 4.
    *
    * @return la porte, ou null si elle n'existe pas
    */
    private SecurityDoor findBasementDoor() {
        for (Door door : building.getRoom("corridor4").getDoors()) {
            if (door instanceof SecurityDoor) {
                return (SecurityDoor) door;
            }
        }
        return null;
    }

    /**
     * Dit si le joueur peut prendre l'ascenseur vers le sous-sol.
     * Les règles (4 objets, verrou de Pascal, 21h) restent dans la porte de sécurité.
     * 
     * @return vrai si la porte du sous-sol s'ouvre pour le joueur
     */
    public boolean canEnterBasement() {
        SecurityDoor door = findBasementDoor();
        return door != null && door.canPass(player);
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

            // Déclenchement de la VolunteerBadgeQuest (1ère quête) : le moment où Adrien mentionne Bart dans sa réplique.
            if (id == NpcId.ADRIEN && line.contains("Bart") && !directorMet) {
                for (Quest quest : questLog.getAvailable()) {
                    if (quest instanceof VolunteerBadgeQuest) {
                        questLog.start(quest);
                        break;
                    }
                }
            }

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

        if ((id == NpcId.THOMAS || id == NpcId.KYLIAN) && bugDialoguePending) {
            bugDialoguePending = false;     // Toutes les répliques de Thomas et Kylian ont été lues.
            easterEggPending = true;        // C'est le moment de lancer l'easter egg de Hugo.

            for (Quest quest : questLog.getAvailable()){
                if (quest instanceof PascalAccountQuest) {
                    questLog.start(quest);
                    break;
                }
            }
        }

        if (id == NpcId.HUGO) {
            hugoConfrontPending = false;    // Toutes les répliques de Hugo ont été lues.
        }

        if (id == NpcId.PASCAL && !pascal.isAccountLocked()) {
            updateBasementQuest(currentRoom);
        }

        npcLine = 0;

        if (id == NpcId.ADRIEN) {
            directorMet = true;
        }

        return null;
    }


    /**
     * Démarre une conversation.
     */
    private void startConversation(NpcId id) {

        talkingTo = id;
        npcLine = 0;


        // Rencontre avec Tara dans le hub : démarrage de la quête du terminal
        if (id == NpcId.TARA && currentRoom == RoomId.HUB) {

            for (Quest quest : questLog.getAvailable()) {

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

        // Parler à Pascal démarre la quête 6 (compte de Pascal), si elle est disponible. 
        if (id == NpcId.PASCAL) {
            for (Quest quest : questLog.getAvailable()) {
                if (quest instanceof PascalAccountQuest) {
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
                ponBadgePending = true;
            }

        } else if (id == NpcId.BART && pascalWordFailed && pascal.isAccountLocked()) {

            // Le joueur est bloqué sur le mot de Pascal : Bart donne un indice
            bart.hintAboutPassword();

        } else if (id == NpcId.HUGO && questLog.getCurrent() instanceof FinalDefenseQuest) {

            // Défense finale : Hugo confronte le joueur
            hugo.confront(player);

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
            clock.spend(ActionCost.TERMINAL);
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
    * Indique si l'easter egg de Hugo doit s'afficher maintenant.
    * Le drapeau est remis à faux après lecture : l'easter egg ne s'affiche qu'une fois.
    *
    * @return vrai si Thomas et Kylian viennent de finir leur dialogue après le bug
    */
    public boolean consumeEasterEggPending() {
        boolean pending = easterEggPending;
        easterEggPending = false;
        return pending;
    }

    /**
     * Ouvre la Final Defense, seulement au sous-sol devant Hugo,
     * quand la quête FinalDefenseQuest est en cours. 
     * 
     * @return le mini-jeu, ou null si les conditions ne sont pas remplies.
     */
    public MiniGame openFinalDefense() {
        if (currentRoom != RoomId.BASEMENT || !hugo.isPresent()) {
            return null;
        }
        if (!(questLog.getCurrent() instanceof FinalDefenseQuest)) {
            return null;
        }

        MiniGame game = hugo.startFinalDefense();

        if (game.isFinished()) {
            return null;
        }
        return game;
    }

    /**
     * Envoie une réponse à la Final Defense.
     *
     * Quand le jeu est fini : en cas de victoire, la quête est terminée, Hugo avoue
     * et la partie passe à VICTORY ; en cas d'échec, la partie passe à GAME_OVER.
     *
     * @param answer le numéro de la reponse choisie
     * @return le texte suivant à afficher, ou null si les conditions ne sont pas remplies
     */
    public String submitFinalDefenseAnswer(String answer) {
        Quest currentQuest = questLog.getCurrent();

        if (currentRoom != RoomId.BASEMENT || !(currentQuest instanceof FinalDefenseQuest)) {
            return null;
        }

        MiniGame game = hugo.startFinalDefense();

        if (!game.isFinished()) {
            game.submit(answer);

            if (game.isFinished()) {
                clock.spend(ActionCost.FINAL_DEFENSE);

                if (game.isWon()) {
                    questLog.complete(currentQuest);
                    // Script de fin : Pon est libéré, il dit la vérité, puis Hugo avoue.
                    freePon();
                    addEndingLines("Pon", pon.getLastLines());
                    pon.tellTruth();
                    addEndingLines("Pon", pon.getLastLines());
                    hugo.confess();
                    addEndingLines("Hugo", hugo.getLastLines());
                    status = GameStatus.VICTORY;
                } else {
                    // Script de fin : une seule réplique de Hugo.
                    hugo.failDefense();
                    addEndingLines("Hugo", hugo.getLastLines());
                    status = GameStatus.GAME_OVER;
                }
            }
        }
        return game.getPrompt();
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
     * Indique si le badge de Pon doit s'afficher à la fin du dialogue avec Bart.
     * Le drapeau est remis à faux après lecture : l'affichage ne se fait qu'une fois.
     *
     * @return vrai si Bart vient de parler de Pon et que le badge n'a pas encore été montré
     */
    public boolean consumePonBadgePending() {
        boolean pending = ponBadgePending;
        ponBadgePending = false;
        return pending;
    }
    
    /**
    * Libère Pon après la réussite de la défense finale.
    */
    private void freePon() {
    if (pon != null && !pon.isFreed()) {
        pon.free();
        }
    }


    /**
     * Indique si Pon a été libéré (après la victoire à la défense finale).
     *
     * @return vrai si Pon est libre
     */
    public boolean isPonFreed() {
        return pon.isFreed();
    }

    /**
     * Ajoute des répliques au script de fin, toutes dites par la même personne.
     *
     * @param speaker le nom de la personne qui parle
     * @param lines   ses répliques, dans l'ordre
     */
    private void addEndingLines(String speaker, List<String> lines) {
        for (String line : lines) {
            endingLines.add(line);
            endingSpeakers.add(speaker);
        }
    }

    /**
     * Donne la prochaine réplique du script de fin.
     *
     * @return la réplique, ou null quand le script est terminé (ou vide)
     */
    public String nextEndingLine() {
        if (endingIndex >= endingLines.size()) {
            return null;
        }
        String line = endingLines.get(endingIndex);
        endingIndex++;
        return line;
    }

    /**
     * Donne le nom de la personne qui a dit la dernière réplique de fin lue.
     *
     * @return le nom, ou null si aucune réplique de fin n'a encore été lue
     */
    public String getEndingSpeaker() {
        if (endingIndex == 0) {
            return null;
        }
        return endingSpeakers.get(endingIndex - 1);
    }

    /**
     * Indique si toutes les répliques de fin ont été lues.
     * Vrai aussi quand il n'y en a pas (par exemple quand le temps est écoulé).
     *
     * @return vrai si le script de fin est terminé
     */
    public boolean isEndingOver() {
        return endingIndex >= endingLines.size();
    }
    
    /**
     * Vérifie si le joueur peut ouvrir les journaux d'activité (LogFile).
     *
     * @return vrai si la salle permet la lecture et que la quête est en cours ou le document déjà obtenu
     */
    public boolean canOpenActivityLogs(){
        Room room = player.getCurrentRoom();

        return room != null
                // Le joueur peut ouvrir les journaux d'activité si la salle permet l'interaction READ_ACTIVITY_LOGS
                && room.allows(InteractionType.READ_ACTIVITY_LOGS)
                // Le joueur peut ouvrir les journaux d'activité si la quête ActivityLogsQuest est en cours ou si le joueur possède déjà le document LogFile.
                && (questLog.getCurrent() instanceof ActivityLogsQuest 
                    || player.getInventory().has("activity_logs"));
    }


    /**
     * Lecture des journaux d'activité (LogFile) termine la quête ActivityLogsQuest si elle est en cours.
     *
     * @return le texte des journaux, ou null si le joueur ne peut pas les lire
     */
    public String readActivityLogs() {
        if (!canOpenActivityLogs()) {
            return null;
        }

        Quest currentQuest = questLog.getCurrent();
        if (currentQuest instanceof ActivityLogsQuest) {
            questLog.complete(currentQuest);

            // Après la lecture des logs, la quête suivante commence immédiatement.
            for (Quest quest : questLog.getAvailable()) {
                if (quest instanceof DiversionQuest) {
                    questLog.start(quest);
                    break;
                }
            }
        }

        String logs = new LogFile().read();
        activityLogsRead = true;
        return logs;
    }

    /**
     * Appelle quand le joueur quitte la salle TV.
     */
    public void exitTvRoom() {
        if (activityLogsRead) {
            meetupUnlocked = true;
        }
    }

    /**
     * Indique si le meetup est débloqué (après la lecture des journaux d'activité).
     * @return
     */
    public boolean isMeetupUnlocked() {
        return meetupUnlocked;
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