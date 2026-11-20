package com.epitech.nightescape.screens;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.Pixmap; 
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch; 
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Align;

/**
 * La boîte de dialogue en bas de l'écran : le nom de la personne qui parle
 * et une réplique.
 *
 * <p>Elle ne décide pas quoi dire : le contrôleur lui donne le texte avec
 * {@link #show(String, String)} et la cache avec {@link #hide()}.</p>
 */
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

/** Charge les polices et les images de la boîte (cachée au départ). */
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

/**
 * Affiche une réplique.
 *
 * @param name    le nom de la personne qui parle
 * @param message la réplique (elle revient à la ligne toute seule)
 */
public void show(String name, String message) {
    speaker = name;
    text = message;
    visible = true; 
}

/** Cache la boîte (touche E, ou fin d'un dialogue). */
public void hide() {
    visible = false; 
}

/**
 * Dessine la boîte si elle est visible.
 *
 * @param batch le pinceau libGDX, déjà ouvert
 */
public void render(SpriteBatch batch) {
    if (!visible) return; 
    batch.draw(pixel, 316, 46, 1288, 138);
    batch.draw(frame, 310, 40, 1300, 150);
    batch.draw(pixel, 336, 174, 288, 65);
    batch.draw(nameTag, 330, 168, 300, 77);
    batch.draw(arrow, 1510, 60, 38, 33);
    nameFont.draw(batch, speaker, 330, 216, 300, Align.center, false);
    font.draw(batch, text, 360, 149, 1200, Align.left, true);

}

/** Libère les polices et les images. */
public void dispose() {
    pixel.dispose();
    font.dispose(); 
    frame.dispose();
    nameTag.dispose();
    arrow.dispose();
    nameFont.dispose();
}
}


