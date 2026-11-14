package com.epitech.nightescape.factories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.items.MasterKey;
import com.epitech.nightescape.items.VolunteerBadge;
import com.epitech.nightescape.world.Building;
import com.epitech.nightescape.world.Door;
import com.epitech.nightescape.world.MeetupRoom;
import com.epitech.nightescape.world.Room;
import com.epitech.nightescape.world.SecurityDoor;
import org.junit.jupiter.api.Test;

// Tests de RoomFactory : le bâtiment est bien construit
class RoomFactoryTest {

    private final Building building = RoomFactory.createBuilding();

    // Cherche, dans une salle, la porte qui mène vers la salle demandée
    private Door doorTo(String fromId, String targetId) {
        for (Door door : building.getRoom(fromId).getDoors()) {
            if (door.getLeadsTo().getId().equals(targetId)) {
                return door;
            }
        }
        return null;
    }

    // Les 14 salles du plan existent
    @Test
    void buildingHasThe14Rooms() {
        String[] ids = {
            "corridor5", "adrien_office", "tv_room", "tech_room",
            "corridor4", "foyer", "hub", "meetup",
            "corridor3", "admin_zone", "tolkien", "msc", "ada_lovelace",
            "basement"
        };
        for (String id : ids) {
            assertNotNull(building.getRoom(id), "salle manquante : " + id);
        }
    }

    // Chaque étage a le bon nombre de salles
    @Test
    void roomsAreOnTheRightFloors() {
        assertEquals(4, building.getRoomsOfFloor(5).size());
        assertEquals(4, building.getRoomsOfFloor(4).size());
        assertEquals(5, building.getRoomsOfFloor(3).size());
        assertEquals(1, building.getRoomsOfFloor(-1).size());
    }

    // Il y a deux escaliers : 5 vers 4, et 4 vers 3
    @Test
    void buildingHasTwoStairs() {
        assertEquals(2, building.getStairs().size());
    }

    // Prendre le premier escalier fait passer du couloir 5 au couloir 4
    @Test
    void firstStairsGoFromCorridor5ToCorridor4() {
        Player player = new Player();
        player.setCurrentRoom(building.getRoom("corridor5"));
        building.getStairs().get(0).use(player);
        assertSame(building.getRoom("corridor4"), player.getCurrentRoom());
    }

    // Les portes marchent dans les deux sens
    @Test
    void doorsGoBothWays() {
        assertNotNull(doorTo("corridor5", "adrien_office"));
        assertNotNull(doorTo("adrien_office", "corridor5"));
    }

    // La salle TV demande la clé principale
    @Test
    void tvRoomDoorNeedsTheMasterKey() {
        Door door = doorTo("corridor5", "tv_room");
        assertTrue(door.isLocked());
        assertEquals("master_key", door.getRequiredItemId());

        Player withKey = new Player();
        withKey.getInventory().add(new MasterKey());
        assertTrue(door.canPass(withKey));
        assertFalse(door.canPass(new Player()));
    }

    // Le hub demande le badge de bénévole
    @Test
    void hubDoorNeedsTheVolunteerBadge() {
        Door door = doorTo("corridor4", "hub");
        assertEquals("volunteer_badge", door.getRequiredItemId());

        Player withBadge = new Player();
        withBadge.getInventory().add(new VolunteerBadge());
        assertTrue(door.canPass(withBadge));
        assertFalse(door.canPass(new Player()));
    }

    // Le local technique et la salle Ada Lovelace sont verrouillés par le système
    @Test
    void decorRoomsAreLockedBySystem() {
        assertTrue(doorTo("corridor5", "tech_room").isLockedBySystem());
        assertTrue(doorTo("corridor3", "ada_lovelace").isLockedBySystem());
    }

    // La porte du foyer est ouverte
    @Test
    void foyerDoorIsOpen() {
        assertTrue(doorTo("corridor4", "foyer").canPass(new Player()));
    }

    // Le sous-sol s'ouvre avec la porte de sécurité, depuis le couloir du 3
    @Test
    void basementIsReachedByTheSecurityDoor() {
        Door door = doorTo("corridor3", "basement");
        assertTrue(door instanceof SecurityDoor);
    }

    // La salle Meetup est une vraie MeetupRoom
    @Test
    void meetupIsAMeetupRoom() {
        assertTrue(building.getRoom("meetup") instanceof MeetupRoom);
    }

    // À 23h, la salle Meetup prévient la porte de sécurité : le couloir se vide
    @Test
    void meetupFreesTheCorridorAt23h() {
        SecurityDoor door = (SecurityDoor) doorTo("corridor3", "basement");
        Room meetup = building.getRoom("meetup");

        meetup.onTimeChanged(239);
        assertTrue(door.isCorridorWatched());

        meetup.onTimeChanged(240);
        assertFalse(door.isCorridorWatched());
    }

    // Une salle qui n'existe pas donne null
    @Test
    void unknownRoomIsNull() {
        assertNull(building.getRoom("nope"));
    }
}