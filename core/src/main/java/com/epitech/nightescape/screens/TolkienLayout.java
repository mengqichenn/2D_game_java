package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.NpcId;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres de la salle Tolkien (étage 5) : obstacles, table et sortie.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code TolkienLayout}, on appelle {@link #create()}.</p>
 */
public final class TolkienLayout {

    /** Constructeur privé : pas d'objet {@code TolkienLayout}. */
    private TolkienLayout() {
    }

    /**
     * Construit la salle Tolkien.
     *
     * @return la salle avec ses obstacles et sa sortie
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/tolkien_room.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 530, 1920, 550);     // mur du fond (carte, écran, fenêtre, radiateur)
        walls.add(925, 470, 195, 60);     // pied de l'écran TV
        walls.add(1155, 478, 100, 55);    // tabouret
        walls.add(0, 380, 180, 75);       // pile de chaises, à gauche
        walls.add(0, 480, 98, 45);        // mur de gauche, en escalier (perspective)
        walls.add(0, 440, 68, 40);
        walls.add(0, 400, 40, 40);
        walls.add(1740, 130, 180, 110);   // pile de chaises, à droite
        walls.add(1810, 480, 110, 45);    // mur de droite, en escalier (perspective)
        walls.add(1848, 440, 72, 40);
        walls.add(1884, 400, 36, 40);
        walls.add(1900, 0, 20, 400);
        walls.add(730, 225, 455, 75);     // table : seulement le sol sous la table (pieds)
        // table redessinée par-dessus le joueur quand il passe derrière
        room.addFrontLayer("rooms/tolkien_room_table.png", 295);
        // devant la carte de la Terre du Milieu : E l'agrandit
        room.setMapZone(new Rectangle(250, 440, 560, 90));
        // Pascal, debout devant le radiateur, sous la fenêtre de droite
        walls.add(1385, 430, 70, 40);       // corps de Pascal
        room.addNpc(new NpcSpot(NpcId.PASCAL, new Rectangle(1350, 400, 140, 130),
                "characters/npcs/pascal.png"));

        // porte de droite -> couloir de l'étage 5, à l'arrivée devant la porte de gauche
        room.addExit(new RoomExit(new Rectangle(1760, 420, 160, 110), RoomId.CORRIDOR_5, 170, 470));
        return room;
        
    }
}
