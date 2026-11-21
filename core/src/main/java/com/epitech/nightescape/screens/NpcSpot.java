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

    /** Les limites de l'aire de dessin du PNJ. */
    private final Rectangle drawBounds;

    /** La zone devant le PNJ : E pour lui parler. */
    private final Rectangle zone;

    /** Le chemin de son image (ex. "characters/npcs/pascal.png"). */
    private final String sprite;

    /**
     * Le constructeur des PNJ dans une salle en gardant leur sprite actuel.
     * @param npc    qui est ce PNJ
     * @param zone   la zone où le joueur lui parle
     * @param sprite le chemin de son image
     */
    public NpcSpot(NpcId npc, Rectangle zone, String sprite) {
        this(npc, zone, sprite, null);
    }

    /**
     * Le constructeur des PNJ dans une salle en précisant l'aire de dessin.
     * @param npc    qui est ce PNJ
     * @param zone   la zone où le joueur lui parle
     * @param sprite le chemin de son image
     * @param drawBounds les limites de l'aire de dessin du PNJ
     */
    public NpcSpot(NpcId npc, Rectangle zone, String sprite, Rectangle drawBounds) {
        this.npc = npc;
        this.zone = zone;
        this.sprite = sprite;
        this.drawBounds = drawBounds;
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

    /**
     * Donne l'aire où dessiner le sprite.
     *
     * @return l'aire de dessin, ou null si elle n'est pas définie
     */
    public Rectangle getDrawBounds() {
        return drawBounds;
    }
}