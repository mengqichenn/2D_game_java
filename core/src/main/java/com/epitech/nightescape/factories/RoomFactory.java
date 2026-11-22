package com.epitech.nightescape.factories;

import com.epitech.nightescape.game.TimeEvent;
import com.epitech.nightescape.world.AdrienOfficeRoom;
import com.epitech.nightescape.world.BasementRoom;
import com.epitech.nightescape.world.Building;
import com.epitech.nightescape.world.Corridor4Room;
import com.epitech.nightescape.world.Corridor5Room;
import com.epitech.nightescape.world.Door;
import com.epitech.nightescape.world.FoyerRoom;
import com.epitech.nightescape.world.HubRoom;
import com.epitech.nightescape.world.MeetupRoom;
import com.epitech.nightescape.world.OpenSpaceRoom;
import com.epitech.nightescape.world.OpenspaceMscRoom;
import com.epitech.nightescape.world.Room;
import com.epitech.nightescape.world.SecurityDoor;
import com.epitech.nightescape.world.Stairs;
import com.epitech.nightescape.world.TolkienRoom;
import com.epitech.nightescape.world.TvRoom;
import com.epitech.nightescape.items.MasterKey;
import com.epitech.nightescape.items.VolunteerBadge;

/**
 * Fabrique permettant de créer les salles du bâtiment.
 * Chaque salle est une sous-classe de {@link Room} : la fabrique crée la bonne
 * classe, puis le reste du jeu manipule simplement des {@code Room}.
 */
public class RoomFactory {

    /**
     * Crée le bâtiment avec ses salles, ses portes et ses escaliers.
     */
    public static Building createBuilding() {
        Building building = new Building();

        // Les salles : chacune a sa propre classe
        Room openSpace = new OpenSpaceRoom();

        Room corridor5 = new Corridor5Room();
        Room adrienOffice = new AdrienOfficeRoom();
        Room tvRoom = new TvRoom();
        Room tolkien = new TolkienRoom();
        Room openspaceMsc = new OpenspaceMscRoom();

        Room corridor4 = new Corridor4Room();
        Room foyer = new FoyerRoom();
        Room hub = new HubRoom();

        Room basement = new BasementRoom();

        // Porte de sécurité du sous-sol : l'accès se fait depuis le couloir 4.
        SecurityDoor securityDoor = new SecurityDoor("security_door", basement);
        corridor4.addDoor(securityDoor);

        // Meetup prévient la porte du sous-sol à l'heure du rassemblement (21h).
        MeetupRoom meetupRoom = new MeetupRoom("meetup", 4, TimeEvent.GATHERING.getMinute(), securityDoor);

        connectFloor5(corridor5, adrienOffice, tvRoom, tolkien, openspaceMsc);
        connectFloor4(corridor4, foyer, hub, meetupRoom);

        addRooms(building, openSpace, corridor5, adrienOffice, tvRoom, tolkien, openspaceMsc,
                corridor4, foyer, hub, meetupRoom, basement);

        // Liaison entre l'étage 5 et l'étage 4 uniquement.
        building.addStairs(new Stairs(5, 4, corridor5, corridor4));

        return building;
    }

    /** Relie le couloir de l'étage 5 à ses salles. */
    private static void connectFloor5(Room corridor5, Room adrienOffice,
                                      Room tvRoom, Room tolkien, Room openspaceMsc) {
        connectRooms(corridor5, adrienOffice,
                "door_corridor5_adrien", "door_adrien_corridor5",
                false, null);

        connectRooms(corridor5, tvRoom,
                "door_corridor5_tv", "door_tv_corridor5",
                true, MasterKey.MASTER_KEY_ID);

        connectRooms(corridor5, tolkien,
                "door_corridor5_tolkien", "door_tolkien_corridor5",
                true, VolunteerBadge.VOLUNTEER_BADGE_ID);

        // La salle LAN (openspace MSC) s'ouvre aussi avec la clé principale.
        connectRooms(corridor5, openspaceMsc,
                "door_corridor5_msc", "door_msc_corridor5",
                true, MasterKey.MASTER_KEY_ID);
    }

    /** Relie le couloir de l'étage 4 à ses salles. */
    private static void connectFloor4(Room corridor4, Room foyer,
                                      Room hub, Room meetupRoom) {
        connectRooms(corridor4, foyer,
                "door_corridor4_foyer", "door_foyer_corridor4",
                false, null);

        connectRooms(corridor4, hub,
                "door_corridor4_hub", "door_hub_corridor4",
                true, VolunteerBadge.VOLUNTEER_BADGE_ID);

        connectRooms(corridor4, meetupRoom,
                "door_corridor4_meetup", "door_meetup_corridor4",
                false, null);
    }

    /** Ajoute toutes les salles au bâtiment. */
    private static void addRooms(Building building, Room... rooms) {
        for (Room room : rooms) {
            building.addRoom(room);
        }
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
            String requiredItemId
    ) {

        Door doorA = new Door(
                doorIdA,
                roomB,
                locked,
                false,   // jamais verrouillée par le système
                requiredItemId
        );

        Door doorB = new Door(
                doorIdB,
                roomA,
                locked,
                false,   // jamais verrouillée par le système
                requiredItemId
        );

        roomA.addDoor(doorA);
        roomB.addDoor(doorB);
    }
}
