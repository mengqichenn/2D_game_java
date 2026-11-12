package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;

/**
 * Les DONNÉES d'une salle : image de fond, obstacles et zones d'interaction.
 * Aucune logique de jeu ici, seulement des coordonnées (monde 1920 x 1080,
 * origine en bas à gauche).
 *
 * <p>Une salle = une méthode statique d'usine ({@link #hub()}).
 * Pour ajouter une salle, on écrit une nouvelle méthode, rien d'autre ne change.</p>
 */
public class RoomLayout {

    /** Le joueur passe derrière l'overlay du bureau au-dessus de cette hauteur. */
    public static final float PC_DESK_BACK_Y = 230;

    /** Décalage de profondeur de Bart : au-dessus, le joueur passe derrière lui. */
    public static final float BART_DEPTH_OFFSET = 30;

    private final String background;
    private final CollisionLayer collisions = new CollisionLayer();
    private Rectangle doorZone;
    private Rectangle itemZone;
    private Rectangle bartZone;

    private RoomLayout(String background) {
        this.background = background;
    }

    /**
     * Construit le hub (salle de départ).
     *
     * @return la salle du hub avec ses obstacles et ses zones
     */
    public static RoomLayout hub() {
        RoomLayout room = new RoomLayout("rooms/hub.png");
        CollisionLayer walls = room.collisions;
        walls.add(245, 605, 680, 185);                // établi des imprimantes 3D
        walls.add(1080, 415, 505, 225);               // table du haut + chaises
        walls.add(1078, 165, 540, 247);               // table du bas + chaises
        walls.add(145, 0, 930, PC_DESK_BACK_Y);       // grand bureau à gauche
        walls.add(0, 650, 1920, 430);                 // mur du fond (casiers, TV, plante)
        walls.add(1745, 0, 175, 650);                 // mur de droite
        walls.add(1585, 560, 160, 100);               // coin en biais en haut à droite
        walls.add(735, 450, 70, 40);                  // corps de Bart
        walls.add(0, 0, 60, 410);                     // mur de gauche, partie basse
        walls.add(0, 410, 170, 240);                  // mur de gauche, partie haute (porte)
        room.doorZone = new Rectangle(40, 300, 140, 300);   // devant la porte de gauche
        room.itemZone = new Rectangle(930, 480, 220, 140);  // le bonbon sur la table
        room.bartZone = new Rectangle(700, 420, 140, 130);  // Bart
        return room;
    }

    /** @return le chemin de l'image de fond (dossier assets) */
    public String getBackground() {
        return background;
    }

    /** @return les obstacles de la salle */
    public CollisionLayer getCollisions() {
        return collisions;
    }

    /** @return la zone devant la porte */
    public Rectangle getDoorZone() {
        return doorZone;
    }

    /** @return la zone où se trouve le bonbon */
    public Rectangle getItemZone() {
        return itemZone;
    }

    /** @return la zone où se tient Bart */
    public Rectangle getBartZone() {
        return bartZone;
    }
}
