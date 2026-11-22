package com.epitech.nightescape.screens;

import com.epitech.nightescape.quests.QuestLog;
import com.epitech.nightescape.quests.Quest;
import com.epitech.nightescape.quests.Hint;
import com.epitech.nightescape.quests.HintLevel;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.Align;

/**
 * VUE - le journal de quêtes (touche J) : affiche la quête en cours et son indice.
 * Elle lit le journal sans jamais le modifier.
 */
public class QuestLogView {

    /** Le journal de quêtes du modèle (lecture seule). */
    private QuestLog questLog;

    /** Vrai quand le journal est affiché. */
    private boolean visible = false;

    /** Image de fond du journal. */
    private final Texture background;

    /** Police du titre de la quête. */
    private final BitmapFont titleFont;

    /** Police du texte de l'indice. */
    private final BitmapFont bodyFont;

    /**
     * Crée la vue du journal.
     *
     * @param questLog le journal de quêtes à afficher
     */
    public QuestLogView(QuestLog questLog) {
        this.questLog = questLog;
        background = new Texture(Gdx.files.internal("ui/quest_log.png"));
        titleFont = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
        bodyFont = new BitmapFont(Gdx.files.internal("fonts/body.fnt"));
    }

    /** Ouvre le journal s'il est fermé, le ferme sinon. */
    public void toggle() {
        visible = !visible;
    }

    /**
     * Dit si le journal est affiché.
     *
     * @return vrai si le journal est ouvert
     */
    public boolean isVisible() {
        return visible;
    }

    /** Ouvre le journal. */
    public void open() {
        visible = true;
    }

    /**
     * Dessine le journal (la quête en cours et son indice) s'il est ouvert.
     *
     * @param batch le pinceau libGDX
     */
    public void render(SpriteBatch batch) {
        if (!visible) {
            return;
        }

        float width = 1200f;
        float height = width * 945f/1665f;
        float x = (1920f - width) / 2f;
        float y = (1080f - height) /2f;

        batch.draw(background, x, y, width, height);

        Quest currentQuest = questLog.getCurrent();

        titleFont.setColor(Color.BLACK);
        titleFont.getData().setScale(0.5f);
        bodyFont.setColor(Color.BLACK);
        bodyFont.getData().setScale(0.45f);

        if (currentQuest != null) {
            // Limite le titre à la largeur de la colonne pour qu'il ne chevauche pas les indices.
            titleFont.draw(batch, currentQuest.getTitle(), 455f, 560f, 500f, Align.left, true);

            Hint preciseHint = currentQuest.getHint(HintLevel.PRECISE);
            if (preciseHint != null) {
                bodyFont.draw(batch, preciseHint.getText(), 1050f, 560f, 400f, Align.left, true);

            }
        } else {
            bodyFont.draw(batch, "Aucune quête en cours.", 455f, 560f);

            bodyFont.draw(batch, "Aucun indice pour le moment.", 1050f, 560f);
        }

    }

    /** Ferme le journal. */
    public void close() {
        visible = false;
    }

    /** Libère l'image et les polices. */
    public void dispose() {
        background.dispose();
        titleFont.dispose();
        bodyFont.dispose();
    }
}
