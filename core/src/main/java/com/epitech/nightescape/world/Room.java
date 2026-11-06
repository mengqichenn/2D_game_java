package com.epitech.nightescape.world;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.items.Item;
import com.epitech.nightescape.game.ClockObserver;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente une salle ou un couloir du bâtiment.
 */
public class Room implements ClockObserver {

    private String id;
    private int floor;
    private boolean restricted;

    // Liste des personnages présents dans la salle.
    private List<Npc> npcs = new ArrayList<>();

    // Liste des objets présents dans la salle.
    private List<Item> items = new ArrayList<>();

    // Liste des portes de la salle.
    private List<Door> doors = new ArrayList<>();

    /**
     * Crée une salle avec son identifiant, son étage et son statut d'accès.
     */
    public Room(String id, int floor, boolean restricted) {
        this.id = id;
        this.floor = floor;
        this.restricted = restricted;
    }

    /** Retourne l'identifiant de la salle. */
    public String getId() {
        return id;
    }

    /** Retourne l'étage de la salle. */
    public int getFloor() {
        return floor;
    }

    /** Indique si la salle est réservée ou restreinte. */
    public boolean isRestricted() {
        return restricted;
    }

    /**
     * Retourne la liste des objets présents dans la salle.
     */
    public List<Item> search(Player player) {
        return new ArrayList<>(items);
    }

    /**
     * Met à jour la salle lorsque le temps de jeu change.
     */
    @Override
    public void onTimeChanged(int minutes) {

    }
}