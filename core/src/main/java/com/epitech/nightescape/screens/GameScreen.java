package com.epitech.nightescape.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input; 


public class GameScreen implements Screen {
    private SpriteBatch batch; 
    private MapRenderer mapRenderer; 
    private static final float WORLD_WIDTH = 1920;
    private static final float WORLD_HEIGHT = 1080;
    private OrthographicCamera camera;
    private FitViewport viewport;
    private PlayerView player;
    private DialogueBox dialogue;
    private HudClock hud;

    @Override 
    public void show() {
        batch = new SpriteBatch();
        mapRenderer = new MapRenderer("rooms/hub.png");
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        player = new PlayerView();
        dialogue = new DialogueBox(); 
        dialogue.show("Prof. Marc", "Bonjour ! Ceci est un test.");
        hud = new HudClock(); 
    }

    @Override 
    public void render(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
            dialogue.hide();
        }
        player.update(delta);
        ScreenUtils.clear(0, 0, 0, 1);
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        mapRenderer.render(batch);
        player.render(batch); 
        dialogue.render(batch);
        hud.render(batch); 
        batch.end();
    }

    @Override 
    public void resize(int width, int height) {
        viewport.update(width, height, true);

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
        player.dispose();
        dialogue.dispose(); 
        hud.dispose();

    }


}