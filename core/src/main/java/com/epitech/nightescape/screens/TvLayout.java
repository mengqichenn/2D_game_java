package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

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
        
        // mur du fond (fenêtres, écran TV, tableau, plante)
        walls.add(0, 575, 1920, 505);

        // mur de gauche, en escalier (perspective)
        walls.add(0, 520, 138, 55);       
        walls.add(0, 440, 115, 80);
        walls.add(0, 360, 80, 80);
        walls.add(0, 280, 45, 80);
        walls.add(0, 0, 12, 280);

        // mur de droite, en escalier (perspective)
        walls.add(1800, 560, 120, 20);    
        walls.add(1835, 470, 85, 90);
        walls.add(1860, 380, 60, 90);
        walls.add(1890, 0, 30, 380);

        // table de gauche et chaises
            // côté gauche
        walls.add(325, 350, 105, 115);
        walls.add(300, 200, 130, 150);
        walls.add(380, 100, 50, 100);
            // côté droite
        walls.add(720, 350, 105, 115);
        walls.add(720, 200, 130, 150);
        walls.add(720, 100, 50, 100);
            // pieds des chaises de la table de gauche
        walls.add(430, 60, 105, 40);      
        walls.add(585, 60, 105, 40);
        walls.add(430, 100, 290, 100);
            // milieu de la table de gauche
        walls.add(430, 350, 290, 120);

        // table de droite et chaises
            //côté gauche
        walls.add(1075, 350, 65, 115);
        walls.add(1050, 200, 65, 150);
        walls.add(1140, 100, 50, 100);
            // côté droite
        walls.add(1450, 350, 130, 115);
        walls.add(1485, 200, 120, 150);
        walls.add(1485, 100, 50, 100);
            // pieds des chaises de la table de droite
        walls.add(1190, 60, 105, 40);       
        walls.add(1345, 60, 140, 40);
        walls.add(1190, 100, 295, 100);
            // milieu de la table de droite
        walls.add(1140, 350, 310, 120);

        // tables redessinées par-dessus le joueur quand il passe derrière
        room.addFrontLayer("rooms/tv_room_table_left.png", 460);
        room.addFrontLayer("rooms/tv_room_table_right.png", 460);

        room.setComputerZone(new Rectangle(1190, 20, 280, 80));

        // porte de droite -> couloir de l'étage 5, devant la porte de droite
        room.addExit(new RoomExit(new Rectangle(1800, 360, 120, 220), RoomId.CORRIDOR_5, 1760, 470));
        return room;
    }
}