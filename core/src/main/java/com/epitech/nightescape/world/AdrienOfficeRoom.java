package com.epitech.nightescape.world;

import java.util.List;

/**
 * Le bureau d'Adrien, le directeur (étage 5) : on y récupère la clé principale.
 */
public class AdrienOfficeRoom extends InteractiveRoom {

    /** Crée la salle. */
    public AdrienOfficeRoom() {
        super("adrien_office", 5);
    }

    /** Ce que le joueur peut faire ici. */
    @Override
    public List<InteractionType> getInteractions() {
        return List.of(InteractionType.TALK, InteractionType.TAKE_MASTER_KEY);
    }
}
