package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.NpcId;

/**
 * Un PNJ placé dans une salle : qui il est, où le joueur lui parle, et son image.
 * Ne contient que des données.
 */
public class NpcSpot {

    /** Qui est ce PNJ (le modèle le retrouve avec cet id). */
    private final NpcId npc;

    /** La zone devant le PNJ : E pour lui parler. */
    private final Rectangle zone;

    /** Le chemin de son image (ex. "characters/npcs/pascal.png"). */
    private final String sprite;

    /**
     * @param npc    qui est ce PNJ
     * @param zone   la zone où le joueur lui parle
     * @param sprite le chemin de son image
     */
    public NpcSpot(NpcId npc, Rectangle zone, String sprite) {
        this.npc = npc;
        this.zone = zone;
        this.sprite = sprite;
    }

    /** @return qui est ce PNJ */
    public NpcId getNpc() {
        return npc;
    }

    /** @return la zone où le joueur lui parle */
    public Rectangle getZone() {
        return zone;
    }

    /** @return le chemin de son image */
    public String getSprite() {
        return sprite;
    }
}