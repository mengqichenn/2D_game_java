package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres de la salle Meetup (étage 4) : obstacles et sorties.
 * Thomas et Kylian y sont ; tout le monde s'y rassemble à 23h.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code MeetupRoom}, on appelle {@link #create()}.</p>
 */
public final class MeetupRoom {

    /** Constructeur privé : pas d'objet {@code MeetupRoom}. */
    private MeetupRoom() {
    }

    /**
     * Construit la salle Meetup.
     *
     * @return la salle avec ses obstacles et ses sorties
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/meetup_room.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 575, 1920, 505);       // mur du fond (écrans, rideaux, scène)
        // mur de gauche en biais (perspective) : blocs en escalier sous la double porte
        walls.add(0, 540, 110, 40);
        walls.add(0, 500, 80, 40);
        walls.add(0, 460, 50, 40);
        walls.add(1310, 555, 190, 20);      // pied du pupitre EPITECH
        // mur de droite en biais (perspective)
        walls.add(1845, 540, 75, 40);
        walls.add(1870, 500, 50, 40);
        walls.add(1895, 460, 25, 40);
        // chaises : seulement le sol sous les rangées, en escalier sur le bord gauche ;
        // l'allée entre la scène et les chaises (y de 460 à 575) reste libre
        walls.add(650, 410, 1270, 50);
        walls.add(625, 360, 1295, 50);
        walls.add(600, 300, 1320, 60);
        walls.add(570, 170, 1350, 130);
        // chaises redessinées par-dessus le joueur quand il passe derrière (ses pieds au-dessus de 460)
        room.addFrontLayer("rooms/meetup_room_chairs.png", 460);
        walls.add(1525, 0, 395, 200);       // régie (ordinateur, micros) et tabouret

        // double porte de gauche -> couloir de l'étage 4, à l'arrivée devant la porte MEET UP
        room.addExit(new RoomExit(new Rectangle(0, 420, 140, 160), RoomId.CORRIDOR_4, 1600, 450));
        return room;
    }
}
