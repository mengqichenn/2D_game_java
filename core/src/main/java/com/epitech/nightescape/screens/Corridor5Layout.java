package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;
import com.epitech.nightescape.items.VolunteerBadge;
import com.epitech.nightescape.items.MasterKey;

/**
 * Les chiffres du couloir de l'étage 5 : obstacles et sorties.
 * Sorties : l'escalier vers l'étage 4, la salle TV, la salle Tolkien (porte à badge),
 * le bureau d'Adrien et la salle LAN (openspace MSC, porte à clé).
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code Corridor5Layout}, on appelle {@link #create()}.</p>
 */
public final class Corridor5Layout {

    /** Constructeur privé : pas d'objet {@code Corridor5Layout}. */
    private Corridor5Layout() {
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
        // murs latéraux en biais (perspective) : blocs en escalier devant les portes
        walls.add(0, 520, 130, 50);         // gauche : porte de la salle Tolkien
        walls.add(0, 480, 97, 40);
        walls.add(0, 440, 71, 40);
        walls.add(0, 400, 45, 40);
        walls.add(1800, 520, 120, 42);      // droite : porte de la salle TV
        walls.add(1826, 480, 94, 40);
        walls.add(1853, 440, 67, 40);
        walls.add(1880, 400, 40, 40);
        walls.add(385, 30, 340, 205);       // table de gauche : seulement le sol sous la table
        walls.add(1194, 30, 340, 205);      // table de droite : seulement le sol sous la table
        // tables redessinées par-dessus le joueur quand il passe derrière
        room.addFrontLayer("rooms/corridor_5_table_left.png", 220);
        room.addFrontLayer("rooms/corridor_5_table_right.png", 220);

        // escalier -> couloir de l'étage 4, à l'arrivée devant son escalier
        room.addExit(new RoomExit(new Rectangle(690, 500, 195, 60), RoomId.CORRIDOR_4, 770, 440));
        // porte de droite -> salle TV, à l'arrivée devant la porte de la salle
        // verrouillée : il faut la MasterKey, récupérée dans le bureau d'Adrien
        room.addExit(new RoomExit(new Rectangle(1750, 400, 170, 160), RoomId.TV_ROOM, 1700, 450, MasterKey.MASTER_KEY_ID));
        // porte de gauche -> salle Tolkien, à l'arrivée devant la porte de la salle (il faut le badge de Bart)
        room.addExit(new RoomExit(new Rectangle(0, 330, 220, 250), RoomId.TOLKIEN, 1650, 430,
                VolunteerBadge.VOLUNTEER_BADGE_ID));
        // la porte du bureau d'Adrien 
        room.addExit(new RoomExit(new Rectangle(1025, 450, 190, 110), RoomId.ADRIEN_OFFICE, 1640, 300));
        
        
        // la double porte OPENSPACE MSC -> salle LAN : il faut aussi la MasterKey ;
        // le joueur arrive devant la porte de la salle (côté gauche de l'image)
        room.addExit(new RoomExit(new Rectangle(1450, 450, 330, 110), RoomId.OPENSPACE_MSC, 330, 200, MasterKey.MASTER_KEY_ID));
        return room;
    }
}
