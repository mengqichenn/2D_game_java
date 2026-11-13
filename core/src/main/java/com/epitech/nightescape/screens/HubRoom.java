package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres du hub : obstacles, zones (porte, bonbon, Bart), image de premier plan et sorties.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code HubRoom}, on appelle {@link #create()}.</p>
 */
public final class HubRoom {

    /** Constructeur privé : pas d'objet {@code HubRoom}. */
    private HubRoom() {
    }

    /**
     * Construit le hub.
     *
     * @return le hub avec ses obstacles, ses zones et ses sorties
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/hub.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(245, 605, 680, 185);                          // établi des imprimantes 3D
        walls.add(1080, 415, 505, 225);                         // table du haut + chaises
        walls.add(1078, 165, 540, 247);                         // table du bas + chaises
        walls.add(145, 0, 930, RoomLayout.PC_DESK_BACK_Y);      // grand bureau à gauche
        walls.add(0, 650, 1920, 430);                           // mur du fond (casiers, TV, plante)
        walls.add(1745, 0, 175, 650);                           // mur de droite
        walls.add(1585, 560, 160, 100);                         // coin en biais en haut à droite
        walls.add(735, 450, 70, 40);                            // corps de Bart
        walls.add(0, 0, 60, 410);                               // mur de gauche, partie basse
        walls.add(0, 410, 170, 240);                            // mur de gauche, partie haute (porte)

        room.setDoorZone(new Rectangle(40, 300, 140, 300));     // devant la porte de gauche
        room.setItemZone(new Rectangle(930, 480, 220, 140));    // le bonbon sur la table
        room.setBartZone(new Rectangle(700, 420, 140, 130));    // Bart
        room.setForeground("rooms/hub_pc_overlay.png");         // bureau PC dessiné par-dessus le joueur

        // porte de gauche -> open space, devant la porte EPITECH
        room.addExit(new RoomExit(new Rectangle(40, 300, 140, 300), RoomId.OPEN_SPACE, 1530, 520));
        return room;
    }
}
