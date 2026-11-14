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

    /** Id de l'objet exigé pour franchir la porte, ou null si elle est libre. */
    private final String requiredItemId;

    /**
     * Sortie libre (aucun objet exigé).
     *
     * @param zone       la zone devant la porte (ESPACE pour sortir)
     * @param targetRoom la salle où mène la sortie
     * @param spawnX     position x du joueur à l'arrivée
     * @param spawnY     position y du joueur à l'arrivée
     */
    public RoomExit(Rectangle zone, RoomId targetRoom, float spawnX, float spawnY) {
        this(zone, targetRoom, spawnX, spawnY, null);
    }

    /**
     * Sortie verrouillée par un objet.
     *
     * @param requiredItemId id de l'objet exigé (ex. "volunteer_badge"), ou null
     */
    public RoomExit(Rectangle zone, RoomId targetRoom, float spawnX, float spawnY,
                    String requiredItemId) {
        this.zone = zone;
        this.targetRoom = targetRoom;
        this.spawnX = spawnX;
        this.spawnY = spawnY;
        this.requiredItemId = requiredItemId;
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

    /** @return l'id de l'objet exigé, ou null si la porte est libre */
    public String getRequiredItemId() {
        return requiredItemId;
    }
}
