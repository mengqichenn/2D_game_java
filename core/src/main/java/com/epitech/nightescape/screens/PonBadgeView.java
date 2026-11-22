package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Vue qui affiche le badge de Pon au centre de l'écran.
 * Elle ne contient aucune règle de jeu : elle dessine seulement l'image.
 */
public class PonBadgeView {
    private final Texture badge;
    private boolean visible = false;
    
    /** Charge l'image du badge de Pon. */
    public PonBadgeView() {
        badge = new Texture(Gdx.files.internal("ui/pon_badge.png"));
    }

    /** Affiche le badge. */
    public void open() {
        visible = true;
    }

    /** Cache le badge. */
    public void close() {
        visible = false;
    }

    /**
     * Indique si le badge de Pon est affiché.
     * @return vrai si le badge est visible
     */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Dessine le badge au centre de l'écran s'il est visible.
     *
     * @param batch le SpriteBatch utilisé pour dessiner
     */
    public void render(SpriteBatch batch) {
        if (visible) {
            batch.draw(badge, 420, 236.25f, 1080, 607.5f);
        }
    }

    /** Libère l'image du badge. */
    public void dispose() {
        badge.dispose();
    }
}
