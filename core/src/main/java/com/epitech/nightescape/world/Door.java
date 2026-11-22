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

    /**
     * Crée une porte avec sa destination et ses conditions d'accès.
     * @param id identifiant unique de la porte
     * @param leadsTo salle vers laquelle mène la porte
     * @param locked vrai si la porte est initialement verrouillée
     * @param lockedBySystem vrai si le verrouillage du système bloque le passage
     * @param requiredItemId identifiant de l'objet requis, ou null si aucun objet n'est requis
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
     * Dit si le joueur peut passer.
     * - porte verrouillée par le système : jamais
     * - porte ouverte : toujours
     * - porte fermée : seulement si le joueur a l'objet demandé
     * @param player joueur qui tente de passer
     * @return vrai si le joueur peut franchir la porte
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

    /**
     * Dit si la clé peut ouvrir cette porte.
     * @param key clé à vérifier
     * @return vrai si la clé ouvre cette porte
     */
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

    /**
     * Donne l'identifiant de la porte.
     * @return l'identifiant unique
     */
    public String getId() {
        return id;
    }

    /**
     * Donne la salle où mène la porte.
     * @return la salle de destination
     */
    public Room getLeadsTo() {
        return leadsTo;
    }

    /**
     * Dit si la porte est fermée à clé.
     * @return vrai si la porte est verrouillée
     */
    public boolean isLocked() {
        return locked;
    }

    /**
     * Dit si la porte est verrouillée par le système.
     * @return vrai si le verrouillage système est actif
     */
    public boolean isLockedBySystem() {
        return lockedBySystem;
    }

    /**
     * Donne l'identifiant de l'objet requis pour passer.
     * @return l'identifiant requis, ou null si aucun objet n'est demandé
     */
    public String getRequiredItemId() {
        return requiredItemId;
    }
}
