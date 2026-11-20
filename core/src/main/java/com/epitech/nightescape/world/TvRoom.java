package com.epitech.nightescape.world;

import java.util.List;

/**
 * La salle TV (étage 5) : son PC contient les journaux d'activité.
 */
public class TvRoom extends InteractiveRoom {

    /** Crée la salle. */
    public TvRoom() {
        super("tv_room", 5);
    }

    /** Ce que le joueur peut faire ici. */
    @Override
    public List<InteractionType> getInteractions() {
        return List.of(InteractionType.READ_ACTIVITY_LOGS);
    }
}
