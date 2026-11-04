package com.epitech.nightescape.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;


public class GameScreen implements Screen {
    private SpriteBatch batch; 
    private MapRenderer mapRenderer; 
    
    @Override 
    public void show() {
        batch = new SpriteBatch();
        mapRenderer = new MapRenderer("rooms/hub.png");
    }

    @Override 
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        batch.begin();
        mapRenderer.render(batch);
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
        mapRenderer.dispose();

    }


}