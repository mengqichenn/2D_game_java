package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture; 
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;


public class PlayerView {
    private float x = 960;
    private float y = 540;
    private static final float SPEED = 300; 
    private static final float SIZE = 32;
    private Texture pixel;
    private final CollisionLayer collisions;
    
    public PlayerView(CollisionLayer collisions) {
        this.collisions = collisions;
        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(Color.RED);
        pm.fill();
        pixel = new Texture(pm);
        pm.dispose();
    }

    public void update(float delta) {
        float oldX = x;
        float oldY = y;
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            y += SPEED * delta;
            
        }

        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            y -= SPEED * delta;
          
        }
        if (collisions.blocks(new Rectangle(x, y, SIZE, SIZE))) {
            y = oldY;
        }



        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            x -= SPEED * delta;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            x += SPEED * delta;
        }

        if (collisions.blocks(new Rectangle(x, y, SIZE, SIZE))) {
            x = oldX;
        }
        x = MathUtils.clamp(x, 0, 1920 - SIZE);
        y = MathUtils.clamp(y, 0, 1080 - SIZE);
    }

    public void render(SpriteBatch batch) {
        batch.draw(pixel, x, y, SIZE, SIZE);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, SIZE, SIZE);
    }

    public void dispose() {
        pixel.dispose();
    }
    
}
