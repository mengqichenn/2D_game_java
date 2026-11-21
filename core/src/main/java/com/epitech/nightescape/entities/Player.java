package com.epitech.nightescape.entities;

import com.epitech.nightescape.items.Inventory;
import com.epitech.nightescape.world.Room;

/** Player controlé */
public class Player extends Character {

    private Inventory inventory = new Inventory();
    private Room currentRoom;

    /**
     * Fait parler le joueur à un PNJ.
     * Ne fait rien s'il n'y a personne devant le joueur,
     * ou si le PNJ n'est pas encore présent dans la salle.
     */
    public void interact(Npc target) {
        if (target == null) {
            return;
        }
        if (!target.isPresent()) {
            return;
        }
        target.interact(this);
    }

    /** Inventaire player */
    public Inventory getInventory() {
        return inventory;
    }

    /** Renvoie la room actuelle du player */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /** Déplace le player dans une autre salle */
    public void setCurrentRoom(Room room) {
        this.currentRoom = room;
    }

    /**
     * Met à jour le joueur à chaque image (pas encore utilisé).
     *
     * @param delta le temps écoulé depuis l'image précédente, en secondes
     */
    @Override
    public void update(float delta) {
        // rien à faire ici : c'est PlayerView qui déplace et dessine le joueur
    }
}