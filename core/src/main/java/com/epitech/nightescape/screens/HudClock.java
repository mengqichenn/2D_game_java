package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * L'horloge affichée en haut à gauche de l'écran (HUD).
 *
 * <p>Elle n'avance pas toute seule : le contrôleur lui donne l'heure du modèle
 * avec {@link #setTime(String)} après chaque action.</p>
 */
public class HudClock {

    /** Police de l'heure (Poppins Bold, 48 px). */
    private BitmapFont font;

    /** L'heure affichée, par exemple « 19:00 ». */
    private String time;

    /** Cadre bleu nuit et doré autour de l'heure. */
    private Texture frame;

    /** Durée d'affichage d'un rappel, en secondes. */
    private static final float NOTICE_DURATION = 6f;

    /** Le rappel affiché sous l'horloge (vide si aucun). */
    private String notice = "";

    /** Temps restant avant que le rappel disparaisse, en secondes. */
    private float noticeTimer = 0f;

    /** Charge la police et le cadre ; l'heure de départ est 19:00. */
    public HudClock() {
        font = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
        font.setColor(Color.WHITE);
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        time = "19:00";
        frame = new Texture(Gdx.files.internal("ui/hud_frame.png"));
        frame.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    }

    /**
     * Change l'heure affichée.
     *
     * @param newTime la nouvelle heure (donnée par {@code GameClock.getTimeLabel()})
     */
    public void setTime(String newTime) {
        time = newTime;
    }

    /**
     * Affiche un rappel sous l'horloge pendant quelques secondes.
     *
     * @param text le texte du rappel (ex. : « Il est 22h00 ! »)
     */
    public void showNotice(String text) {
        notice = text;
        noticeTimer = NOTICE_DURATION;
    }

    /**
     * Fait avancer le temps d'affichage du rappel.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    public void update(float delta) {
        if (noticeTimer > 0) {
            noticeTimer -= delta;
        }
    }

    /**
     * Dessine le cadre et l'heure.
     *
     * @param batch le pinceau libGDX, déjà ouvert
     */
    public void render(SpriteBatch batch) {
        batch.draw(frame, 40, 980, 200, 68);
        font.draw(batch, time, 80, 1030);
        if (noticeTimer > 0) {
            // le rappel est écrit en plus petit sous l'horloge
            batch.draw(frame, 40, 915, 760, 56);
            font.getData().setScale(0.45f);
            font.draw(batch, notice, 70, 953);
            font.getData().setScale(1f);
        }
    }

    /** Libère la police et le cadre. */
    public void dispose() {
        font.dispose();
        frame.dispose();
    }
}
