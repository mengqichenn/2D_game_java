package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;


/**
 * Les chiffres de l'open space (salle de départ) : obstacles et sorties.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code OpenSpaceRoom}, on appelle {@link #create()}.</p>
 */
public final class OpenSpaceRoom {

    /** Constructeur privé : pas d'objet {@code OpenSpaceRoom}. */
    private OpenSpaceRoom() {
    }

    /**
     * Construit l'open space.
     *
     * @return l'open space avec ses obstacles et ses sorties. 
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/open_space.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 655, 1920, 425);       // mur du fond (portes, tableau, télé)
        walls.add(0, 430, 120, 225);        // mur de gauche, haut
        walls.add(0, 0, 50, 430);           // mur de gauche, bas
        walls.add(1745, 500, 175, 155);     // mur de droite, haut
        walls.add(1825, 0, 95, 500);        // mur de droite, bas
        walls.add(235, 520, 535, 140);      // table du haut + chaises
        walls.add(345, 45, 1170, 285);      // grande table du bas + chaises
        walls.add(1225, 620, 85, 40);       // pot de la plante
        // grande table redessinée par-dessus le joueur quand il passe derrière (ses pieds au-dessus de 230)
        room.addFrontLayer("rooms/open_space_table.png", 200);
        
        // porte EPITECH -> hub, devant la porte de gauche
        // libre pour l'instant : le bonbon est dans le hub ; à verrouiller (badge) quand il sera dans le bureau d'Adrien
        room.addExit(new RoomExit(new Rectangle(1450, 580, 190, 75), RoomId.HUB, 200, 350));
        // porte de gauche -> couloir de l'étage 4, à l'arrivée devant son ouverture de droite
        room.addExit(new RoomExit(new Rectangle(100, 440, 40, 200), RoomId.CORRIDOR_4, 1690, 440));
        return room;
    }
}
