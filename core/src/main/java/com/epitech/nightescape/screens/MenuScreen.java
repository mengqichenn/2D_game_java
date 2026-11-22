package com.epitech.nightescape.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.epitech.nightescape.EscapeGame;

/**
 * Le menu principal : une image de fond (titre et boutons dessinés dans l'image)
 * et des zones de clic sur les mots JOUER, RÉGLAGES et QUITTER.
 *
 * <p>JOUER lance l'écran de jeu, RÉGLAGES ouvre l'écran des réglages et QUITTER
 * ferme le jeu. Le bouton sous la souris est surligné.</p>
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

    /** Le pinceau des formes, pour surligner le bouton survolé. */
    private ShapeRenderer shapes;

    /** Couleur du surlignage du bouton survolé (blanc doré, transparent). */
    private static final Color HOVER_COLOR = new Color(1f, 0.85f, 0.4f, 0.25f);

    /** Couleur du contour du bouton survolé. */
    private static final Color HOVER_BORDER = new Color(1f, 0.85f, 0.4f, 1f);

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
        shapes = new ShapeRenderer();
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        background = new Texture("menu_background.png");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
    }

    /**
     * Dessine le menu, surligne le bouton survolé, puis lit le clic.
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

        mouse.set(Gdx.input.getX(), Gdx.input.getY());
        viewport.unproject(mouse);
        int hovered = buttonAt(mouse.x, mouse.y);
        if (hovered >= 0) {
            drawHover(hovered);
        }

        if (Gdx.input.justTouched() && hovered >= 0) {
            runAction(hovered);
        }
    }

    /**
     * Cherche le bouton qui se trouve à une position.
     *
     * @param x position x (coordonnées du monde)
     * @param y position y (coordonnées du monde)
     * @return le numéro du bouton (0 = Jouer), ou -1 s'il n'y en a pas
     */
    private int buttonAt(float x, float y) {
        for (int i = 0; i < labels.length; i++) {
            float top = FIRST_BUTTON_Y - i * BUTTON_SPACING;
            if (x > WORLD_WIDTH / 2 - BUTTON_HALF_WIDTH && x < WORLD_WIDTH / 2 + BUTTON_HALF_WIDTH
                    && y < top + 10 && y > top - 70) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Dessine un cadre translucide sur le bouton survolé.
     *
     * @param index le numéro du bouton
     */
    private void drawHover(int index) {
        float top = FIRST_BUTTON_Y - index * BUTTON_SPACING;
        float x = WORLD_WIDTH / 2 - BUTTON_HALF_WIDTH;
        float width = BUTTON_HALF_WIDTH * 2;
        float y = top - 70;
        float height = 80;
        Gdx.gl.glEnable(GL20.GL_BLEND);
        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.setColor(HOVER_COLOR);
        shapes.rect(x, y, width, height);
        shapes.end();
        shapes.begin(ShapeRenderer.ShapeType.Line);
        shapes.setColor(HOVER_BORDER);
        shapes.rect(x, y, width, height);
        shapes.end();
        Gdx.gl.glDisable(GL20.GL_BLEND);
    }

    /**
     * Lance l'action du bouton cliqué.
     *
     * @param index le numéro du bouton
     */
    private void runAction(int index) {
        if (labels[index].equals("Quitter")) {
            Gdx.app.exit();
        }
        if (labels[index].equals("Jouer")) {
            game.setScreen(new GameScreen(game));
        }
        if (labels[index].equals("Réglages") && game instanceof EscapeGame escapeGame) {
            game.setScreen(new SettingsScreen(game, escapeGame.getSettings()));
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

    /** Libère les pinceaux et l'image du menu. */
    @Override
    public void dispose() {
        batch.dispose();
        shapes.dispose();
        background.dispose();
    }
}
