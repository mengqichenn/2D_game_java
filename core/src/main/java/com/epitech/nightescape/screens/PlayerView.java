package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

/**
 * L'héroïne à l'écran : sa position, son déplacement au clavier et son animation.
 *
 * <p>La collision ne prend que les pieds : un carré de {@code SIZE} x {@code SIZE}
 * pixels en (x, y). Le sprite, bien plus grand, est dessiné autour.
 * Les axes x et y sont testés séparément : le joueur glisse le long des murs.</p>
 *
 * <p>Touches : libGDX lit la place de la touche, pas la lettre. W/A/S/D
 * correspondent donc à Z/Q/S/D sur un clavier AZERTY.</p>
 */
public class PlayerView {

    /** Vitesse de marche, en pixels par seconde. */
    private static final float SPEED = 300;

    /** Côté du carré de collision (les pieds), en pixels. */
    private static final float SIZE = 32;

    /** Position x des pieds. */
    private float x = 200;

    /** Position y des pieds. */
    private float y = 350;

    /** Les obstacles de la salle actuelle. */
    private CollisionLayer collisions;

    /** Planche de marche (4 colonnes x 3 lignes). */
    private Texture sheet;

    /** La planche découpée en images : [ligne][colonne]. */
    private TextureRegion[][] frames;

    /** Temps passé à marcher, pour choisir l'image de l'animation. */
    private float stateTime = 0;

    /** Ligne de la planche : 0 = face, 1 = profil, 2 = dos. */
    private int row = 0;

    /** Vrai si le joueur marche pendant cette image. */
    private boolean moving = false;

    /** Vrai si le joueur regarde à gauche (le profil droit est alors retourné). */
    private boolean facingLeft = false;

    /**
     * Charge la planche de marche.
     *
     * @param collisions les obstacles de la salle de départ
     */
    public PlayerView(CollisionLayer collisions) {
        this.collisions = collisions;
        sheet = new Texture(Gdx.files.internal("characters/player_walk.png"));
        sheet.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        frames = TextureRegion.split(sheet, 384, 341);
    }

    /**
     * Déplace le joueur selon les touches tenues, sans traverser les obstacles
     * ni sortir de l'écran.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    public void update(float delta) {
        float oldX = x;
        float oldY = y;
        moving = false;

        // Haut / bas, puis annulation si un obstacle bloque
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            row = 2;
            moving = true;
            y += SPEED * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            row = 0;
            moving = true;
            y -= SPEED * delta;
        }
        if (collisions.blocks(new Rectangle(x, y, SIZE, SIZE))) {
            y = oldY;
        }

        // Gauche / droite, puis annulation si un obstacle bloque
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            row = 1;
            moving = true;
            facingLeft = true;
            x -= SPEED * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            row = 1;
            moving = true;
            facingLeft = false;
            x += SPEED * delta;
        }
        if (collisions.blocks(new Rectangle(x, y, SIZE, SIZE))) {
            x = oldX;
        }

        // Rester dans l'écran (1920 x 1080)
        x = MathUtils.clamp(x, 0, 1920 - SIZE);
        y = MathUtils.clamp(y, 0, 1080 - SIZE);

        if (moving) {
            stateTime += delta;
        } else {
            stateTime = 0;
        }
    }

    /**
     * Dessine l'héroïne : une image de marche toutes les 0,15 s,
     * l'image du milieu à l'arrêt.
     *
     * @param batch le pinceau libGDX, déjà ouvert
     */
    public void render(SpriteBatch batch) {
        int col = moving ? (int) (stateTime / 0.15f) % 4 : 1;
        if (row == 1 && facingLeft) {
            batch.draw(frames[row][col], x + 189, y - 28, -346, 307);
        } else {
            batch.draw(frames[row][col], x - 157, y - 28, 346, 307);
        }
    }


    /**
     * Dessine l'héroïne avec une échelle personnalisée.
     *
     * @param batch le pinceau libGDX, déjà ouvert
     * @param scale l'échelle de dessin (1 = taille normale)
     */
    public void render(SpriteBatch batch, float scale) {
        int col = moving ? (int) (stateTime / 0.15f) % 4 : 1;
        
        float width = 346 * scale;
        float height = 307 * scale;
        float centerX = x + SIZE / 2f;
        float drawY = y - 28 * scale;

        if (row == 1 && facingLeft) {
            batch.draw(frames[row][col], centerX + width / 2f, drawY, -width, height);
        } else {
            batch.draw(frames[row][col], centerX - width / 2f, drawY, width, height);
        }
    }

    /**
     * Place le joueur dans une nouvelle salle.
     *
     * @param newCollisions les obstacles de la nouvelle salle
     * @param newX          position x d'arrivée
     * @param newY          position y d'arrivée
     */
    public void placeIn(CollisionLayer newCollisions, float newX, float newY) {
        collisions = newCollisions;
        x = newX;
        y = newY;
    }

    /**
     * @return le carré des pieds du joueur (pour les collisions et les zones)
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, SIZE, SIZE);
    }

    /** Libère la planche de marche. */
    public void dispose() {
        sheet.dispose();
    }
}
