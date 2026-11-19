package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres de la salle TV (salle Kernighan & Ritchie, étage 5) : obstacles et sortie.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code TvLayout}, on appelle {@link #create()}.</p>
 */
public final class TvLayout {

    /** Constructeur privé : pas d'objet {@code TvLayout}. */
    private TvLayout() {
    }

    /**
     * Construit la salle TV.
     *
     * @return la salle avec ses obstacles et sa sortie
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/tv_room.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 575, 1920, 505);     // mur du fond (fenêtres, écran TV, tableau, plante)
        walls.add(0, 520, 138, 55);       // mur de gauche, en escalier (perspective)
        walls.add(0, 440, 115, 80);
        walls.add(0, 360, 80, 80);
        walls.add(0, 280, 45, 80);
        walls.add(0, 0, 12, 280);
        walls.add(1800, 560, 120, 20);    // mur de droite, en escalier (perspective)
        walls.add(1835, 470, 85, 90);
        walls.add(1860, 380, 60, 90);
        walls.add(1890, 0, 30, 380);
        walls.add(325, 100, 500, 365);     // table de gauche : seulement le sol sous la table
        walls.add(1075, 100, 505, 365);    // table de droite : seulement le sol sous la table
        // tables redessinées par-dessus le joueur quand il passe derrière
        room.addFrontLayer("rooms/tv_room_table_left.png", 460);
        room.addFrontLayer("rooms/tv_room_table_right.png", 460);

        room.setComputerZone(new Rectangle(1190, 20, 280, 80));

        // porte de droite -> couloir de l'étage 5, devant la porte de droite
        room.addExit(new RoomExit(new Rectangle(1800, 360, 120, 220), RoomId.CORRIDOR_5, 1690, 470));
        return room;
    }
}