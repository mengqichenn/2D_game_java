package com.epitech.nightescape.entities;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import com.epitech.nightescape.items.PasswordNote;
import com.epitech.nightescape.world.SecurityDoor;
public class AdminNpcTest {

    @Test
    public void refuseWithoutNote() {
        AdminNpc pascal = new AdminNpc();
        SecurityDoor door = new SecurityDoor("basement_door", null);

        assertFalse(pascal.restoreAccount(null, AdminNpc.SECRET_WORD));
        assertFalse(pascal.unlockBasement(door));
    }

    @Test
    public void restoreWithNoteAndRightWord() {
        AdminNpc pascal = new AdminNpc();
        SecurityDoor door = new SecurityDoor("basement_door", null);

        assertTrue(pascal.restoreAccount(new PasswordNote(), "MORDOR"));
        assertTrue(pascal.unlockBasement(door));
    }

    @Test
    public void refuseWithWrongWord() {
        AdminNpc pascal = new AdminNpc();
        SecurityDoor door = new SecurityDoor("basement_door", null);

        assertFalse(pascal.restoreAccount(new PasswordNote(), "Gondor"));
        assertFalse(pascal.unlockBasement(door));
    }

    @Test
    public void refuseWithoutWord() {
        AdminNpc pascal = new AdminNpc();

        assertFalse(pascal.restoreAccount(new PasswordNote(), null));
    }

    @Test
    public void wordIsAcceptedWhateverTheCaseOrSpaces() {
        AdminNpc pascal = new AdminNpc();

        assertTrue(pascal.restoreAccount(new PasswordNote(), "  mordor "));
    }
}