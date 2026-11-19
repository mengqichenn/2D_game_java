package com.epitech.nightescape.world;

import java.util.List;

/**
 * Le hub de l'étage 4 : Tara, le bonbon et le terminal.
 */
public class HubRoom extends InteractiveRoom {

    /** Crée la salle. */
    public HubRoom() {
        super("hub", 4);
    }

    /** Ce que le joueur peut faire ici. */
    @Override
    public List<InteractionType> getInteractions() {
        return List.of(InteractionType.TALK, InteractionType.TAKE_CANDY, InteractionType.USE_TERMINAL);
    }
}
