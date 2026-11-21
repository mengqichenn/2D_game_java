package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.NpcId;
import com.epitech.nightescape.game.RoomId;

/**
 * Le sous-sol : la salle technique où Hugo retient Pon.
 * Cette classe ne contient que des données d'affichage (image, obstacles, sortie).
 * La règle d'accès est dans le modèle : {@code GameManager.canEnterBasement()}.
 */
public class BasementLayout {

    /**
     * Construit la salle du sous-sol.
     *
     * @param ponFreed vrai si Pon a été libéré : il est alors dessiné hors de sa cellule
     * @param hugoPresent vrai si Hugo est arrivé : son corps bloque alors le passage
     * @return la description de la salle (fond, obstacles, sortie)
     */
    public static RoomLayout create(boolean ponFreed, boolean hugoPresent) {
        // Pon libéré : la cellule est ouverte et le cadenas cassé
        RoomLayout room = new RoomLayout(ponFreed ? "rooms/basement_open.png" : "rooms/basement.png");

        CollisionLayer walls = room.getCollisions();
        walls.add(0, 530, 1920, 550);      // mur du fond (serveurs, ascenseur)
        walls.add(80, 480, 590, 60);       // devant la cellule de Pon
        walls.add(215, 130, 560, 160);     // bureau de Hugo (devant seulement)
        walls.add(380, 40, 190, 130);      // chaise de Hugo
        walls.add(1250, 160, 280, 200);    // les caisses (devant seulement)

        // ascenseur (à droite) : retour au couloir 4
        room.addExit(new RoomExit(new Rectangle(1560, 450, 260, 80), RoomId.CORRIDOR_4, 270, 450));
        room.addFrontLayer("rooms/basement_desk.png", 290);
        room.addFrontLayer("rooms/basement_boxes.png", 360);
        // Hugo, devant l'ascenseur (il arrive par là)
        if (hugoPresent) {
            walls.add(1565, 410, 90, 40);    // le corps de Hugo (seulement quand il est là)
        }
        room.addNpc(new NpcSpot(NpcId.HUGO, new Rectangle(1510, 370, 180, 140),
        "characters/npcs/hugo_neutre.png",
        new Rectangle(1480, 400, 230, 360)));   // rectangle de dessin
        if (ponFreed) {
            // Pon, libéré : il est sorti de la cellule, devant la vitre
            room.addNpc(new NpcSpot(NpcId.PON, new Rectangle(650, 300, 200, 120),
            "characters/npcs/pon.png",
            new Rectangle(700, 330, 115, 300)));
        } else {
            // Pon, enfermé dans la cellule vitrée (à gauche)
            // zone placée haut (y = 460) : le joueur, qui reste devant la cellule, est toujours dessiné devant Pon
            room.addNpc(new NpcSpot(NpcId.PON, new Rectangle(200, 460, 260, 80),
            "characters/npcs/pon_cell.png",      // sprite teinté en bleu : Pon paraît derrière la vitre
            new Rectangle(270, 522, 115, 300)));
        }
        
        room.setPlayerScale(1.15f);   // joueur un peu plus grand ici

        // zone de l'ordinateur de Hugo dans le sous-sol
        room.setComputerZone(new Rectangle(200, 120, 600, 170));

        return room;
    }
}
