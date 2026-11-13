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
     * Dessine le cadre et l'heure.
     *
     * @param batch le pinceau libGDX, déjà ouvert
     */
    public void render(SpriteBatch batch) {
        batch.draw(frame, 40, 980, 200, 68);
        font.draw(batch, time, 80, 1030);
    }

    /** Libère la police et le cadre. */
    public void dispose() {
        font.dispose();
        frame.dispose();
    }
}
