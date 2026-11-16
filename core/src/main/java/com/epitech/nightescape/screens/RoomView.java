package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.GameManager;
import java.util.ArrayList;
import java.util.List;

/**
 * La VUE d'une salle : elle dessine le fond, les objets, Bart, le joueur
 * et l'image de premier plan, dans le bon ordre (profondeur).
 * Elle LIT le modèle, elle ne le modifie jamais.
 *
 * <p>Elle ne dessine que ce que la salle contient : pas de Bart ni de bonbon
 * si leur zone vaut null, pas d'image de premier plan si la salle n'en a pas.</p>
 */
public class RoomView {

    /** Le modèle (pour savoir si le bonbon est ramassé). */
    private final GameManager session;

    /** La salle à dessiner. */
    private final RoomLayout room;

    /** Le joueur à dessiner. */
    private final PlayerView player;

    /** L'image de fond. */
    private final MapRenderer background;

    /** Le sprite de Bart. */
    private final Texture bartSprite;

    /** Le sprite du bonbon. */
    private final Texture candySprite;

    /** L'image de premier plan (bureau PC du hub), ou null si la salle n'en a pas. */
    private final Texture pcOverlay;

    /** Les images des meubles à redessiner par-dessus le joueur (même ordre que les FrontLayer de la salle). */
    private final List<Texture> frontTextures = new ArrayList<>();

    /**
     * @param session le modèle (pour savoir si le bonbon est ramassé)
     * @param room    la salle à dessiner
     * @param player  le joueur à dessiner
     */
    public RoomView(GameManager session, RoomLayout room, PlayerView player) {
        this.session = session;
        this.room = room;
        this.player = player;
        background = new MapRenderer(room.getBackground());
        bartSprite = new Texture(Gdx.files.internal("characters/npcs/bart.png"));
        candySprite = new Texture(Gdx.files.internal("items/candy.png"));
        if (room.getForeground() != null) {
            pcOverlay = new Texture(Gdx.files.internal(room.getForeground()));
        } else {
            pcOverlay = null;
        }
        for (FrontLayer layer : room.getFrontLayers()) {
            frontTextures.add(new Texture(Gdx.files.internal(layer.getImage())));
        }
    }

    /**
     * Dessine la salle (à appeler entre batch.begin() et batch.end()).
     *
     * @param batch le pinceau libGDX
     */
    public void render(SpriteBatch batch) {
        background.render(batch);
        drawCandy(batch);
        drawBartAndPlayer(batch);
        drawDeskOverlay(batch);
        drawFrontLayers(batch);
    }

    /**
     * Dessine les obstacles en lignes (touche F1).
     *
     * @param shapes le pinceau de formes
     */
    public void renderDebug(ShapeRenderer shapes) {
        room.getCollisions().drawDebug(shapes);
    }

    /**
     * Dessine le bonbon s'il y en a un dans la salle et qu'il n'est pas ramassé.
     *
     * @param batch le pinceau libGDX
     */
    private void drawCandy(SpriteBatch batch) {
        if (room.getItemZone() != null && !session.isCandyPickedUp()) {
            batch.draw(candySprite, 1075, 538, 50, 23);
        }
    }

    /**
     * Dessine Bart et le joueur : le joueur passe derrière Bart s'il est
     * plus haut que lui, devant sinon. Sans Bart, dessine juste le joueur.
     *
     * @param batch le pinceau libGDX
     */
    private void drawBartAndPlayer(SpriteBatch batch) {
        Rectangle bartZone = room.getBartZone();
        if (bartZone == null) {
            player.render(batch);
            return;
        }
        boolean playerBehind = player.getBounds().y > bartZone.y + RoomLayout.BART_DEPTH_OFFSET;
        if (playerBehind) {
            player.render(batch);
        }
        batch.draw(bartSprite, bartZone.x + 17, bartZone.y + 30, 106, 300);
        if (!playerBehind) {
            player.render(batch);
        }
    }

    /**
     * Dessine l'image de premier plan par-dessus le joueur quand il passe
     * derrière le meuble (le dessus du bureau cache ses pieds).
     *
     * @param batch le pinceau libGDX
     */
    private void drawDeskOverlay(SpriteBatch batch) {
        if (pcOverlay != null && player.getBounds().y > RoomLayout.PC_DESK_BACK_Y) {
            batch.draw(pcOverlay, 0, 0, 1920, 1080);
        }
    }

    /**
     * Redessine chaque meuble par-dessus le joueur quand il est derrière lui
     * (ses pieds sont plus hauts que la hauteur du meuble).
     *
     * @param batch le pinceau libGDX
     */
    private void drawFrontLayers(SpriteBatch batch) {
        List<FrontLayer> layers = room.getFrontLayers();
        for (int i = 0; i < layers.size(); i++) {
            if (player.getBounds().y > layers.get(i).getDepthY()) {
                batch.draw(frontTextures.get(i), 0, 0, 1920, 1080);
            }
        }
    }

    /** Libère les images. */
    public void dispose() {
        background.dispose();
        bartSprite.dispose();
        candySprite.dispose();
        if (pcOverlay != null) {
            pcOverlay.dispose();
        }
        for (Texture texture : frontTextures) {
            texture.dispose();
        }
    }
}
