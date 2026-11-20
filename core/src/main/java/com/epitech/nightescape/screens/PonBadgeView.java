package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class PonBadgeView {
    private final Texture badge;
    private boolean visible = false;
    
    public PonBadgeView() {
        badge = new Texture(Gdx.files.internal("ui/pon_badge.png"));
    }

    public void open() {
        visible = true;
    }

    public void close() {
        visible = false;
    }

    public boolean isVisible() {
        return visible;
    }

    public void render(SpriteBatch batch) {
        if (visible) {
            batch.draw(badge, 420, 236.25f, 1080, 607.5f); // Dessine le badge au centre de l'écran
        }
    }

    public void dispose() {
        badge.dispose();
    }
}
