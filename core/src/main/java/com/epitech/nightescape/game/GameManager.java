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
        clock = new GameClock();
        player = new Player();
        building = RoomFactory.createBuilding();

        // Le joueur commence réellement dans l'open space.
        Room openSpace = building.getRoom("open_space");
        player.setCurrentRoom(openSpace);

        currentRoom = RoomId.OPEN_SPACE;

        // Inscription des salles comme observateurs de l'horloge.
        for (Room room : building.getRoomsOfFloor(5)) {
            clock.addObserver(room);
        }

        for (Room room : building.getRoomsOfFloor(4)) {
            clock.addObserver(room);
        }

        for (Room room : building.getRoomsOfFloor(-1)) {
            clock.addObserver(room);
        }

        // Adrien.
        director = new DirectorNpc();
        building.getRoom("adrien_office").addNpc(director);
        clock.addObserver(director);

        // Tara.
        tara = new LogisticsNpc(director, clock);
        building.getRoom("hub").addNpc(tara);

        // Journal des quêtes.
        questLog = new QuestLog(player, clock, director);

        // Bart.
        bart = new OrganizerNpc();

        // État initial.
        candy = null;
        candyPickedUp = false;
        bartLine = 0;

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