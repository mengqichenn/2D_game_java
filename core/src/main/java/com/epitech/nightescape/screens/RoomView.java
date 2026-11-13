package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.GameSession;

/**
 * La VUE d'une salle : elle dessine le fond, les objets, Bart, le joueur
 * et l'overlay, dans le bon ordre (profondeur). Elle LIT le modèle,
 * elle ne le modifie jamais.
 */
public class RoomView {

    private final GameSession session;
    private final RoomLayout room;
    private final PlayerView player;
    private final MapRenderer background;
    private final Texture bartSprite;
    private final Texture candySprite;
    private final Texture pcOverlay;

    /**
     * @param session le modèle (pour savoir si le bonbon est ramassé)
     * @param room    la salle à dessiner
     * @param player  le joueur à dessiner
     */
    public RoomView(GameSession session, RoomLayout room, PlayerView player) {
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
    }

    /**
     * Dessine les obstacles en lignes (touche F1).
     *
     * @param shapes le pinceau de formes
     */
    public void renderDebug(ShapeRenderer shapes) {
        room.getCollisions().drawDebug(shapes);
    }

    private void drawCandy(SpriteBatch batch) {
        if (room.getItemZone() != null && !session.isCandyPickedUp()) {
            batch.draw(candySprite, 1075, 538, 50, 23);
        }
    }

    /** Le joueur passe derrière Bart s'il est plus haut que lui, devant sinon. */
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

    /** Le dessus du bureau cache les pieds du joueur quand il passe derrière. */
    private void drawDeskOverlay(SpriteBatch batch) {
        if (pcOverlay != null && player.getBounds().y > RoomLayout.PC_DESK_BACK_Y) {
            batch.draw(pcOverlay, 0, 0, 1920, 1080);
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
    }
}
