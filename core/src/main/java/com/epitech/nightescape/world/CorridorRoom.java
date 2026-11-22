package com.epitech.nightescape.world;

/**
 * Un couloir : il sert seulement à relier des salles, le joueur n'y fait rien.
 */
public abstract class CorridorRoom extends Room {

    /**
     * Crée un couloir avec son identifiant et son étage.
     * @param id identifiant unique du couloir
     * @param floor numéro de l'étage
     */
    protected CorridorRoom(String id, int floor) {
        super(id, floor);
    }
}
