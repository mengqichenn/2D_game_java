package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion; 
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;


public class PlayerView {
    private float x = 200;
    private float y = 350;
    private static final float SPEED = 300; 
    private static final float SIZE = 32;
    private CollisionLayer collisions;
    private Texture sheet;
    private TextureRegion[][] frames;
    private float stateTime = 0;
    private int row = 0;
    private boolean moving = false;
    private boolean facingLeft = false;
    
    public PlayerView(CollisionLayer collisions) {
        this.collisions = collisions;
        sheet = new Texture(Gdx.files.internal("characters/player_walk.png"));
        sheet.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        frames = TextureRegion.split(sheet, 384, 341);

    }

    public void update(float delta) {
        float oldX = x;
        float oldY = y;
        moving = false;
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            row = 2;
            moving = true;
            y += SPEED * delta;
            
        }

        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            row = 0;
            moving = true;
            y -= SPEED * delta;
          
        }
        if (collisions.blocks(new Rectangle(x, y, SIZE, SIZE))) {
            y = oldY;
        }



        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            row = 1;
            moving = true;
            facingLeft = true;
            x -= SPEED * delta;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            row = 1;
            moving = true;
            facingLeft = false;
            x += SPEED * delta;
        }

        if (collisions.blocks(new Rectangle(x, y, SIZE, SIZE))) {
            x = oldX;
        }
        x = MathUtils.clamp(x, 0, 1920 - SIZE);
        y = MathUtils.clamp(y, 0, 1080 - SIZE);

        if (moving) {
            stateTime += delta;

        } else {
            stateTime = 0;
        }
    }

    public void render(SpriteBatch batch) {
        int col = moving ? (int) (stateTime / 0.15f) % 4 : 1;
        if (row == 1 && facingLeft) {
            batch.draw(frames[row][col], x + 189, y - 28, -346, 307);
        } else {
            batch.draw(frames[row][col], x - 157, y - 28, 346, 307); 
        }
    }

    /**
     * Place le joueur dans une nouvelle salle.
     *
     * @param newCollisions les obstacles de la nouvelle salle
     * @param newX          position x d'arrivée
     * @param newY          position y d'arrivée
     */
    public void placeIn(CollisionLayer newCollisions, float newX, float newY) {
        collisions = newCollisions;
        x = newX;
        y = newY;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, SIZE, SIZE);
    }

    public void dispose() {
        sheet.dispose();
    }
    
}
