package com.epitech.nightescape.world;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.items.DiagnosticFile;
import com.epitech.nightescape.items.Item;
import com.epitech.nightescape.items.MasterKey;
import com.epitech.nightescape.items.PasswordNote;
import com.epitech.nightescape.items.VolunteerBadge;
import org.junit.jupiter.api.Test;

/** Tests de {@link SecurityDoor}. */
class SecurityDoorTest {

    private final Room basement = new Room("basement", -1, true);

    // Un joueur qui a les 4 objets, sauf celui à la position "skipped" (-1 = aucun)
    private Player playerWithItemsExcept(int skipped) {
        Item[] all = {
            new VolunteerBadge(), new MasterKey(), new PasswordNote(), new DiagnosticFile()
        };
        Player player = new Player();
        for (int i = 0; i < all.length; i++) {
            if (i != skipped) {
                player.getInventory().add(all[i]);
            }
        }
        return player;
    }

    // Une porte avec le verrou de Pascal levé et le couloir plus surveillé
    private SecurityDoor readyDoor() {
        SecurityDoor door = new SecurityDoor("basement_door", basement);
        door.liftAdminLock();
        door.setCorridorWatched(false);
        return door;
    }

    @Test
    void startsLockedAndWatched() {
        SecurityDoor door = new SecurityDoor("basement_door", basement);
        assertTrue(door.isAdminLocked());
        assertTrue(door.isCorridorWatched());
        assertFalse(door.canPass(playerWithItemsExcept(-1)));
    }

    @Test
    void passesWhenEverythingIsMet() {
        assertTrue(readyDoor().canPass(playerWithItemsExcept(-1)));
    }

    @Test
    void refusesWhenOneOfTheFourItemsIsMissing() {
        SecurityDoor door = readyDoor();
        for (int missing = 0; missing < 4; missing++) {
            assertFalse(door.canPass(playerWithItemsExcept(missing)),
                    "objet manquant n°" + missing);
        }
    }

    @Test
    void refusesWhilePascalLockIsActive() {
        SecurityDoor door = new SecurityDoor("basement_door", basement);
        door.setCorridorWatched(false);
        assertFalse(door.canPass(playerWithItemsExcept(-1)));
    }

    @Test
    void refusesWhileTheCorridorIsWatched() {
        SecurityDoor door = new SecurityDoor("basement_door", basement);
        door.liftAdminLock();
        assertFalse(door.canPass(playerWithItemsExcept(-1)));
    }

    @Test
    void refusesANullPlayer() {
        assertFalse(readyDoor().canPass(null));
    }

    @Test
    void liftAdminLockRemovesTheLock() {
        SecurityDoor door = new SecurityDoor("basement_door", basement);
        door.liftAdminLock();
        assertFalse(door.isAdminLocked());
    }

    @Test
    void setCorridorWatchedChangesTheState() {
        SecurityDoor door = new SecurityDoor("basement_door", basement);
        door.setCorridorWatched(false);
        assertFalse(door.isCorridorWatched());
        door.setCorridorWatched(true);
        assertTrue(door.isCorridorWatched());
    }
}