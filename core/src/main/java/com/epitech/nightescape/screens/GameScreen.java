package com.epitech.nightescape.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.Gdx;

public class GameScreen implements Screen {
    private SpriteBatch batch; 
    private Texture image; 
    
    @Override 
    public void show() {
        batch = new SpriteBatch();
        image = new Texture("libgdx.png");
    }

    @Override 
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        batch.begin();
        float x = (Gdx.graphics.getWidth() - image.getWidth()) / 2f;
        float y = (Gdx.graphics.getHeight() - image.getHeight()) / 2f;
        batch.draw(image, x, y);
        batch.end();
    }

    @Override 
    public void resize(int width, int height) {

    }
    
    @Override
    public void pause() {

    }

    @Override 
    public void resume() {

    }

    @Override 
    public void hide() {

    }

    @Override 
    public void dispose() {
        batch.dispose();
        image.dispose();

    }


}