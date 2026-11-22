package com.epitech.nightescape.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epitech.nightescape.factories.RoomFactory;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Tests du polymorphisme des salles : chaque salle est une sous-classe de Room. */
class RoomPolymorphismTest {

    private final Building building = RoomFactory.createBuilding();

    @Test
    void everyRoomIsCreatedWithItsOwnClass() {
        assertTrue(building.getRoom("open_space") instanceof OpenSpaceRoom);
        assertTrue(building.getRoom("corridor5") instanceof Corridor5Room);
        assertTrue(building.getRoom("adrien_office") instanceof AdrienOfficeRoom);
        assertTrue(building.getRoom("tv_room") instanceof TvRoom);
        assertTrue(building.getRoom("tolkien") instanceof TolkienRoom);
        assertTrue(building.getRoom("openspace_msc") instanceof OpenspaceMscRoom);
        assertTrue(building.getRoom("corridor4") instanceof Corridor4Room);
        assertTrue(building.getRoom("foyer") instanceof FoyerRoom);
        assertTrue(building.getRoom("hub") instanceof HubRoom);
        assertTrue(building.getRoom("meetup") instanceof MeetupRoom);
        assertTrue(building.getRoom("basement") instanceof BasementRoom);
    }

    @Test
    void aSubclassKeepsTheIdAndTheFloorOfItsRoom() {
        Room hub = new HubRoom();
        assertEquals("hub", hub.getId());
        assertEquals(4, hub.getFloor());

        Room basement = new BasementRoom();
        assertEquals("basement", basement.getId());
        assertEquals(-1, basement.getFloor());
    }

    @Test
    void corridorsHaveNoInteraction() {
        assertTrue(building.getRoom("corridor4") instanceof CorridorRoom);
        assertTrue(building.getRoom("corridor5") instanceof CorridorRoom);
        assertTrue(building.getRoom("corridor4").getInteractions().isEmpty());
        assertTrue(building.getRoom("corridor5").getInteractions().isEmpty());
        assertTrue(building.getRoom("basement").getInteractions().isEmpty());
    }

    @Test
    void roomsWhereThePlayerCanActAreInteractiveRooms() {
        String[] ids = {"tolkien", "adrien_office", "tv_room", "open_space", "foyer", "hub", "meetup", "openspace_msc"};
        for (String id : ids) {
            Room room = building.getRoom(id);
            assertTrue(room instanceof InteractiveRoom, id);
            assertFalse(room.getInteractions().isEmpty(), id);
        }
    }

    @Test
    void eachRoomSaysItsOwnInteractions() {
        assertEquals(List.of(InteractionType.TALK, InteractionType.READ_MAP),
                building.getRoom("tolkien").getInteractions());
        assertTrue(building.getRoom("hub").allows(InteractionType.TAKE_CANDY));
        assertTrue(building.getRoom("hub").allows(InteractionType.USE_TERMINAL));
        assertTrue(building.getRoom("open_space").allows(InteractionType.TAKE_CAKE));
    }

    @Test
    void onlyAdrienOfficeAllowsTheMasterKeyRecovery() {
        assertTrue(building.getRoom("adrien_office").allows(InteractionType.TAKE_MASTER_KEY));

        String[] others = {
            "open_space", "corridor5", "tv_room", "tolkien", "openspace_msc",
            "corridor4", "foyer", "hub", "meetup", "basement"
        };
        for (String id : others) {
            assertFalse(building.getRoom(id).allows(InteractionType.TAKE_MASTER_KEY), id);
        }
    }
}
