package com.epitech.nightescape.world;

import java.util.List;

/**
 * Une salle où le joueur peut agir (parler, lire, ramasser...).
 * Chaque salle interactive dit elle-même ce qu'on peut y faire.
 */
public abstract class InteractiveRoom extends Room {

    /**
     * Crée une salle interactive avec son identifiant et son étage.
     * @param id identifiant unique de la salle
     * @param floor numéro de l'étage où se trouve la salle
     */
    protected InteractiveRoom(String id, int floor) {
        super(id, floor);
    }

    /** Chaque salle interactive doit donner la liste de ses interactions. */
    @Override
    public abstract List<InteractionType> getInteractions();
}
