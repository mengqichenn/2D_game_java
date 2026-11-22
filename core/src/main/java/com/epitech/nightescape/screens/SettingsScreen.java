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
import com.epitech.nightescape.game.Settings;

/**
 * L'écran des réglages : volume, son coupé, plein écran.
 *
 * <p>Il ne calcule rien : il lit et modifie l'objet {@link Settings} du jeu
 * (la logique est dans le modèle). Les touches Haut et Bas choisissent une ligne,
 * Gauche et Droite changent le volume, Entrée valide, Échap revient au menu.</p>
 */
public class SettingsScreen implements Screen {

    /** Largeur du monde, en pixels. */
    private static final float WORLD_WIDTH = 1920;

    /** Hauteur du monde, en pixels. */
    private static final float WORLD_HEIGHT = 1080;

    /** Position verticale du titre. */
    private static final float TITLE_Y = 880;

    /** Position verticale de la première ligne. */
    private static final float FIRST_ROW_Y = 700;

    /** Écart vertical entre deux lignes. */
    private static final float ROW_SPACING = 100;

    /** Position verticale de l'aide en bas de l'écran. */
    private static final float HELP_Y = 140;

    /** Pas de réglage du volume (10 %). */
    private static final float VOLUME_STEP = 0.1f;

    /** Numéro de la ligne « Volume ». */
    private static final int ROW_VOLUME = 0;

    /** Numéro de la ligne « Son ». */
    private static final int ROW_MUTE = 1;

    /** Numéro de la ligne « Plein écran ». */
    private static final int ROW_FULLSCREEN = 2;

    /** Numéro de la ligne « Retour ». */
    private static final int ROW_BACK = 3;

    /** Nombre de lignes de l'écran. */
    private static final int ROW_COUNT = 4;

    /** Couleur de la ligne choisie. */
    private static final Color SELECTED_COLOR = new Color(1f, 0.85f, 0.4f, 1f);

    /** Couleur des autres lignes. */
    private static final Color NORMAL_COLOR = new Color(1f, 1f, 1f, 1f);

    /** Le jeu, pour revenir au menu. */
    private final Game game;

    /** Les réglages à lire et à modifier. */
    private final Settings settings;

    /** Le pinceau des images et du texte. */
    private SpriteBatch batch;

    /** La caméra 2D. */
    private OrthographicCamera camera;

    /** Garde le format 1920 x 1080 quelle que soit la taille de la fenêtre. */
    private FitViewport viewport;

    /** La police de l'interface. */
    private BitmapFont font;

    /** Le numéro de la ligne choisie. */
    private int selected = 0;

    /**
     * @param game     le jeu, utilisé pour revenir au menu
     * @param settings les réglages du jeu
     */
    public SettingsScreen(Game game, Settings settings) {
        this.game = game;
        this.settings = settings;
    }

    /** Prépare la caméra et la police. */
    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        font = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    }

    /**
     * Lit les touches, puis dessine les réglages.
     * Les touches sont lues après {@code batch.end()} : changer d'écran détruit le batch.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.05f, 0.07f, 0.16f, 1);
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        font.getData().setScale(1.0f);
        font.setColor(NORMAL_COLOR);
        font.draw(batch, "Réglages", 0, TITLE_Y, WORLD_WIDTH, Align.center, false);

        font.getData().setScale(0.7f);
        drawRow(ROW_VOLUME, "Volume : " + Math.round(settings.getMusicVolume() * 100) + " %");
        drawRow(ROW_MUTE, "Son : " + (settings.isMuted() ? "coupé" : "activé"));
        drawRow(ROW_FULLSCREEN, "Plein écran : " + (settings.isFullscreen() ? "oui" : "non"));
        drawRow(ROW_BACK, "Retour");

        font.getData().setScale(0.45f);
        font.setColor(NORMAL_COLOR);
        font.draw(batch, "Haut / Bas : choisir   |   Gauche / Droite : volume   |   Entrée : valider   |   Échap : retour",
                0, HELP_Y, WORLD_WIDTH, Align.center, false);
        batch.end();

        handleKeys();
    }

    /**
     * Dessine une ligne, en doré si elle est choisie.
     *
     * @param row  le numéro de la ligne
     * @param text le texte de la ligne
     */
    private void drawRow(int row, String text) {
        font.setColor(row == selected ? SELECTED_COLOR : NORMAL_COLOR);
        font.draw(batch, text, 0, FIRST_ROW_Y - row * ROW_SPACING, WORLD_WIDTH, Align.center, false);
    }

    /** Lit les touches : changer de ligne, régler, valider, revenir. */
    private void handleKeys() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setScreen(new MenuScreen(game));
            return;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)) {
            selected = (selected + 1) % ROW_COUNT;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
            selected = (selected - 1 + ROW_COUNT) % ROW_COUNT;
        }
        if (selected == ROW_VOLUME) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)) {
                settings.setMusicVolume(settings.getMusicVolume() - VOLUME_STEP);
            }
            if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) {
                settings.setMusicVolume(settings.getMusicVolume() + VOLUME_STEP);
            }
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            validate();
        }
    }

    /** Valide la ligne choisie : son coupé, plein écran ou retour au menu. */
    private void validate() {
        if (selected == ROW_MUTE) {
            settings.toggleMute();
        } else if (selected == ROW_FULLSCREEN) {
            settings.toggleFullscreen();
            applyFullscreen();
        } else if (selected == ROW_BACK) {
            game.setScreen(new MenuScreen(game));
        }
    }

    /**
     * Met la fenêtre en plein écran ou en fenêtre, selon le réglage.
     * Si le système refuse le changement (certains environnements Linux),
     * on garde le mode actuel et on remet le réglage à sa valeur d'avant.
     */
    private void applyFullscreen() {
        try {
            if (settings.isFullscreen()) {
                Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode());
            } else {
                Gdx.graphics.setWindowedMode((int) WORLD_WIDTH, (int) WORLD_HEIGHT);
            }
        } catch (RuntimeException e) {
            settings.toggleFullscreen();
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

    /** Appelée quand on quitte l'écran : libère ses ressources. */
    @Override
    public void hide() {
        dispose();
    }

    /** Libère le pinceau et la police. */
    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}
