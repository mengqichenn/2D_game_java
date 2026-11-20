package com.epitech.nightescape.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/**
 * L'écran de fin : VICTOIRE ou GAME OVER, puis retour au menu.
 * Il ne décide rien : le modèle (GameStatus) a déjà tranché.
 */
public class EndScreen implements Screen {

    /** Largeur du monde, en pixels. */
    private static final float WORLD_WIDTH = 1920;

    /** Hauteur du monde, en pixels. */
    private static final float WORLD_HEIGHT = 1080;

    /** Hauteur du texte d'aide, en bas de l'écran. */
    private static final float HELP_Y = 80;

    /** Le jeu, pour revenir au menu. */
    private final Game game;

    /** Vrai si le joueur a gagné, faux pour un game over. */
    private final boolean victory;

    /** Le pinceau des images. */
    private SpriteBatch batch;

    /** La police du texte d'aide. */
    private BitmapFont font;

    /** L'image de fin (victoire ou game over). */
    private Texture background;

    /** La caméra 2D. */
    private OrthographicCamera camera;

    /** Garde le format 1920 x 1080 quelle que soit la taille de la fenêtre. */
    private FitViewport viewport;

    /**
     * @param game    le jeu, utilisé pour revenir au menu
     * @param victory vrai si le joueur a gagné, faux pour un game over
     */
    public EndScreen(Game game, boolean victory) {
        this.game = game;
        this.victory = victory;
    }

    /** Charge l'image de fin choisie et prépare la caméra. */
    @Override
    public void show() {
        batch = new SpriteBatch();
        font = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
        font.getData().setScale(0.6f);
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        font.setColor(victory ? new Color(0.5f, 1f, 0.6f, 1f) : new Color(1f, 0.35f, 0.35f, 1f));
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        background = new Texture(victory ? "ui/end_victory.png" : "ui/end_gameover.png");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
    }

    /**
     * Dessine l'image de fin, puis attend la touche Entrée pour revenir au menu.
     * La touche est lue après {@code batch.end()} : changer d'écran détruit le batch.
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
        font.draw(batch, "Entrée : retour au menu", 0, HELP_Y, WORLD_WIDTH, Align.center, false);
        batch.end();
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            game.setScreen(new MenuScreen(game));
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

    /** Appelée quand on quitte l'écran de fin : libère ses ressources. */
    @Override
    public void hide() {
        dispose();
    }

    /** Libère le pinceau, la police et l'image de fin. */
    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        background.dispose();
    }
}
