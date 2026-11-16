package com.epitech.nightescape.game;

import com.epitech.nightescape.entities.OrganizerNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.items.Candy;
import java.util.List;

/**
 * Le MODÈLE de la partie en cours : les règles du jeu, sans rien d'affichage.
 *
 * <p>Cette classe ne contient aucun import libGDX : elle ne sait ni dessiner,
 * ni lire le clavier. Elle peut donc être testée avec JUnit.
 * Le contrôleur ({@code GameController}) l'appelle, la vue lit son état.</p>
 */
public class GameSession {

    /** Le joueur et son inventaire. */
    private final Player hero = new Player();

    /** L'horloge du jeu (19h00 → minuit). */
    private final GameClock clock = new GameClock();

    /** Bart, l'organisateur du foyer. */
    private final OrganizerNpc bart = new OrganizerNpc();

    /** Le bonbon, une fois ramassé. */
    private Candy candy;

    /** Vrai quand le bonbon a été ramassé. */
    private boolean candyPickedUp = false;

    /** Numéro de la réplique de Bart en cours (0 = pas de dialogue). */
    private int bartLine = 0;

    /** La salle où se trouve le joueur. La partie commence dans l'open space (Foyer). */
    private RoomId currentRoom = RoomId.OPEN_SPACE;

    /** @return le joueur */
    public Player getHero() {
        return hero;
    }

    /** @return l'horloge du jeu */
    public GameClock getClock() {
        return clock;
    }

    /** @return la salle où se trouve le joueur */
    public RoomId getCurrentRoom() {
        return currentRoom;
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
        return requiredItemId == null || hero.getInventory().has(requiredItemId);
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
        hero.getInventory().add(candy);
        clock.spend(ActionCost.USE_ITEM);
        return true;
    }

    /**
     * Le joueur parle à Bart. Chaque appel renvoie la réplique suivante.
     * Au premier appel, Bart échange le bonbon contre le badge si le joueur
     * l'a, et la discussion coûte 2 minutes.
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

    /** Début d'un dialogue avec Bart : échange éventuel + temps qui passe. */
    private void startBartConversation() {
        if (hero.getInventory().has("candy")) {
            bart.trade(candy, hero);
            hero.getInventory().remove(candy);
        } else {
            bart.interact(null);
        }
        clock.spend(ActionCost.TALK);
    }
}
