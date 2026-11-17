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

    /**
     * Crée le bâtiment avec ses salles, ses portes et ses escaliers.
     */
    public static Building createBuilding() {
        Building building = new Building();

        // =====================================
        // SALLE DE DEPART
        // =====================================

        Room openSpace = new Room("open_space", 0, false);

        // =====================================
        // ETAGE 5
        // =====================================

        Room corridor5 = new Room("corridor5", 5, false);
        Room adrienOffice = new Room("adrien_office", 5, false);
        Room tvRoom = new Room("tv_room", 5, true);
        Room tolkien = new Room("tolkien", 5, true);

        // =====================================
        // ETAGE 4
        // =====================================

        Room corridor4 = new Room("corridor4", 4, false);
        Room foyer = new Room("foyer", 4, false);
        Room hub = new Room("hub", 4, true);

        // =====================================
        // SOUS-SOL
        // =====================================

        Room basement = new Room("basement", -1, true);

        // =====================================
        // PORTE DE SECURITE : SOUS-SOL
        // =====================================

        SecurityDoor securityDoor = new SecurityDoor(
                "security_door",
                basement
        );

        // L'accès au sous-sol se fait depuis le couloir 4.
        corridor4.addDoor(securityDoor);

        // =====================================
        // SALLE MEETUP
        // =====================================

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
                "door_corridor5_adrien",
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
                tolkien,
                "door_corridor5_tolkien",
                "door_tolkien_corridor5",
                true,
                false,
                VolunteerBadge.VOLUNTEER_BADGE_ID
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
        // AJOUT DES SALLES AU BATIMENT
        // =====================================

        // Salle de départ
        building.addRoom(openSpace);

        // Etage 5
        building.addRoom(corridor5);
        building.addRoom(adrienOffice);
        building.addRoom(tvRoom);
        building.addRoom(tolkien);

        // Etage 4
        building.addRoom(corridor4);
        building.addRoom(foyer);
        building.addRoom(hub);
        building.addRoom(meetupRoom);

        // Sous-sol
        building.addRoom(basement);

        // =====================================
        // ESCALIERS
        // =====================================

        // Liaison entre l'étage 5 et l'étage 4 uniquement.
        building.addStairs(
                new Stairs(5, 4, corridor5, corridor4)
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
    ) {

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