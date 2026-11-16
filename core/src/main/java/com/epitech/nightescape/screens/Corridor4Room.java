package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres du couloir de l'étage 4 : obstacles et sorties.
 * Il relie le Foyer (à gauche) et l'open space (à droite).
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code Corridor4Room}, on appelle {@link #create()}.</p>
 */
public final class Corridor4Room {

    /** Constructeur privé : pas d'objet {@code Corridor4Room}. */
    private Corridor4Room() {
    }

    /**
     * Construit le couloir de l'étage 4.
     *
     * @return le couloir avec ses obstacles et ses sorties
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/corridor_4.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 560, 1920, 520);       // mur du fond (ascenseurs, escalier, portes, plante)
        walls.add(0, 0, 40, 340);           // mur de gauche, bas
        walls.add(1880, 0, 40, 370);        // mur de droite, bas

        // ouverture de gauche -> Foyer, à l'arrivée devant sa porte de droite
        room.addExit(new RoomExit(new Rectangle(0, 340, 130, 220), RoomId.FOYER, 1690, 440));
        // ouverture de droite -> open space, à l'arrivée devant sa porte de gauche
        room.addExit(new RoomExit(new Rectangle(1750, 370, 170, 190), RoomId.OPEN_SPACE, 170, 500));
        // la double porte MEET UP et l'escalier n'ont pas encore de sortie
        return room;
    }
}