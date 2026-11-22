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
     * @param zone zone devant la porte
     * @param targetRoom salle où mène la sortie
     * @param spawnX position x du joueur à l'arrivée
     * @param spawnY position y du joueur à l'arrivée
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

    /**
     * Donne la zone devant la porte.
     * @return la zone d'interaction
     */
    public Rectangle getZone() {
        return zone;
    }

    /**
     * Donne la salle où mène la sortie.
     * @return la salle de destination
     */
    public RoomId getTargetRoom() {
        return targetRoom;
    }

    /**
     * Donne la position horizontale d'arrivée du joueur.
     * @return la coordonnée x d'arrivée
     */
    public float getSpawnX() {
        return spawnX;
    }

    /**
     * Donne la position verticale d'arrivée du joueur.
     * @return la coordonnée y d'arrivée
     */
    public float getSpawnY() {
        return spawnY;
    }

    /**
     * Donne l'identifiant de l'objet requis pour franchir la sortie.
     * @return l'identifiant requis, ou null si la sortie est libre
     */
    public String getRequiredItemId() {
        return requiredItemId;
    }
}
