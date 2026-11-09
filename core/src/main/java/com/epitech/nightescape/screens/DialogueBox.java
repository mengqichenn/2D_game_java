package com.epitech.nightescape.screens;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.Pixmap; 
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch; 

public class DialogueBox {
    private Texture pixel;
    private BitmapFont font;
    private String text; 
    private boolean visible;

public DialogueBox() {
    Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
    pm.setColor(new Color(0, 0, 0, 0.8f));
    pm.fill();
    pixel = new Texture(pm);
    pm.dispose();
    font = new BitmapFont();
    font.getData().setScale(2);
}

public void show(String message) {
    text = message;
    visible = true; 
}

public void hide() {
    visible = false; 
}

public void render(SpriteBatch batch) {
    if (!visible) return; 
    batch.draw(pixel, 100, 50, 1720, 200);
    font.draw(batch, text, 140, 220); 

}

public void dispose() {
    pixel.dispose();
    font.dispose(); 
}
}


