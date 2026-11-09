package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture; 
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;


public class PlayerView {
    private float x = 960;
    private float y = 540;
    private static final float SPEED = 300; 
    private static final float SIZE = 32;
    private Texture pixel;
    
    public PlayerView() {
        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(Color.RED);
        pm.fill();
        pixel = new Texture(pm);
        pm.dispose();
    }

    public void update(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            y += SPEED * delta;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            y -= SPEED * delta;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            x -= SPEED * delta;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            x += SPEED * delta;
        }
        x = MathUtils.clamp(x, 0, 1920 - SIZE);
        y = MathUtils.clamp(y, 0, 1080 - SIZE);
    }

    public void render(SpriteBatch batch) {
        batch.draw(pixel, x, y, SIZE, SIZE);
    }

    public void dispose() {
        pixel.dispose();
    }
    
}
