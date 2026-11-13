package com.epitech.nightescape.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.items.MasterKey;
import org.junit.jupiter.api.Test;

/** Tests de {@link Door}. */
class DoorTest {

    private final Room target = new Room("tv_room", 5, true);

    // Un joueur qui a la clé principale dans son inventaire
    private Player playerWithMasterKey() {
        Player player = new Player();
        player.getInventory().add(new MasterKey());
        return player;
    }

    @Test
    void doorLockedBySystemAlwaysRefuses() {
        Door closed = new Door("d1", target, true, true, "master_key");
        Door open = new Door("d2", target, false, true, null);
        assertFalse(closed.canPass(playerWithMasterKey()));
        assertFalse(open.canPass(playerWithMasterKey()));
    }

    @Test
    void openDoorLetsEveryonePass() {
        Door door = new Door("d3", target, false, false, null);
        assertTrue(door.canPass(new Player()));
    }

    @Test
    void closedDoorRefusesWithoutTheItem() {
        Door door = new Door("d4", target, true, false, "master_key");
        assertFalse(door.canPass(new Player()));
    }

    @Test
    void closedDoorAcceptsWithTheItem() {
        Door door = new Door("d5", target, true, false, "master_key");
        assertTrue(door.canPass(playerWithMasterKey()));
    }

    @Test
    void closedDoorWithoutRequiredItemRefuses() {
        Door door = new Door("d6", target, true, false, null);
        assertFalse(door.canPass(playerWithMasterKey()));
    }

    @Test
    void closedDoorRefusesANullPlayer() {
        Door door = new Door("d7", target, true, false, "master_key");
        assertFalse(door.canPass(null));
    }

    @Test
    void unlockOpensAClosedDoor() {
        Door door = new Door("d8", target, true, false, "master_key");
        door.unlock();
        assertFalse(door.isLocked());
        assertTrue(door.canPass(new Player()));
    }

    @Test
    void unlockDoesNotOpenADoorLockedBySystem() {
        Door door = new Door("d9", target, true, true, null);
        door.unlock();
        assertTrue(door.isLockedBySystem());
        assertFalse(door.canPass(new Player()));
    }

    @Test
    void canBeUnlockedByRefusesNull() {
        Door door = new Door("d10", target, true, false, "master_key");
        assertFalse(door.canBeUnlockedBy(null));
    }

    @Test
    void gettersGiveTheValuesOfTheConstructor() {
        Door door = new Door("hub_door", target, true, false, "volunteer_badge");
        assertEquals("hub_door", door.getId());
        assertSame(target, door.getLeadsTo());
        assertTrue(door.isLocked());
        assertFalse(door.isLockedBySystem());
        assertEquals("volunteer_badge", door.getRequiredItemId());
    }
}