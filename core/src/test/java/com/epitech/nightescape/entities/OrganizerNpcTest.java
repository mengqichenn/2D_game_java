package com.epitech.nightescape.entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.epitech.nightescape.items.Item;

class OrganizerNpcTest {

    @Test
    void declineWithoutCandies() {
        OrganizerNpc bart = new OrganizerNpc();
        Player player = new Player();

        Item badge = bart.trade(null, player);

        assertNull(badge);
    }

    @Test
    void giveBadgeWithCandies() {
        OrganizerNpc bart = new OrganizerNpc();
        Player player = new Player();

        Item badge = bart.trade(new FakeItem(), player);

        assertNotNull(badge);
    }
    
}
