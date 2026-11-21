package com.epitech.nightescape.world;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.items.Inventory;

/**
 * Porte du sous-sol (couloir de l'étage 3).
 * Le joueur passe seulement si les trois conditions sont réunies :
 * il a les 4 objets, Pascal a levé le verrou, et l'heure du rassemblement (21h) est passée.
 */
public class SecurityDoor extends Door {

    // Les 4 objets à avoir dans l'inventaire pour passer
    private static final String[] REQUIRED_ITEMS = {
        "volunteer_badge", "master_key", "password_note", "diagnostic_file"
    };

    // Vrai tant que Pascal n'a pas levé le verrou administratif
    private boolean adminLock = true;

    // Vrai tant que Hugo surveille le couloir (jusqu'à 21h)
    private boolean corridorWatched = true;

    /** Crée la porte du sous-sol (fermée, pas verrouillée par le système). */
    public SecurityDoor(String id, Room leadsTo) {
        super(id, leadsTo, true, false, null);
    }

    /** Lève le verrou administratif (appelée par Pascal). */
    public void liftAdminLock() {
        adminLock = false;
    }

    /** Change la surveillance du couloir (appelée par MeetupRoom à 21h). */
    public void setCorridorWatched(boolean watched) {
        corridorWatched = watched;
    }

    /** Dit si le verrou administratif est encore actif. */
    public boolean isAdminLocked() {
        return adminLock;
    }

    /** Dit si Hugo surveille encore le couloir. */
    public boolean isCorridorWatched() {
        return corridorWatched;
    }

    /**
     * Dit si le joueur peut passer :
     * verrou de Pascal levé, couloir plus surveillé, et les 4 objets en main.
     */
    @Override
    public boolean canPass(Player player) {
        if (player == null || adminLock || corridorWatched) {
            return false;
        }
        Inventory inventory = player.getInventory();
        for (String itemId : REQUIRED_ITEMS) {
            if (!inventory.has(itemId)) {
                return false;
            }
        }
        return true;
    }
} 