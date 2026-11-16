package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres du couloir de l'étage 5 : obstacles et sorties.
 * Pour l'instant, une seule sortie : l'escalier vers l'étage 4.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code Corridor5Room}, on appelle {@link #create()}.</p>
 */
public final class Corridor5Room {

    /** Constructeur privé : pas d'objet {@code Corridor5Room}. */
    private Corridor5Room() {
    }

    /**
     * Construit le couloir de l'étage 5.
     *
     * @return le couloir avec ses obstacles et ses sorties
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/corridor_5.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 560, 1920, 520);       // mur du fond (ascenseurs, escalier, portes, plante)
        walls.add(0, 0, 40, 380);           // mur de gauche, bas
        walls.add(1880, 0, 40, 400);        // mur de droite, bas
        walls.add(385, 30, 340, 345);       // table de gauche + tabourets
        walls.add(1194, 30, 340, 345);      // table de droite + tabourets

        // escalier -> couloir de l'étage 4, à l'arrivée devant son escalier
        room.addExit(new RoomExit(new Rectangle(690, 500, 195, 60), RoomId.CORRIDOR_4, 770, 440));
        room.addExit(new RoomExit(new Rectangle(1025, 450, 190, 110), RoomId.ADRIEN_OFFICE, 1640, 300));
        
        // les portes (Tolkien, salle TV) et la double porte MSC n'ont pas encore de sortie
        return room;
    }
}
