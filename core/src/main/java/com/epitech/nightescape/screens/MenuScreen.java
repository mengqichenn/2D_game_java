package com.epitech.nightescape.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Texture;

/**
 * Le menu principal : une image de fond (titre et boutons dessinés dans l'image)
 * et des zones de clic sur les mots JOUER, RÉGLAGES et QUITTER.
 *
 * <p>JOUER lance l'écran de jeu, QUITTER ferme le jeu. RÉGLAGES n'est pas
 * encore relié (écran {@code SettingsScreen} à faire).</p>
 */
public class MenuScreen implements Screen {

    /** Largeur du monde, en pixels. */
    private static final float WORLD_WIDTH = 1920;

    /** Hauteur du monde, en pixels. */
    private static final float WORLD_HEIGHT = 1080;

    /** Hauteur du haut du premier bouton (JOUER). */
    private static final float FIRST_BUTTON_Y = 330;

    /** Écart vertical entre deux boutons. */
    private static final float BUTTON_SPACING = 110;

    /** Demi-largeur de la zone de clic d'un bouton, centrée sur l'écran. */
    private static final float BUTTON_HALF_WIDTH = 150;

    /** Le pinceau des images. */
    private SpriteBatch batch;

    /** L'image du menu (fond, titre et boutons). */
    private Texture background;

    /** La caméra 2D. */
    private OrthographicCamera camera;

    /** Garde le format 1920 x 1080 quelle que soit la taille de la fenêtre. */
    private FitViewport viewport;

    /** Les boutons, de haut en bas. */
    private final String[] labels = { "Jouer", "Réglages", "Quitter" };

    /** Position du clic, convertie en coordonnées du monde. */
    private final Vector2 mouse = new Vector2();

    /** Le jeu, pour changer d'écran. */
    private final Game game;

    /**
     * @param game le jeu, utilisé pour passer à l'écran de jeu
     */
    public MenuScreen(Game game) {
        this.game = game;
    }

    /** Charge l'image du menu et prépare la caméra. */
    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        background = new Texture("menu_background.png");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
    }

    /**
     * Dessine le menu, puis lit le clic.
     * Le clic est lu après {@code batch.end()} : changer d'écran détruit le batch.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(background, 0, 0, WORLD_WIDTH, WORLD_HEIGHT);
        batch.end();
        if (Gdx.input.justTouched()) {
            mouse.set(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(mouse);
            handleClick(mouse.x, mouse.y);
        }
    }

    /**
     * Cherche le bouton cliqué et lance son action.
     *
     * @param x position x du clic (coordonnées du monde)
     * @param y position y du clic (coordonnées du monde)
     */
    private void handleClick(float x, float y) {
        for (int i = 0; i < labels.length; i++) {
            float top = FIRST_BUTTON_Y - i * BUTTON_SPACING;
            if (x > WORLD_WIDTH / 2 - BUTTON_HALF_WIDTH && x < WORLD_WIDTH / 2 + BUTTON_HALF_WIDTH && y < top + 10 && y > top - 70) {
                if (labels[i].equals("Quitter")) {
                    Gdx.app.exit();
                }
                if (labels[i].equals("Jouer")) {
                    game.setScreen(new GameScreen(game));
                }
            }
        }
    }

    /**
     * Adapte l'affichage à la nouvelle taille de la fenêtre.
     *
     * @param width  nouvelle largeur de la fenêtre
     * @param height nouvelle hauteur de la fenêtre
     */
    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    /** Rien à faire quand le jeu est mis en pause. */
    @Override
    public void pause() {
    }

    /** Rien à faire quand le jeu reprend. */
    @Override
    public void resume() {
    }

    /** Appelée quand on quitte le menu : libère ses ressources. */
    @Override
    public void hide() {
        dispose();
    }

    /** Libère le pinceau et l'image du menu. */
    @Override
    public void dispose() {
        batch.dispose();
        background.dispose();
    }
}
