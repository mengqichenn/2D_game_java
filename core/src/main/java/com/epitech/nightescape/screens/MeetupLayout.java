package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;
import com.epitech.nightescape.game.NpcId;
import java.util.function.BooleanSupplier;

/**
 * Les chiffres de la salle Meetup (étage 4) : obstacles et sorties.
 * Thomas et Kylian y sont ; tout le monde s'y rassemble à 23h.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code MeetupLayout}, on appelle {@link #create()}.</p>
 */
public final class MeetupLayout {

    /** Constructeur privé : pas d'objet {@code MeetupLayout}. */
    private MeetupLayout() {
    }

    /**
     * Construit la salle Meetup.
     *
     * @param gathered répond vrai quand les étudiants sont rassemblés (à partir de 23h)
     * @return la salle avec ses obstacles et ses sorties
     */
    public static RoomLayout create(BooleanSupplier gathered) {
        RoomLayout room = new RoomLayout("rooms/meetup_room.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 575, 1920, 505);       // mur du fond (écrans, rideaux, scène)
        // mur de gauche en biais (perspective) : blocs en escalier sous la double porte
        walls.add(0, 540, 110, 40);
        walls.add(0, 500, 80, 40);
        walls.add(0, 460, 50, 40);
        // mur de droite en biais (perspective)
        walls.add(1845, 540, 75, 40);
        walls.add(1870, 500, 50, 40);
        walls.add(1895, 460, 25, 40);
        // chaises : seulement le sol sous les rangées, en escalier sur le bord gauche ;
        // l'allée entre la scène et les chaises (y de 460 à 575) reste libre
        walls.add(650, 410, 1270, 50);
        walls.add(625, 360, 1295, 50);
        walls.add(600, 300, 1320, 60);
        walls.add(570, 170, 1350, 130);
        walls.add(1525, 0, 395, 200); // régie (ordinateur, micros) et tabouret
        walls.add(1115, 530, 70, 35); // pieds de Thomas
        walls.add(1215, 530, 70, 35); // pieds de Kylian
        // chaises redessinées par-dessus le joueur quand il passe derrière (ses pieds au-dessus de 460)
        room.addFrontLayer("rooms/meetup_room_chairs.png", 460);
        // PC de la régie : on s'y met à gauche du tabouret, sous la dernière rangée de chaises
        room.setBugPcZone(new Rectangle(1380, 0, 145, 175));


        room.addNpc(new NpcSpot(NpcId.THOMAS, new Rectangle(1050, 500, 200, 130), "characters/npcs/thomas.png",new Rectangle(1050, 530, 200, 270)));
        room.addNpc(new NpcSpot(NpcId.KYLIAN, new Rectangle(1150, 500, 200, 130), "characters/npcs/kylian.png"));

        // à 23h, les autres étudiants viennent se placer dans l'allée devant la scène
        // (dessinés seulement quand le modèle le dit : GameManager.isNpcIn)
        room.addNpc(new NpcSpot(NpcId.BART, new Rectangle(250, 500, 140, 130), "characters/npcs/bart.png"));
        room.addNpc(new NpcSpot(NpcId.TARA, new Rectangle(430, 500, 140, 130), "characters/npcs/tara.png"));
        room.addNpc(new NpcSpot(NpcId.PASCAL, new Rectangle(610, 500, 140, 130), "characters/npcs/pascal.png"));
        room.addNpc(new NpcSpot(NpcId.ADRIEN, new Rectangle(790, 500, 260, 130), "characters/npcs/adrien_profile.png",
                new Rectangle(830, 500, 190, 400)));
        // pieds des quatre étudiants : ils bloquent seulement une fois arrivés
        walls.addIf(gathered, 285, 530, 70, 35);
        walls.addIf(gathered, 465, 530, 70, 35);
        walls.addIf(gathered, 645, 530, 70, 35);
        walls.addIf(gathered, 885, 530, 70, 35);

        // double porte de gauche -> couloir de l'étage 4, à l'arrivée devant la porte MEET UP
        room.addExit(new RoomExit(new Rectangle(0, 420, 140, 160), RoomId.CORRIDOR_4, 1600, 450));
        return room;
    }
}
