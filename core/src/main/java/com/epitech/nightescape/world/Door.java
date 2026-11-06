package com.epitech.nightescape.world;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.items.Key;

/**
 * Représente une porte qui permet d'accéder à une autre salle.
 */
public class Door {

    private String id;
    private Room leadsTo;
    private boolean locked;
    private boolean lockedBySystem;
    private String requiredItemId;

    /**
     * Crée une porte avec ses informations.
     */
    public Door(String id, Room leadsTo, boolean locked,
                boolean lockedBySystem, String requiredItemId) {
        this.id = id;
        this.leadsTo = leadsTo;
        this.locked = locked;
        this.lockedBySystem = lockedBySystem;
        this.requiredItemId = requiredItemId;
    }

    /**
     * Vérifie si le joueur peut passer par la porte.
     */
    public boolean canPass(Player player) {
        return !locked && !lockedBySystem;
    }

    /**
     * Vérifie si une clé peut ouvrir cette porte.
     */
    public boolean canBeUnlockedBy(Key key) {
        return key != null && key.opens(this);
    }

    /**
     * Déverrouille la porte.
     */
    public void unlock() {
        locked = false;
    }

    /** Retourne l'identifiant de la porte. */
    public String getId() {
        return id;
    }

    /** Retourne la salle accessible par cette porte. */
    public Room getLeadsTo() {
        return leadsTo;
    }

    /** Indique si la porte est verrouillée. */
    public boolean isLocked() {
        return locked;
    }

    /** Indique si la porte est verrouillée par le système. */
    public boolean isLockedBySystem() {
        return lockedBySystem;
    }

    /** Retourne l'identifiant de l'objet nécessaire. */
    public String getRequiredItemId() {
        return requiredItemId;
    }
}