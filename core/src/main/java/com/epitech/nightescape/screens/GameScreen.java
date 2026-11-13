package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.epitech.nightescape.game.GameSession;

/**
 * L'écran de jeu : il assemble le modèle, la vue et le contrôleur
 * et il gère la caméra. Chaque image : contrôleur → vue.
 *
 * <pre>
 * GameSession    (modèle)      les règles, sans libGDX
 * RoomLayout     (données)     fond, obstacles, zones
 * GameController (contrôleur)  clavier → modèle → dialogue / horloge
 * RoomView       (vue)         dessin de la salle
 * </pre>
 */
public class GameScreen implements Screen {

    private static final float WORLD_WIDTH = 1920;
    private static final float WORLD_HEIGHT = 1080;

    private SpriteBatch batch;
    private ShapeRenderer shapes;
    private OrthographicCamera camera;
    private FitViewport viewport;

    private GameSession session;
    private GameController controller;
    private RoomView roomView;
    private PlayerView player;
    private DialogueBox dialogue;
    private HudClock hud;

    private boolean showDebug = false;

    @Override
    public void show() {
        batch = new SpriteBatch();
        shapes = new ShapeRenderer();
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);

        session = new GameSession();
        RoomLayout room = RoomLayout.hub();
        player = new PlayerView(room.getCollisions());
        dialogue = new DialogueBox();
        hud = new HudClock();
        controller = new GameController(session, room, player, dialogue, hud);
        roomView = new RoomView(session, room, player);
    }

    @Override
    public void render(float delta) {
        handleGlobalKeys();
        controller.update(delta);
        draw();
    }

    /** Touches qui ne concernent pas le jeu : quitter et debug. */
    private void handleGlobalKeys() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.F1)) {
            showDebug = !showDebug;
        }
    }

    private void draw() {
        ScreenUtils.clear(0, 0, 0, 1);
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        roomView.render(batch);
        dialogue.render(batch);
        hud.render(batch);
        batch.end();
        if (showDebug) {
            shapes.setProjectionMatrix(camera.combined);
            shapes.begin(ShapeRenderer.ShapeType.Line);
            roomView.renderDebug(shapes);
            shapes.end();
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
    }

    @Override
    public void dispose() {
        batch.dispose();
        shapes.dispose();
        roomView.dispose();
        player.dispose();
        dialogue.dispose();
        hud.dispose();
    }
}
