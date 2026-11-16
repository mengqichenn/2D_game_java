package com.epitech.nightescape.game;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.LogisticsNpc;
import com.epitech.nightescape.entities.OrganizerNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.factories.RoomFactory;
import com.epitech.nightescape.items.Candy;
import com.epitech.nightescape.items.PasswordNote;
import com.epitech.nightescape.quests.MasterKeyQuest;
import com.epitech.nightescape.quests.Quest;
import com.epitech.nightescape.quests.QuestLog;
import com.epitech.nightescape.world.Building;
import com.epitech.nightescape.world.Room;
import java.util.List;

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
    private Candy candy;    // Le bonbon, une fois ramassé.
    private boolean candyPickedUp;  // Vrai quand le bonbon a été ramassé.
    private boolean passwordNoteTaken;  // Vrai quand le post-it de la carte a été récupéré.
    private int bartLine;   // Numéro de la réplique de Bart en cours (0 = pas de dialogue).
    private boolean bartMet;    // Vrai quand le joueur a déjà parlé une fois à Bart.
    private RoomId currentRoom; // La salle où se trouve le joueur (côté affichage).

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
        candy = null;
        candyPickedUp = false;
        passwordNoteTaken = false;
        bartLine = 0;
        bartMet = false;
        currentRoom = RoomId.OPEN_SPACE;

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
        currentRoom = room;
        clock.spend(ActionCost.ENTER_ROOM);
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
     * Le joueur parle à Bart. Chaque appel renvoie la réplique suivante.
     * La première conversation est toujours la présentation de Bart (il demande
     * à manger). Aux suivantes, il échange le bonbon contre le badge si le joueur
     * l'a. Chaque conversation coûte 2 minutes.
     *
     * @return la réplique de Bart, ou {@code null} quand le dialogue est fini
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

    /** Début d'un dialogue avec Bart : présentation ou échange, + temps qui passe. */
    private void startBartConversation() {
        if (bartMet && player.getInventory().has("candy")) {
            bart.trade(candy, player);
            player.getInventory().remove(candy);
        } else {
            bart.interact(null);
        }
        bartMet = true;
        clock.spend(ActionCost.TALK);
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
