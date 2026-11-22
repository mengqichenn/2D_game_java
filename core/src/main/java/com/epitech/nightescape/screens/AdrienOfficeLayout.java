package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.RoomId;
import com.epitech.nightescape.game.NpcId;

import java.util.function.BooleanSupplier;  // collision conditionnelle

/**
 * Les chiffres du bureau d'Adrien (étage 5) : obstacles, clé principale et sortie.
 *
 * <p>Classe utilitaire : on ne crée pas d'objet {@code AdrienOfficeLayout}, on appelle {@link #create(BooleanSupplier)}.</p>
 */
public final class AdrienOfficeLayout {

    /** Constructeur privé : pas d'objet {@code AdrienOfficeLayout}. */
    private AdrienOfficeLayout() {
    }

    /**
     * Construit le bureau d'Adrien : fond, obstacles, sorties et clés.
     *
     * @param adrienIsHere répond vrai tant qu'Adrien est dans son bureau
     * @return le bureau d'Adrien
     */
    public static RoomLayout create(BooleanSupplier adrienIsHere) {
        RoomLayout room = new RoomLayout("rooms/adrien_office.png");
        room.setPlayerScale(1.3f); // la joueuse est 1.3 fois plus grande que dans les autres salles

        CollisionLayer walls = room.getCollisions();
        walls.add(0, 370, 1920, 710);       // mur du fond
        walls.add(746, 230, 730, 140);     // bureau d'Adrien, pieds compris
        walls.add(650, 225, 155, 145);      // chaise
        walls.add(0, 0, 20, 370);        // mur gauche
        walls.addIf(adrienIsHere, 1000, 100, 140, 80);     // pieds d'Adrien
        walls.add(100, 345, 100, 68);     // base du ventilateur;
        walls.add(545, 370, 350, 60);     // base de l'étagère
        // collisions devant la porte de sortie
        walls.add(1900, 190, 160, 40);  
        walls.add(1850, 230, 150, 40);
        walls.add(1760, 270, 140, 40);
        walls.add(1750, 310, 130, 40);
        walls.add(1720, 330, 30, 40);


        room.addNpc(new NpcSpot(NpcId.ADRIEN, new Rectangle(950, 60, 260, 130), // zone d'interaction au sol
        "characters/npcs/adrien_profile.png", new Rectangle(937, 60, 286, 550)   // rectangle réservé au dessin
        ));
        room.setMasterKeyDrawBounds(new Rectangle(840, 370, 170, 60));
        room.setMasterKeyZone(new Rectangle(840, 170, 170, 60));    // zone de la clé sur le bureau d'Adrien
        
        room.addExit(new RoomExit(new Rectangle(1740, 220, 180, 150), RoomId.CORRIDOR_5, 1110, 430));   // sortie vers le couloir de l'étage 5

        return room;
    }
    
}
