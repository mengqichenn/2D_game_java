package com.epitech.nightescape.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Texture;

public class MenuScreen implements Screen {
    private static final float WORLD_WIDTH = 1920;
    private static final float WORLD_HEIGHT = 1080;
    private static final float FIRST_BUTTON_Y = 330;
    private static final float BUTTON_SPACING = 110;
    private SpriteBatch batch;
    private BitmapFont font;
    private Texture background;
    private OrthographicCamera camera;
    private FitViewport viewport;
    private final String[] labels = { "Jouer", "Réglages", "Quitter" };
    private final Vector2 mouse = new Vector2();
    private final Game game;

    public MenuScreen(Game game) {
        this.game = game;
    }
        
    

    @Override
    public void show() {
        batch = new SpriteBatch();
        font = new BitmapFont();
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        font.getData().setScale(4);
        background = new Texture("menu_background.png");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(background, 0, 0, WORLD_WIDTH, WORLD_HEIGHT);
        font.draw(batch, "EPITECH Night Escape", 760, 1000);
        for (int i = 0; i < labels.length; i++) {
            font.draw(batch, labels[i], 800, FIRST_BUTTON_Y - i * BUTTON_SPACING);
        }
        batch.end();
        if (Gdx.input.justTouched()) {
            mouse.set(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(mouse);
            handleClick(mouse.x, mouse.y);
        }

    }

    private void handleClick(float x, float y) {
        for (int i = 0; i < labels.length; i++) {
            float top = FIRST_BUTTON_Y - i * BUTTON_SPACING;
            if (x > 800 && x < 1100 && y < top + 10 && y > top - 70) {
                if (labels[i].equals("Quitter")) {
                    Gdx.app.exit();
                }
                if (labels[i].equals("Jouer")) {
                    game.setScreen(new GameScreen());
                }
            }
        }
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
        dispose();

    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose(); 
        background.dispose();
    }
}
