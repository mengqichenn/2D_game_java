package com.epitech.nightescape.world;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.ClockObserver;
import com.epitech.nightescape.items.Item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Une salle ou un couloir du bâtiment.
 * Elle contient des PNJ, des objets et des portes.
 */
public class Room implements ClockObserver {

    // Nom unique de la salle, par exemple "foyer" ou "corridor4"
    private final String id;

    // Étage de la salle : 5, 4, 3 ou -1 pour le sous-sol
    private final int floor;

    // Vrai si la salle est réservée
    private final boolean restricted;

    // Ce qu'il y a dans la salle
    private final List<Npc> npcs = new ArrayList<>();
    private final List<Item> items = new ArrayList<>();
    private final List<Door> doors = new ArrayList<>();

    /** Crée une salle avec son identifiant, son étage et son accès. */
    public Room(String id, int floor, boolean restricted) {
        this.id = id;
        this.floor = floor;
        this.restricted = restricted;
    }

    /** Donne l'identifiant de la salle. */
    public String getId() {
        return id;
    }

    /** Donne l'étage de la salle. */
    public int getFloor() {
        return floor;
    }

    /** Dit si la salle est réservée. */
    public boolean isRestricted() {
        return restricted;
    }

    /** Pose un objet dans la salle. */
    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    /** Retire un objet de la salle (quand le joueur le ramasse). */
    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    /** Ajoute un PNJ dans la salle. */
    public void addNpc(Npc npc) {
        if (npc != null) {
            npcs.add(npc);
        }
    }

    /** Ajoute une porte à la salle. */
    public void addDoor(Door door) {
        if (door != null) {
            doors.add(door);
        }
    }

    /** Donne les objets de la salle (liste en lecture seule). */
    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    /** Donne les PNJ de la salle (liste en lecture seule). */
    public List<Npc> getNpcs() {
        return Collections.unmodifiableList(npcs);
    }

    /** Donne les portes de la salle (liste en lecture seule). */
    public List<Door> getDoors() {
        return Collections.unmodifiableList(doors);
    }

    /**
     * Fouille la salle et donne les objets trouvés.
     * La salle ne change pas : pour prendre un objet, on appelle removeItem.
     */
    public List<Item> search(Player player) {
        return new ArrayList<>(items);
    }

    /**
     * Appelée par l'horloge quand le temps avance.
     * Une salle normale ne fait rien, seule MeetupRoom réagit (à 23h).
     */
    @Override
    public void onTimeChanged(int minutes) {
        // rien à faire ici
    }
}