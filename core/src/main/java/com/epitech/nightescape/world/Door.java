package com.epitech.nightescape.world;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.items.Key;

/**
 * Une porte qui mène vers une autre salle.
 */
public class Door {

    // Nom unique de la porte
    private final String id;

    // La salle où mène la porte
    private final Room leadsTo;

    // Vrai si la porte est fermée à clé
    private boolean locked;

    // Vrai si le système a verrouillé la porte (rien ne peut l'ouvrir)
    private final boolean lockedBySystem;

    // Id de l'objet à avoir pour passer (null si aucun objet n'est demandé)
    private final String requiredItemId;

    /** Crée une porte avec ses informations. */
    public Door(String id, Room leadsTo, boolean locked,
                boolean lockedBySystem, String requiredItemId) {
        this.id = id;
        this.leadsTo = leadsTo;
        this.locked = locked;
        this.lockedBySystem = lockedBySystem;
        this.requiredItemId = requiredItemId;
    }

    /**
     * Dit si le joueur peut passer.
     * - porte verrouillée par le système : jamais
     * - porte ouverte : toujours
     * - porte fermée : seulement si le joueur a l'objet demandé
     */
    public boolean canPass(Player player) {
        if (lockedBySystem) {
            return false;
        }
        if (!locked) {
            return true;
        }
        if (player == null || requiredItemId == null) {
            return false;
        }
        return player.getInventory().has(requiredItemId);
    }

    /** Dit si une clé peut ouvrir cette porte. */
    public boolean canBeUnlockedBy(Key key) {
        return key != null && key.opens(this);
    }

    /**
     * Déverrouille la porte.
     * Une porte verrouillée par le système reste bloquée (canPass la refuse).
     */
    public void unlock() {
        locked = false;
    }

    /** Donne l'identifiant de la porte. */
    public String getId() {
        return id;
    }

    /** Donne la salle où mène la porte. */
    public Room getLeadsTo() {
        return leadsTo;
    }

    /** Dit si la porte est fermée à clé. */
    public boolean isLocked() {
        return locked;
    }

    /** Dit si la porte est verrouillée par le système. */
    public boolean isLockedBySystem() {
        return lockedBySystem;
    }

    /** Donne l'id de l'objet demandé pour passer. */
    public String getRequiredItemId() {
        return requiredItemId;
    }
}