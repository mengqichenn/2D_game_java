package com.epitech.nightescape.world;

import java.util.List;

/**
 * Le foyer (étage 4), où se trouve Bart.
 */
public class FoyerRoom extends InteractiveRoom {

    /** Crée la salle. */
    public FoyerRoom() {
        super("foyer", 4);
    }

    /** Ce que le joueur peut faire ici. */
    @Override
    public List<InteractionType> getInteractions() {
        return List.of(InteractionType.TALK);
    }
}
