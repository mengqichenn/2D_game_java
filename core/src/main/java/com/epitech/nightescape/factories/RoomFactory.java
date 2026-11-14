package com.epitech.nightescape.factories;

import com.epitech.nightescape.world.Room;
import com.epitech.nightescape.world.Stairs;
import com.epitech.nightescape.world.MeetupRoom;
import com.epitech.nightescape.world.SecurityDoor;
import com.epitech.nightescape.world.Door;
import com.epitech.nightescape.world.Building;
import com.epitech.nightescape.items.MasterKey;
import com.epitech.nightescape.items.VolunteerBadge;

/**
 * Fabrique permettant de créer les salles du bâtiment.
 */
public class RoomFactory {
    /* Crée une salle à partir de son identifiant.
     * ses portes et ses escaliers
     */
    public static Building createBuilding() {
        Building building = new Building();

    // =====================================
    // ETAGE 5
    // =====================================  

    Room corridor5 = new Room("corridor5", 5, false);
    Room adrienOffice = new Room("adrien_office", 5, false);
    Room tvRoom = new Room("tv_room", 5, true);
    Room techRoom = new Room("tech_room", 5, true);

    // =====================================
    // ETAGE 4
    // =====================================    

    Room corridor4 = new Room("corridor4", 4, false);
    Room foyer = new Room("foyer", 4, false);
    Room hub = new Room("hub", 4, true);

    // =====================================
    // ETAGE 3
    // =====================================    

    Room corridor3 = new Room("corridor3", 3, false);
    Room adminZone = new Room("admin_zone", 3, false);
    Room tolkien = new Room("tolkien", 3, true);
    Room msc = new Room("msc", 3, true);
    Room adaLovelace = new Room("ada_lovelace", 3, true);

    // =====================================
    // SOUS-SOL
    // =====================================    

    Room basement = new Room("basement", -1, true);

    // =====================================    
    // portes : SOUS-SOL
    // =====================================

    SecurityDoor securityDoor = new SecurityDoor(
        "security_door", 
        basement
        );

    corridor3.addDoor(securityDoor); 

     // On associe la porte de sécurité à la salle Meetup.
        // Le rassemblement de 23h pourra ainsi modifier sa surveillance.
        MeetupRoom meetupRoom = new MeetupRoom(
                "meetup",
                4,
                false,
                240,
                securityDoor
        );
    // =====================================
    // PORTES : ETAGE 5
    // =====================================

    connectRooms(
        corridor5,
        adrienOffice,
        "door_corridors5_adrien",
        "door_adrien_corridor5",
        false,
        false,
        null
    );
    
    connectRooms(
        corridor5,
        tvRoom,
        "door_corridor5_tv",
        "door_tv_corridor5",
        true,
        false,
         MasterKey.MASTER_KEY_ID
    );

    connectRooms(
        corridor5,
        techRoom,
        "door_corridor5_tech",
        "door_tech_corridor5",
        true,
        true,
        null
    );

    // =====================================
    // PORTES : ETAGE 4
    // =====================================        

    connectRooms(
        corridor4,
        foyer,
        "door_corridor4_foyer",
        "door_foyer_corridor4",
        false,
        false,
        null
    );
    connectRooms(
        corridor4,
        hub,
        "door_corridor4_hub",
        "door_hub_corridor4",
        true,
        false,
        VolunteerBadge.VOLUNTEER_BADGE_ID
    );
    connectRooms(
        corridor4,
        meetupRoom,
        "door_corridor4_meetup",
        "door_meetup_corridor4",
        false,
        false,
        null
    );

    // =====================================
    // PORTES : ETAGE 3
    // =====================================    

    connectRooms(
        corridor3,
        adminZone,
        "door_corridor3_admin",
        "door_admin_corridor3",
        false,
        false,
        null
    );

    connectRooms(
        corridor3,
        tolkien,
        "door_corridor3_tolkien",
        "door_tolkien_corridor3",
        true,
        false,
        VolunteerBadge.VOLUNTEER_BADGE_ID
    );

    connectRooms(
        corridor3,
        msc,
        "door_corridor3_msc",
        "door_msc_corridor3",
        true,
        false,
        MasterKey.MASTER_KEY_ID
    );

    connectRooms(
        corridor3,
        adaLovelace,
        "door_corridor3_ada",
        "door_ada_corridor3",
        true,
        true,
        null
    );
  
  

        // =====================================
        // AJOUT DES SALLES AU BATIMENT
        // =====================================

        building.addRoom(corridor5);
        building.addRoom(adrienOffice);
        building.addRoom(tvRoom);
        building.addRoom(techRoom);

        building.addRoom(corridor4);
        building.addRoom(foyer);
        building.addRoom(hub);
        building.addRoom(meetupRoom);

        building.addRoom(corridor3);    
        building.addRoom(adminZone);
        building.addRoom(msc);
        building.addRoom(adaLovelace); 
        building.addRoom(tolkien);

        building.addRoom(basement);

        // =====================================
        // ESCALIERS
        // =====================================    

        building.addStairs(
             new Stairs(5, 4, corridor5, corridor4)
        );
        building.addStairs(
             new Stairs(4, 3, corridor4, corridor3)
        );  

        return building;
    }
  
    /**
     * Crée deux portes pour relier deux salles dans les deux sens.
     */
    private static void connectRooms(
            Room roomA,
            Room roomB,
            String doorIdA,
            String doorIdB,
            boolean locked,
            boolean systemLocked,
            String requiredItemId
    )
    {

        Door doorA = new Door(
                doorIdA,
                roomB,
                locked,
                systemLocked,
                requiredItemId
        );

        Door doorB = new Door(
                doorIdB,
                roomA,
                locked,
                systemLocked,
                requiredItemId
        );

        roomA.addDoor(doorA);
        roomB.addDoor(doorB);
    }
    
}


