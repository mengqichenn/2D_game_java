package com.epitech.nightescape.screens;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import java.util.ArrayList;
import java.util.List;

/**
 * Les obstacles d'une salle : murs et meubles où le joueur ne peut pas marcher.
 *
 * <p>Chaque obstacle est un rectangle (x, y, largeur, hauteur) dans le monde
 * 1920 x 1080, origine en bas à gauche. Le joueur demande à chaque pas
 * si sa nouvelle position touche un obstacle ({@link #blocks(Rectangle)}).</p>
 */
public class CollisionLayer {

    /** Tous les rectangles d'obstacles de la salle. */
    private final List<Rectangle> obstacles = new ArrayList<>();

    /**
     * Ajoute un obstacle.
     *
     * @param x      position x du coin en bas à gauche
     * @param y      position y du coin en bas à gauche
     * @param width  largeur
     * @param height hauteur
     */
    public void add(float x, float y, float width, float height) {
        obstacles.add(new Rectangle(x, y, width, height));
    }

    /**
     * Dit si une zone touche au moins un obstacle.
     *
     * @param zone la zone à tester (en général les pieds du joueur)
     * @return vrai si la zone touche un obstacle
     */
    public boolean blocks(Rectangle zone) {
        for (Rectangle obstacle : obstacles) {
            if (obstacle.overlaps(zone)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Dessine le contour de chaque obstacle (outil de réglage, touche F1).
     *
     * @param shapes le pinceau de formes, déjà ouvert en mode lignes
     */
    public void drawDebug(ShapeRenderer shapes) {
        for (Rectangle obstacle : obstacles) {
            shapes.rect(obstacle.x, obstacle.y, obstacle.width, obstacle.height);
        }
    }
}
