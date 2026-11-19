package com.epitech.nightescape.world;

import java.util.List;

/**
 * La salle Tolkien (étage 5) : on y lit la carte pour récupérer le post-it.
 */
public class TolkienRoom extends InteractiveRoom {

    /** Crée la salle. */
    public TolkienRoom() {
        super("tolkien", 5);
    }

    /** Ce que le joueur peut faire ici. */
    @Override
    public List<InteractionType> getInteractions() {
        return List.of(InteractionType.TALK, InteractionType.READ_MAP);
    }
}
