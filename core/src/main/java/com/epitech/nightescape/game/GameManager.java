package com.epitech.nightescape.game;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.LogisticsNpc;
import com.epitech.nightescape.entities.OrganizerNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.factories.RoomFactory;
import com.epitech.nightescape.items.Candy;
import com.epitech.nightescape.quests.MasterKeyQuest;
import com.epitech.nightescape.quests.Quest;
import com.epitech.nightescape.quests.QuestLog;
import com.epitech.nightescape.world.Building;
import com.epitech.nightescape.world.Room;
import com.epitech.nightescape.factories.NpcFactory;
import java.util.List;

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

    private Candy candy;
    private boolean candyPickedUp;
    private int bartLine;

    private RoomId currentRoom;

    /** Crée une nouvelle partie à 19h00. */
    public GameManager() {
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

    /**
     * Vérifie si le temps est écoulé.
     */
    public void checkEnd() {
        if (clock.isTimeUp() && status != GameStatus.VICTORY) {
            status = GameStatus.GAME_OVER;
        }
    }

    /**
     * Relance une nouvelle partie à 19h00 dans l'open space.
     */

    public void restart() {

    // 1. Initialisation de l'horloge
    clock = new GameClock();

    // 2. Création du bâtiment
    building = RoomFactory.createBuilding();

    // 3. Création du directeur
    director = new DirectorNpc();

    Room adrienOffice = building.getRoom("adrien_office");

    if (adrienOffice != null) {
        adrienOffice.addNpc(director);
    }

    // 4. Création de la factory
    NpcFactory npcFactory = new NpcFactory(clock, director);

    // 5. Création de Tara
    tara = (LogisticsNpc) npcFactory.createNpc("tara");

    Room openSpace = building.getRoom("open_space");

    if (openSpace != null) {
        openSpace.addNpc(tara);
    }

    // 6. Création de Bart
    bart = (OrganizerNpc) npcFactory.createNpc("bart");

    Room foyer = building.getRoom("foyer");

    if (foyer != null) {
        foyer.addNpc(bart);
    }

    // 7. Création du joueur
    player = new Player();
    player.setCurrentRoom(openSpace);

    currentRoom = RoomId.OPEN_SPACE;

    // 8. Abonnement des salles à l'horloge
    for (Room room : building.getRoomsOfFloor(5)) {
        clock.addObserver(room);
    }

    for (Room room : building.getRoomsOfFloor(4)) {
        clock.addObserver(room);
    }

    for (Room room : building.getRoomsOfFloor(-1)) {
        clock.addObserver(room);
    }

    // 9. Les PNJ observent aussi l'horloge
    clock.addObserver(director);
    clock.addObserver(tara);
    clock.addObserver(bart);

    // 10. Journal des quêtes
    questLog = new QuestLog(player, clock, director);

    // 11. Réinitialisation des objets
    candy = null;
    candyPickedUp = false;
    bartLine = 0;

    // 12. État initial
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

        currentRoom = room;
        player.setCurrentRoom(destination);

        clock.spend(ActionCost.ENTER_ROOM);
    }

    /** @return true si le bonbon a déjà été ramassé */
    public boolean isCandyPickedUp() {
        return candyPickedUp;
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
     * Dialogue avec Bart.
     *
     * @return prochaine réplique, ou null si le dialogue est terminé
     */
    public String talkToBart() {
        if (bartLine == 0) {
            startBartConversation();
        }

        List<String> lines = bart.getLastLines();

        if (bartLine < lines.size()) {
            String line = lines.get(bartLine);
            bartLine++;
            return line;
        }

        bartLine = 0;
        return null;
    }

    /** Démarre le dialogue avec Bart. */
    private void startBartConversation() {
        if (player.getInventory().has("candy")) {
            bart.trade(candy, player);
            player.getInventory().remove(candy);
        } else {
            bart.interact(null);
        }

        clock.spend(ActionCost.TALK);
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
                || !"adrien_office".equals(room.getId())
                || director.isPresent()
                || !(currentQuest instanceof MasterKeyQuest)) {
            return false;
        }

        questLog.complete(currentQuest);

        return currentQuest.isDone();
    }
}