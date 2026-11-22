package com.epitech.nightescape.factories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.TimeEvent;
import com.epitech.nightescape.items.MasterKey;
import com.epitech.nightescape.items.VolunteerBadge;
import com.epitech.nightescape.world.Building;
import com.epitech.nightescape.world.Door;
import com.epitech.nightescape.world.MeetupRoom;
import com.epitech.nightescape.world.Room;
import com.epitech.nightescape.world.SecurityDoor;
import org.junit.jupiter.api.Test;

class RoomFactoryTest {

    private final Building building = RoomFactory.createBuilding();

    private Door doorTo(String fromId, String targetId) {
        Room room = building.getRoom(fromId);

        if (room == null) {
            return null;
        }

        for (Door door : room.getDoors()) {
            if (door.getLeadsTo().getId().equals(targetId)) {
                return door;
            }
        }

        return null;
    }

    // Les 11 salles du bâtiment existent.
    @Test
    void buildingHasThe11Rooms() {
        String[] ids = {
            "open_space",
            "corridor5",
            "adrien_office",
            "tv_room",
            "tolkien",
            "openspace_msc",
            "corridor4",
            "foyer",
            "hub",
            "meetup",
            "basement"
        };

        for (String id : ids) {
            assertNotNull(building.getRoom(id), "Salle manquante : " + id);
        }
    }

    // Les salles sont réparties sur les bons étages.
    @Test
    void roomsAreOnTheRightFloors() {
        assertEquals(1, building.getRoomsOfFloor(0).size());
        assertEquals(5, building.getRoomsOfFloor(5).size());
        assertEquals(4, building.getRoomsOfFloor(4).size());
        assertEquals(1, building.getRoomsOfFloor(-1).size());

        // L'open space est à l'entrée de l'école.
        assertNotNull(building.getRoom("open_space"));
    }

    // Un seul escalier relie les étages 5 et 4.
    @Test
    void buildingHasOneStair() {
        assertEquals(1, building.getStairs().size());
    }

    @Test
    void stairsGoFromCorridor5ToCorridor4() {
        Player player = new Player();
        player.setCurrentRoom(building.getRoom("corridor5"));

        building.getStairs().get(0).use(player);

        assertSame(building.getRoom("corridor4"), player.getCurrentRoom());
    }

    // Les portes fonctionnent dans les deux sens.
    @Test
    void doorsGoBothWays() {
        assertNotNull(doorTo("corridor5", "adrien_office"));
        assertNotNull(doorTo("adrien_office", "corridor5"));
    }

    // La salle TV demande la MasterKey.
    @Test
    void tvRoomDoorNeedsTheMasterKey() {
        Door door = doorTo("corridor5", "tv_room");

        assertNotNull(door);
        assertTrue(door.isLocked());
        assertEquals("master_key", door.getRequiredItemId());

        Player withKey = new Player();
        withKey.getInventory().add(new MasterKey());

        assertTrue(door.canPass(withKey));
        assertFalse(door.canPass(new Player()));
    }

    // La salle LAN (openspace MSC) demande aussi la MasterKey, dans les deux sens.
    @Test
    void openspaceMscDoorNeedsTheMasterKey() {
        Door door = doorTo("corridor5", "openspace_msc");

        assertNotNull(door);
        assertTrue(door.isLocked());
        assertEquals("master_key", door.getRequiredItemId());
        assertNotNull(doorTo("openspace_msc", "corridor5"));

        Player withKey = new Player();
        withKey.getInventory().add(new MasterKey());

        assertTrue(door.canPass(withKey));
        assertFalse(door.canPass(new Player()));
    }

    // Le Hub demande le VolunteerBadge.
    @Test
    void hubDoorNeedsTheVolunteerBadge() {
        Door door = doorTo("corridor4", "hub");

        assertNotNull(door);
        assertEquals("volunteer_badge", door.getRequiredItemId());

        Player withBadge = new Player();
        withBadge.getInventory().add(new VolunteerBadge());

        assertTrue(door.canPass(withBadge));
        assertFalse(door.canPass(new Player()));
    }

    // Tolkien demande également le VolunteerBadge.
    @Test
    void tolkienDoorNeedsTheVolunteerBadge() {
        Door door = doorTo("corridor5", "tolkien");

        assertNotNull(door);
        assertTrue(door.isLocked());
        assertEquals("volunteer_badge", door.getRequiredItemId());
    }

    // La porte du Foyer est ouverte.
    @Test
    void foyerDoorIsOpen() {
        Door door = doorTo("corridor4", "foyer");

        assertNotNull(door);
        assertTrue(door.canPass(new Player()));
    }

    // Le sous-sol est accessible depuis le couloir 4 par la SecurityDoor.
    @Test
    void basementIsReachedByTheSecurityDoor() {
        Door door = doorTo("corridor4", "basement");

        assertNotNull(door);
        assertTrue(door instanceof SecurityDoor);
    }

    // Meetup est bien une MeetupRoom.
    @Test
    void meetupIsAMeetupRoom() {
        assertTrue(building.getRoom("meetup") instanceof MeetupRoom);
    }

    // À l'heure du rassemblement, Meetup libère le couloir surveillé.
    @Test
    void meetupFreesTheCorridorAtTheGathering() {
        SecurityDoor door = (SecurityDoor) doorTo("corridor4", "basement");
        MeetupRoom meetup = (MeetupRoom) building.getRoom("meetup");

        assertNotNull(door);

        meetup.onTimeChanged(TimeEvent.GATHERING.getMinute() - 1);
        assertTrue(door.isCorridorWatched());

        meetup.onTimeChanged(TimeEvent.GATHERING.getMinute());
        assertFalse(door.isCorridorWatched());
    }

    // Une salle inconnue renvoie null.
    @Test
    void unknownRoomIsNull() {
        assertNull(building.getRoom("nope"));
    }
}