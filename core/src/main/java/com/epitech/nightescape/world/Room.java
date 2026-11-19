package com.epitech.nightescape.world;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.game.ClockObserver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Une salle ou un couloir du bâtiment.
 * Elle contient des PNJ et des portes.
 */
public class Room implements ClockObserver {

    // Nom unique de la salle, par exemple "foyer" ou "corridor4"
    private final String id;

    // Étage de la salle : 5, 4 ou -1 pour le sous-sol
    private final int floor;

    // Ce qu'il y a dans la salle
    private final List<Npc> npcs = new ArrayList<>();
    private final List<Door> doors = new ArrayList<>();

    /** Crée une salle avec son identifiant et son étage. */
    public Room(String id, int floor) {
        this.id = id;
        this.floor = floor;
    }

    /** Donne l'identifiant de la salle. */
    public String getId() {
        return id;
    }

    /** Donne l'étage de la salle. */
    public int getFloor() {
        return floor;
    }

    /**
     * Donne ce que le joueur peut faire dans cette salle.
     * Par défaut rien : les salles interactives redéfinissent cette méthode.
     */
    public List<InteractionType> getInteractions() {
        return List.of();
    }

    /** Dit si le joueur peut faire cette action dans cette salle. */
    public boolean allows(InteractionType type) {
        return getInteractions().contains(type);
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

    /** Donne les PNJ de la salle (liste en lecture seule). */
    public List<Npc> getNpcs() {
        return Collections.unmodifiableList(npcs);
    }

    /** Donne les portes de la salle (liste en lecture seule). */
    public List<Door> getDoors() {
        return Collections.unmodifiableList(doors);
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