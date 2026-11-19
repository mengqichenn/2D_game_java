package com.epitech.nightescape.world;

import java.util.List;

/**
 * L'open space : la salle de départ, où se trouvent Tara et le gâteau.
 */
public class OpenSpaceRoom extends InteractiveRoom {

    /** Crée la salle. */
    public OpenSpaceRoom() {
        super("open_space", 0);
    }

    /** Ce que le joueur peut faire ici. */
    @Override
    public List<InteractionType> getInteractions() {
        return List.of(InteractionType.TALK, InteractionType.TAKE_CAKE);
    }
}
