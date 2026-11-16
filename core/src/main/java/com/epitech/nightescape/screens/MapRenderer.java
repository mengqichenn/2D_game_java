package com.epitech.nightescape.screens;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Dessine l'image de fond d'une salle (une image illustrée 1920 x 1080 par salle).
 */
public class MapRenderer {

    /** L'image de fond. */
    private final Texture background;

    /**
     * Charge l'image de fond.
     *
     * @param backgroundPath chemin de l'image dans le dossier assets (ex. « rooms/hub.png »)
     */
    public MapRenderer(String backgroundPath) {
        background = new Texture(backgroundPath);
        background.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    }

    /**
     * Dessine le fond en entier, à partir du coin en bas à gauche.
     *
     * @param batch le pinceau libGDX, déjà ouvert
     */
    public void render(SpriteBatch batch) {
        batch.draw(background, 0, 0, 1920, 1080);
    }

    /** Libère l'image. */
    public void dispose() {
        background.dispose();
    }
}
