package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.NpcId;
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
        // murs latéraux en biais (perspective) : blocs en escalier qui suivent la ligne du mur
        walls.add(0, 540, 125, 115);        // gauche : porte vers le couloir de l'étage 4
        walls.add(0, 480, 110, 60);
        walls.add(0, 430, 95, 50);
        walls.add(0, 380, 80, 50);
        walls.add(0, 330, 62, 50);
        walls.add(0, 280, 42, 50);
        walls.add(0, 230, 20, 50);
        walls.add(1760, 600, 160, 55);      // droite : porte vitrée de l'entrée
        walls.add(1780, 555, 140, 45);
        walls.add(1800, 510, 120, 45);
        walls.add(1820, 465, 100, 45);
        walls.add(1838, 420, 82, 45);
        walls.add(1855, 300, 65, 120);
        walls.add(1870, 250, 50, 50);
        walls.add(1890, 150, 30, 100);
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
        // Tara accueille le joueur, à droite de la grande table
        walls.add(1285, 560, 70, 40);       // Tara accueille le joueur, devant la TV 
        room.addNpc(new NpcSpot(NpcId.TARA, new Rectangle(1250, 530, 140, 130), "characters/npcs/tara.png"));
        return room;
    }
}
