package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres du Foyer : obstacles, tables, Bart et sorties.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code FoyerRoom}, on appelle {@link #create()}.</p>
 */
public final class FoyerRoom {

    /** Constructeur privé : pas d'objet {@code FoyerRoom}. */
    private FoyerRoom() {
    }

    /**
     * Construit le Foyer.
     *
     * @return le Foyer avec ses obstacles, Bart et ses sorties
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/foyer.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 566, 1920, 514);       // mur du fond (coin salon, micro-ondes, distributeurs)
        walls.add(167, 505, 178, 65);       // armoire à imprimante
        walls.add(0, 450, 150, 120);        // mur de gauche, haut
        walls.add(0, 330, 110, 120);        // mur de gauche, milieu
        walls.add(0, 0, 60, 330);           // mur de gauche, bas
        walls.add(385, 295, 1207, 175);     // table du haut : seulement le sol sous la table
        walls.add(310, 25, 1310, 155);      // table du bas : seulement le sol sous la table
        walls.add(205, 360, 70, 40);        // corps de Bart
        room.setBartZone(new Rectangle(170, 330, 140, 130));    // Bart, à gauche, devant l'armoire
        // tables redessinées par-dessus le joueur quand il passe derrière (ses pieds au-dessus de la hauteur)
        room.addFrontLayer("rooms/foyer_table_top.png", 380);
        room.addFrontLayer("rooms/foyer_table_bottom.png", 100);
        // porte de droite -> couloir de l'étage 4, à l'arrivée devant son ouverture de gauche
        room.addExit(new RoomExit(new Rectangle(1740, 440, 180, 130), RoomId.CORRIDOR_4, 170, 500));
        return room;
    }
}
