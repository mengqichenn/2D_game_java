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

        assertFalse(pascal.restoreAccount(null));
        assertFalse(pascal.unlockBasement(door));
    }

    @Test 
    public void restoreWithNote() {
        AdminNpc pascal = new AdminNpc();
        SecurityDoor door = new SecurityDoor("basement_door", null);

        assertTrue(pascal.restoreAccount(new PasswordNote()));
        assertTrue(pascal.unlockBasement(door));
    }
    
}
