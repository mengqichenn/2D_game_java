package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;

/**
 * La boîte de dialogue en bas de l'écran : le nom de la personne qui parle
 * et une réplique.
 *
 * <p>Elle ne décide pas quoi dire : le contrôleur lui donne le texte avec
 * {@link #show(String, String)} et la cache avec {@link #hide()}.
 * Fond bleu Epitech semi-transparent, cadre doré, étiquette du nom et flèche « suite ».</p>
 */
public class DialogueBox {

    /** Texture de 1 x 1 pixel bleu, étirée pour faire le fond. */
    private Texture pixel;

    /** Police du texte de la réplique (Poppins Medium). */
    private BitmapFont font;

    /** Police du nom (Poppins Bold). */
    private BitmapFont nameFont;

    /** La réplique affichée. */
    private String text;

    /** Le nom de la personne qui parle. */
    private String speaker;

    /** Vrai quand la boîte est affichée. */
    private boolean visible;

    /** Cadre doré de la boîte. */
    private Texture frame;

    /** Étiquette du nom. */
    private Texture nameTag;

    /** Petite flèche « suite » en bas à droite. */
    private Texture arrow;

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
     * @param name    le nom de la personne qui parle (ex. « Bart »)
     * @param message la réplique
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
     * Le texte revient à la ligne tout seul (largeur 1200 px).
     *
     * @param batch le pinceau libGDX, déjà ouvert
     */
    public void render(SpriteBatch batch) {
        if (!visible) {
            return;
        }
        batch.draw(pixel, 316, 46, 1288, 258);
        batch.draw(frame, 310, 40, 1300, 270);
        batch.draw(pixel, 336, 294, 288, 65);
        batch.draw(nameTag, 330, 288, 300, 77);
        batch.draw(arrow, 1510, 70, 38, 33);
        nameFont.draw(batch, speaker, 330, 336, 300, Align.center, false);
        font.draw(batch, text, 360, 269, 1200, Align.left, true);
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
