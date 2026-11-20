package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres du couloir de l'étage 4 : obstacles et sorties.
 * Il relie le Foyer (à gauche), l'open space (à droite) et l'escalier vers l'étage 5.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code Corridor4Layout}, on appelle {@link #create()}.</p>
 */
public final class Corridor4Layout {

    /** Constructeur privé : pas d'objet {@code Corridor4Layout}. */
    private Corridor4Layout() {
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
        // murs latéraux en biais (perspective) : blocs en escalier devant les ouvertures
        walls.add(0, 520, 100, 40);         // gauche : ouverture vers le Foyer
        walls.add(0, 480, 80, 40);
        walls.add(0, 440, 55, 40);
        walls.add(0, 400, 35, 40);
        walls.add(0, 340, 20, 60);
        walls.add(1825, 520, 95, 40);       // droite : ouverture vers l'open space
        walls.add(1845, 480, 75, 40);
        walls.add(1865, 440, 55, 40);
        walls.add(1885, 400, 35, 40);

        // ouverture de gauche -> Foyer, à l'arrivée devant sa porte de droite
        room.addExit(new RoomExit(new Rectangle(0, 340, 130, 220), RoomId.FOYER, 1690, 440));
        // ouverture de droite -> open space, à l'arrivée devant sa porte de gauche
        room.addExit(new RoomExit(new Rectangle(1750, 370, 170, 190), RoomId.OPEN_SPACE, 170, 500));
        // escalier -> couloir de l'étage 5, à l'arrivée devant son escalier
        room.addExit(new RoomExit(new Rectangle(690, 500, 195, 60), RoomId.CORRIDOR_5, 770, 440));
        // double porte MEET UP -> salle Meetup, à l'arrivée devant sa double porte de gauche
        room.addExit(new RoomExit(new Rectangle(1470, 500, 260, 60), RoomId.MEETUP, 170, 470));
        // ascenseur de gauche -> sous-sol, à l'arrivée devant l'ascenseur du sous-sol
        room.addExit(new RoomExit(new Rectangle(200, 500, 140, 60), RoomId.BASEMENT, 1690, 440));
        return room;
    }
}