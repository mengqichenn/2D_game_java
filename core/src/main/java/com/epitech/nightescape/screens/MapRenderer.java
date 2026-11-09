package com.epitech.nightescape.screens;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class MapRenderer {
    private final Texture background; 

    public MapRenderer(String backgroundPath) {
        background = new Texture(backgroundPath);
        background.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    }

    public void render(SpriteBatch batch) {
        batch.draw(background, 0, 0); 
    }

    public void dispose() {
        background.dispose();
    }
}
