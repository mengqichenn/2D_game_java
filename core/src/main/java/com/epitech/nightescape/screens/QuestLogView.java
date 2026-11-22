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

public class QuestLogView {
    private QuestLog questLog;
    private boolean visible = false;

    private final Texture background;
    private final BitmapFont titleFont;
    private final BitmapFont bodyFont;

    public QuestLogView(QuestLog questLog) {
        this.questLog = questLog;
        background = new Texture(Gdx.files.internal("ui/quest_log.png"));
        titleFont = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
        bodyFont = new BitmapFont(Gdx.files.internal("fonts/body.fnt"));
    }

    public void toggle() {
        visible = !visible;
    }

    public boolean isVisible() {
        return visible;
    }

    public void open() {
        visible = true;
    }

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

    public void close(){
        visible = false;
    }

    public void dispose() {
        background.dispose();
        titleFont.dispose();
        bodyFont.dispose();
    }
}
