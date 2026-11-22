package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.NpcId;
import com.epitech.nightescape.game.RoomId;

/**
 * Les chiffres de la salle LAN, l'openspace MSC (étage 5) : obstacles, cameos et sortie.
 * Les bureaux et les chaises longent les murs ; le centre de la salle est libre.
 * On y croise les quatre membres de l'équipe.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code OpenspaceMscLayout}, on appelle {@link #create()}.</p>
 */
public final class OpenspaceMscLayout {

    /** Constructeur privé : pas d'objet {@code OpenspaceMscLayout}. */
    private OpenspaceMscLayout() {
    }

    /**
     * Construit la salle LAN.
     *
     * @return la salle avec ses obstacles, ses cameos et sa sortie
     */
    public static RoomLayout create() {
        RoomLayout room = new RoomLayout("rooms/openspace_msc_lan.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 480, 1920, 600);     // mur du fond, bureaux et chaises du fond
        walls.add(0, 290, 470, 190);      // bureaux et chaises de gauche, en bas
        walls.add(440, 400, 130, 80);     // chaises de gauche, plus près du fond
        walls.add(1390, 400, 530, 80);    // bureaux et chaises de droite, près du fond
        walls.add(1500, 330, 160, 150);   // chaise de droite, au milieu
        walls.add(1650, 150, 270, 330);   // bureau et grande chaise de droite, en bas

        // les quatre membres de l'équipe, debout au centre de la salle
        addCameo(room, NpcId.CHRISTOPHE, 700, 330, "characters/team/chris.png");
        addCameo(room, NpcId.MENGQI, 1000, 300, "characters/team/mengqi.png");
        addCameo(room, NpcId.MERYEME, 1250, 250, "characters/team/meryeme.png");
        addCameo(room, NpcId.LEA, 850, 150, "characters/team/lea.png");

        // porte de gauche -> couloir de l'étage 5, à l'arrivée devant la double porte OPENSPACE MSC
        room.addExit(new RoomExit(new Rectangle(0, 120, 240, 200), RoomId.CORRIDOR_5, 1610, 470));
        return room;
    }

    /**
     * Place un membre de l'équipe, avec un petit obstacle sous ses pieds.
     *
     * @param room la salle
     * @param id le personnage
     * @param x le coin gauche de sa zone de dialogue
     * @param y le bas de sa zone de dialogue
     * @param sprite l'image du personnage
     */
    private static void addCameo(RoomLayout room, NpcId id, float x, float y, String sprite) {
        room.getCollisions().add(x + 35, y + 30, 70, 40);   // pieds du personnage
        room.addNpc(new NpcSpot(id, new Rectangle(x, y, 140, 130), sprite));
    }
}
