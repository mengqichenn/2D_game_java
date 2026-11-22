package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;
import com.epitech.nightescape.game.GameManager;
import com.epitech.nightescape.items.Item;

/**
 * La VUE de l'inventaire : un panneau au centre de l'écran qui liste
 * les objets du joueur (touche I pour l'ouvrir ou le fermer).
 *
 * <p>Elle ne modifie rien : elle lit l'inventaire dans le modèle
 * ({@link GameManager}) et le dessine.</p>
 */
public class InventoryView {

    /** Nombre d'objets par colonne dans le panneau. */
    private static final int ROWS_PER_COLUMN = 6;

    /** Position x de la première colonne. */
    private static final float COLUMN_X = 590;

    /** Largeur d'une colonne (3 colonnes tiennent dans le cadre). */
    private static final float COLUMN_WIDTH = 250;

    /** Le modèle de la partie (on y lit l'inventaire du joueur). */
    private final GameManager session;

    /** Texture de 1 x 1 pixel bleu : le fond du panneau. */
    private final Texture background;

    /** Texture de 1 x 1 pixel doré : le cadre du panneau. */
    private final Texture border;

    /** Police du titre (Poppins Bold). */
    private final BitmapFont titleFont;

    /** Police de la liste (Poppins Medium). */
    private final BitmapFont font;

    /** Vrai quand le panneau est affiché. */
    private boolean visible;

    /**
     * @param session le modèle de la partie
     */
    public InventoryView(GameManager session) {
        this.session = session;
        background = makePixel(new Color(0.08f, 0.18f, 0.45f, 0.95f));
        border = makePixel(new Color(0.90f, 0.75f, 0.30f, 1f));
        titleFont = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
        titleFont.getData().setScale(0.6f);
        titleFont.getRegion().getTexture()
                .setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        font = new BitmapFont(Gdx.files.internal("fonts/body.fnt"));
        font.getData().setScale(0.5f);
        font.getRegion().getTexture()
                .setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    }

    /** Ouvre le panneau s'il est fermé, le ferme s'il est ouvert (touche I). */
    public void toggle() {
        visible = !visible;
    }

    /** @return vrai si le panneau est affiché */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Dessine le panneau s'il est visible : cadre doré, fond bleu,
     * titre, puis un objet par ligne.
     *
     * @param batch le pinceau libGDX, déjà ouvert
     */
    public void render(SpriteBatch batch) {
        if (!visible) {
            return;
        }
        batch.draw(border, 554, 294, 812, 492);
        batch.draw(background, 560, 300, 800, 480);
        titleFont.draw(batch, "Inventaire", 560, 745, 800, Align.center, false);

        java.util.List<Item> items = session.getPlayer().getInventory().getItems();
        if (items.isEmpty()) {
            font.draw(batch, "Ton inventaire est vide.", 620, 660);
            return;
        }
        // Les objets s'écrivent en colonnes de 6 lignes pour rester dans le cadre
        for (int i = 0; i < items.size(); i++) {
            float x = COLUMN_X + (i / ROWS_PER_COLUMN) * COLUMN_WIDTH;
            float y = 660 - (i % ROWS_PER_COLUMN) * 50;
            font.draw(batch, "- " + items.get(i).getName(), x, y);
        }
    }

    /** Libère les images et les polices. */
    public void dispose() {
        background.dispose();
        border.dispose();
        titleFont.dispose();
        font.dispose();
    }

    /**
     * Fabrique une texture de 1 x 1 pixel d'une couleur (étirée pour faire un aplat).
     *
     * @param color la couleur du pixel
     * @return la texture
     */
    private static Texture makePixel(Color color) {
        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(color);
        pm.fill();
        Texture texture = new Texture(pm);
        pm.dispose();
        return texture;
    }
}