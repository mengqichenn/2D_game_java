package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.NpcId;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres du hub : obstacles, zones (porte, bonbon), image de premier plan et sorties.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code HubLayout}, on appelle {@link #create()}.</p>
 */
public final class HubLayout {

    /** Constructeur privé : pas d'objet {@code HubLayout}. */
    private HubLayout() {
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
        walls.add(145, 0, 930, RoomLayout.PC_DESK_BACK_Y);              // grand bureau à gauche
        walls.add(0, 650, 1920, 430);                           // mur du fond (casiers, TV, plante)
        // murs latéraux en biais (perspective) : blocs en escalier qui suivent la ligne du mur
        walls.add(0, 410, 170, 240);                            // gauche : porte ouverte vers l'open space
        walls.add(0, 250, 60, 160);
        walls.add(0, 120, 35, 130);
        walls.add(0, 0, 15, 120);
        walls.add(1640, 610, 280, 40);                          // droite, haut : coin en biais
        walls.add(1680, 570, 240, 40);
        walls.add(1720, 530, 200, 40);
        walls.add(1740, 455, 180, 75);                          // droite : radiateur
        walls.add(1765, 410, 155, 50);
        walls.add(1790, 360, 130, 50);
        walls.add(1810, 320, 110, 40);
        walls.add(1830, 280, 90, 40);
        walls.add(1835, 240, 85, 40);                           // droite, bas : mur des fenêtres
        walls.add(1845, 200, 75, 40);
        walls.add(1855, 160, 65, 40);
        walls.add(1865, 120, 55, 40);
        walls.add(1880, 80, 40, 40);
        walls.add(1890, 40, 30, 40);
        walls.add(1900, 0, 20, 40);

        room.setDoorZone(new Rectangle(40, 300, 140, 300));     // devant la porte de gauche
        room.setItemZone(new Rectangle(930, 380, 220, 240));    // le bonbon sur la table (descend jusqu'aux pieds du joueur)
        room.setForeground("rooms/hub_pc_overlay.png");                      // bureau PC dessiné par-dessus le joueur

        // porte de gauche -> open space, devant la porte EPITECH
        room.addExit(new RoomExit(new Rectangle(40, 300, 140, 300), RoomId.OPEN_SPACE, 1530, 520));
        // Tara, au centre du hub (elle y arrive quand on quitte l'open space)
        walls.add(815, 430, 70, 40);        // ses pieds
        room.addNpc(new NpcSpot(NpcId.TARA, new Rectangle(780, 400, 140, 130), "characters/npcs/tara.png"));
        return room;
    }
}
