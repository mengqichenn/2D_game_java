package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.utils.Align;

/**
 * Vue de l'ordinateur de la salle TV : bureau, puis fenêtre des journaux d'activité.
 * Elle ne décide rien : le modèle fournit le texte à afficher.
 */
public class TvRoomComputerView {
    private final Texture desktopBackground;    // fond d'écran du bureau de l'ordinateur
    private final Texture logsBackground;   // fenêtre des journaux d'activités de l'ordinateur
    private final BitmapFont font;      // police pour le texte des journaux d'activités

    private boolean visible = false;
    private boolean reading = false;
    private String content = "";  // contenu des journaux d'activités

    /** Charge les images de l'ordinateur et la police du texte. */
    public TvRoomComputerView() {
        desktopBackground = new Texture(Gdx.files.internal("ui/tv_room_pc_desktop.png"));
        logsBackground = new Texture(Gdx.files.internal("ui/tv_room_pc_activity_log.png"));
        
        font = new BitmapFont(Gdx.files.internal("fonts/body.fnt"));
        font.getData().setScale(0.45f);
        font.setColor(Color.WHITE);
    }

    /** Ouvre l'ordinateur sur le fond d'écran du bureau et efface le texte précédent. */
    public void open() {
            visible = true;
            reading = false;
            content = "";  // réinitialise le contenu des journaux d'activités
    }

    /**
     * Ouvre la fenêtre des journaux d'activité.
     *
     * @param text le texte des journaux à afficher
     */
    public void showLogs(String text) {
        content = text;
        reading = true;
    }

    /** Ferme l'ordinateur. */
    public void close() {
        visible = false;
    }

    /** @return vrai si l'ordinateur est affiché */
    public boolean isVisible() {
        return visible;
    }

    /** @return vrai si la fenêtre des journaux est ouverte */
    public boolean isReading() {
        return reading;
    }

    /**
     * Dessine le bureau ou la fenêtre des journaux selon l'état.
     *
     * @param batch le SpriteBatch utilisé pour dessiner
     */
    public void render(SpriteBatch batch) {
        if (!visible) {
            return;
        }

        Texture background = reading
                ? logsBackground
                : desktopBackground;

        batch.draw(background, 0, 0, 1920, 1080); // Dessine l'image de l'écran de l'ordinateur selon l'état (lecture ou pas lecture)

        // Dessine le texte des journaux d'activités si en mode lecture
        if (reading) {
            font.draw(batch, content, 370, 790, 1240, Align.left, true);
        }
    }

    /** Libère les images et la police. */
    public void dispose() {
        desktopBackground.dispose();
        logsBackground.dispose();
        font.dispose();
    }
}

