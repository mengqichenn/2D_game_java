package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.NpcId;
import com.epitech.nightescape.game.RoomId;
import com.epitech.nightescape.items.VolunteerBadge;
import java.util.function.BooleanSupplier;



/**
 * Les chiffres de l'open space (salle de départ) : obstacles et sorties.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code OpenSpaceLayout}, on appelle {@link #create()}.</p>
 */
public final class OpenSpaceLayout {

    /** Constructeur privé : pas d'objet {@code OpenSpaceLayout}. */
    private OpenSpaceLayout() {
    }

    /**
     * Construit l'open space.
     *
     * @return l'open space avec ses obstacles et ses sorties. 
     * @param taraIsHere répond vrai tant que Tara est dans l'open space
     */
    public static RoomLayout create(BooleanSupplier taraIsHere) {
        RoomLayout room = new RoomLayout("rooms/open_space.png");
        CollisionLayer walls = room.getCollisions();
        walls.add(0, 658, 1920, 422);       // mur du fond (portes, tableau, télé)
        // murs latéraux en biais (perspective) : blocs en escalier qui suivent la ligne du mur
        walls.add(0, 600, 155, 58);         // gauche : porte vers le couloir de l'étage 4
        walls.add(0, 540, 135, 60);
        walls.add(0, 480, 120, 60);
        walls.add(0, 420, 100, 60);
        walls.add(0, 360, 80, 60);
        walls.add(0, 300, 65, 60);
        walls.add(0, 240, 48, 60);
        walls.add(0, 180, 32, 60);
        walls.add(0, 120, 15, 60);
        walls.add(1750, 615, 170, 45);      // droite : porte vitrée de l'entrée
        walls.add(1790, 575, 130, 40);
        walls.add(1840, 540, 80, 35);
        walls.add(1855, 300, 65, 240);
        walls.add(1875, 230, 45, 70);
        walls.add(1900, 150, 20, 80);
        walls.add(235, 555, 525, 105);      // table du haut + chaises
        walls.add(545, 118, 840, 212);      // grande table du bas + chaises
        walls.add(1205, 628, 80, 32);       // pot de la plante
        // grande table redessinée par-dessus le joueur quand il passe derrière (ses pieds au-dessus de 240)
        room.addFrontLayer("rooms/open_space_table.png", 240);

        // porte EPITECH -> hub : il faut le badge de bénévole (donné par Bart)
        room.addExit(new RoomExit(new Rectangle(1450, 580, 190, 75), RoomId.HUB, 200, 350,
            VolunteerBadge.VOLUNTEER_BADGE_ID));
        // porte de gauche -> couloir de l'étage 4, à l'arrivée devant son ouverture de droite
        room.addExit(new RoomExit(new Rectangle(130, 440, 60, 200), RoomId.CORRIDOR_4, 1690, 440));
        // Tara accueille le joueur, entre la plante et la porte HUB
        walls.addIf(taraIsHere, 1325, 560, 70, 40);       // pieds de Tara (disparaît quand elle part)
        room.addNpc(new NpcSpot(NpcId.TARA, new Rectangle(1290, 530, 140, 130), "characters/npcs/tara.png"));
        // gâteau posé sur la grande table, à droite de l'ordinateur : on le dessine ici
        room.setCakeDrawBounds(new Rectangle(1262, 285, 76, 60));
        // zone large autour : derrière la table et à sa droite, pour pouvoir le prendre sans viser
        room.setCakeZone(new Rectangle(1195, 160, 250, 240));
        return room;
    }
}
