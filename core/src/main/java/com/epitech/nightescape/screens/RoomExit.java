package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;

/**
 * Une sortie de salle : une zone qui mène à une autre salle.
 * Ne contient que des données (où est la sortie, où elle mène, où le joueur arrive).
 */
public class RoomExit {

    private final Rectangle zone;
    private final RoomId targetRoom;
    private final float spawnX;
    private final float spawnY;

    /**
     * @param zone       la zone devant la porte (ESPACE pour sortir)
     * @param targetRoom la salle où mène la sortie
     * @param spawnX     position x du joueur à l'arrivée
     * @param spawnY     position y du joueur à l'arrivée
     */
    public RoomExit(Rectangle zone, RoomId targetRoom, float spawnX, float spawnY) {
        this.zone = zone;
        this.targetRoom = targetRoom;
        this.spawnX = spawnX;
        this.spawnY = spawnY;
    }

    /** @return la zone devant la porte */
    public Rectangle getZone() {
        return zone;
    }

    /** @return la salle où mène la sortie */
    public RoomId getTargetRoom() {
        return targetRoom;
    }

    /** @return position x du joueur à l'arrivée */
    public float getSpawnX() {
        return spawnX;
    }

    /** @return position y du joueur à l'arrivée */
    public float getSpawnY() {
        return spawnY;
    }
}
