package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Align;

/**
 * Vue de l'easter egg : le diaporama de Thomas et Kylian affiche Hugo sur la télé de la scène.
 * Elle ne contient aucune règle de jeu : elle dessine seulement l'image et le message.
 */
public class EasterEggView {

    /** Largeur de l'écran de jeu, en pixels. */
    private static final float SCREEN_WIDTH = 1920f;

    /** Hauteur de l'écran de jeu, en pixels. */
    private static final float SCREEN_HEIGHT = 1080f;

    /** Position x de l'écran de la télé de la scène (coin bas gauche), en pixels. */
    private static final float TV_X = 1282f;

    /** Position y de l'écran de la télé de la scène (coin bas gauche), en pixels. */
    private static final float TV_Y = 752f;

    /** Largeur de l'écran de la télé de la scène, en pixels. */
    private static final float TV_WIDTH = 241f;

    /** Hauteur de l'écran de la télé de la scène, en pixels. */
    private static final float TV_HEIGHT = 122f;

    /** Part haute de l'image de Hugo gardée (la tête et les bières), entre 0 et 1. */
    private static final float CROP_RATIO = 0.48f;

    /** Message affiché au-dessus de l'image. */
    private static final String MESSAGE = "Michael Jackson dans les enceintes du 5ème !";

    /** Durée d'affichage du message, en secondes. */
    private static final float MESSAGE_DURATION = 5f;

    /** Image complète de Hugo avec ses bières. */
    private final Texture hugo;

    /** Partie haute de l'image de Hugo (tête et bières), la seule dessinée sur la télé. */
    private final TextureRegion hugoFace;

    /** Police du message et de la consigne. */
    private final BitmapFont font;

    /** Vrai quand l'easter egg est affiché. */
    private boolean visible = false;

    /** Temps restant avant que le message disparaisse, en secondes. */
    private float messageTimer = 0f;

    /** Charge l'image de Hugo et la police du message. */
    public EasterEggView() {
        hugo = new Texture(Gdx.files.internal("characters/npcs/hugo_bieres.png"));
        hugo.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        hugoFace = new TextureRegion(hugo, 0, 0, hugo.getWidth(), (int) (hugo.getHeight() * CROP_RATIO));

        font = new BitmapFont(Gdx.files.internal("fonts/body.fnt"));
        font.getData().setScale(0.6f);
        font.setColor(Color.WHITE);
    }

    /** Affiche l'easter egg. */
    public void open() {
        visible = true;
        messageTimer = MESSAGE_DURATION;
    }

    /** Cache l'easter egg. */
    public void close() {
        visible = false;
    }

    /** @return vrai si l'easter egg est affiché */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Dessine Hugo sur l'écran de la télé de la scène, avec le message pendant quelques secondes, si la vue est visible.
     *
     * @param batch le SpriteBatch utilisé pour dessiner
     */
    public void render(SpriteBatch batch) {
        if (!visible) {
            return;
        }

        // On garde les proportions de l'image et on la centre sur l'écran de la télé.
        float width = TV_HEIGHT * hugoFace.getRegionWidth() / hugoFace.getRegionHeight();
        float x = TV_X + (TV_WIDTH - width) / 2f;

        batch.draw(hugoFace, x, TV_Y, width, TV_HEIGHT);

        // Le message reste quelques secondes, Hugo reste sur la télé.
        if (messageTimer > 0f) {
            messageTimer -= Gdx.graphics.getDeltaTime();
            font.draw(batch, MESSAGE, 0, SCREEN_HEIGHT - 40f, SCREEN_WIDTH, Align.center, false);
        }
    }

    /** Libère l'image et la police. */
    public void dispose() {
        hugo.dispose();
        font.dispose();
    }
}
