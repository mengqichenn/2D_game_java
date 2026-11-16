package com.epitech.nightescape.screens;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * La VUE de la carte agrandie (salle Tolkien) : la carte de la Terre du Milieu
 * en plein écran, avec le post-it de l'énigme.
 *
 * <p>Elle ne connaît pas le modèle : elle s'ouvre, se ferme et se dessine.</p>
 */
public class MapZoomView {

    /** L'image de la carte, 1920 x 1080 (la taille du monde). */
    private final Texture map;

    /** Vrai quand la carte est affichée. */
    private boolean visible;

    /** Charge l'image de la carte. */
    public MapZoomView() {
        map = new Texture("rooms/tolkien_map.png");
    }

    /** Affiche la carte. */
    public void open() {
        visible = true;
    }

    /** Cache la carte. */
    public void close() {
        visible = false;
    }

    /** @return vrai si la carte est affichée */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Dessine la carte sur tout l'écran si elle est visible.
     *
     * @param batch le pinceau libGDX, déjà ouvert
     */
    public void render(SpriteBatch batch) {
        if (visible) {
            batch.draw(map, 0, 0, 1920, 1080);
        }
    }

    /** Libère l'image. */
    public void dispose() {
        map.dispose();
    }
}