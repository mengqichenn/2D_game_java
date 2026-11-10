package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {

    /**
     * Classe pour créer un objet de test, héritié de la classe Item
     */
    private static class TestItem extends Item {
        TestItem(String id) {
            super(id, "Test Item", "Ceci est un objet de test.");
        }

        @Override
        public void use(Player player) {
            // cette méthode ne fait rien pour l'instant
        }
    }



    /**
     * Test si un objet peut être ajouté à l'inventaire
     */
    @Test
    void addItemToInventory() {
        Inventory inventory = new Inventory();
        Item item = new TestItem("cake");

        inventory.add(item);

        assertTrue(inventory.has("cake"));

        assertDoesNotThrow(() -> inventory.add(null));
    }




    /**
     * Test si un objet peut être retiré de l'inventaire
     */
    @Test
    void removeItemFromInventory() {
        Inventory inventory = new Inventory();
        Item item = new TestItem("candy");

        inventory.add(item);
        assertTrue(inventory.has("candy"));

        inventory.remove(item);
        assertFalse(inventory.has("candy"));

        assertDoesNotThrow(() -> inventory.remove(null));
    }


    /**
     * Test si la méthode has retourne false pour un objet non-existant
     */
    @Test
    void hasReturnsFalseForNonExistingItem() {
        Inventory inventory = new Inventory();
        Item item = new TestItem("candy");

        inventory.add(item);
        assertFalse(inventory.has("beer"));
    }


    @Test
    void hasReturnsFalseForNullId() {
        Inventory inventory = new Inventory();

        assertFalse(inventory.has(null));

    }

    
}
