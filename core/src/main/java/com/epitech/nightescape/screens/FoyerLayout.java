package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.NpcId;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres du Foyer : obstacles, tables, Bart et sorties.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code FoyerLayout}, on appelle {@link #create()}.</p>
 */
public final class FoyerLayout {

    /** Constructeur privé : pas d'objet {@code FoyerLayout}. */
    private FoyerLayout() {
    }

    /**
     * Construit le Foyer.
     *
     * @return le Foyer avec ses obstacles, Bart et ses sorties
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/foyer.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 566, 1920, 514);       // mur du fond (coin salon, micro-ondes, distributeurs)
        walls.add(167, 505, 178, 65);       // armoire à imprimante
        // murs latéraux en biais (perspective) : blocs en escalier qui suivent la ligne du mur
        walls.add(0, 450, 150, 120);        // gauche (fenêtres)
        walls.add(0, 400, 130, 50);
        walls.add(0, 350, 112, 50);
        walls.add(0, 300, 95, 50);
        walls.add(0, 250, 78, 50);
        walls.add(0, 0, 60, 250);
        walls.add(1805, 530, 115, 40);      // droite : ouverture vers le couloir
        walls.add(1828, 490, 92, 40);
        walls.add(1850, 450, 70, 40);
        walls.add(1870, 410, 50, 40);
        walls.add(1882, 300, 38, 110);
        walls.add(1895, 250, 25, 50);
        walls.add(1905, 0, 15, 250);
        walls.add(385, 295, 1207, 175);     // table du haut : seulement le sol sous la table
        walls.add(310, 25, 1310, 155);      // table du bas : seulement le sol sous la table
        walls.add(205, 360, 70, 40);        // corps de Bart
        room.addNpc(new NpcSpot(NpcId.BART, new Rectangle(170, 330, 140, 130),
                "characters/npcs/bart.png"));    // Bart, à gauche, devant l'armoire
        // tables redessinées par-dessus le joueur quand il passe derrière (ses pieds au-dessus de la hauteur)
        room.addFrontLayer("rooms/foyer_table_top.png", 380);
        room.addFrontLayer("rooms/foyer_table_bottom.png", 100);
        // porte de droite -> couloir de l'étage 4, à l'arrivée devant son ouverture de gauche
        room.addExit(new RoomExit(new Rectangle(1740, 440, 180, 130), RoomId.CORRIDOR_4, 150, 470));
        return room;
    }
}
