package com.epitech.nightescape.screens;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.Pixmap; 
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch; 
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Align;

public class DialogueBox {
    private Texture pixel;
    private BitmapFont font;
    private String text; 
    private boolean visible;
    private Texture frame; 
    private Texture nameTag;
    private String speaker; 
    private Texture arrow;
    private BitmapFont nameFont; 

public DialogueBox() {
    Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
    pm.setColor(new Color(0.08f, 0.18f, 0.45f, 0.9f));
    pm.fill();
    pixel = new Texture(pm);
    pm.dispose();
    font = new BitmapFont(Gdx.files.internal("fonts/body.fnt"));
    font.getData().setScale(0.5f);
    font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    nameFont = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
    nameFont.getData().setScale(0.5f); 
    nameFont.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    frame = new Texture(Gdx.files.internal("ui/dialogue_frame.png"));
    frame.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    nameTag = new Texture(Gdx.files.internal("ui/name_tag.png"));
    nameTag.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    arrow = new Texture(Gdx.files.internal("ui/arrow.png"));
    arrow.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
}

public void show(String name, String message) {
    speaker = name;
    text = message;
    visible = true; 
}

public void hide() {
    visible = false; 
}

public void render(SpriteBatch batch) {
    if (!visible) return; 
    batch.draw(pixel, 316, 46, 1288, 258);
    batch.draw(frame, 310, 40, 1300, 270);
    batch.draw(pixel, 336, 294, 288, 65);
    batch.draw(nameTag, 330, 288, 300, 77);
    batch.draw(arrow, 1510, 70, 38, 33);
    nameFont.draw(batch, speaker, 330, 336, 300, Align.center, false);
    font.draw(batch, text, 360, 269, 1200, Align.left, true);
    

}

public void dispose() {
    pixel.dispose();
    font.dispose(); 
    frame.dispose();
    nameTag.dispose();
    arrow.dispose();
    nameFont.dispose();
}
}


