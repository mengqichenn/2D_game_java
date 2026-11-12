package com.epitech.nightescape.entities;

import com.epitech.nightescape.items.Item;

public class FakeItem extends Item {
    
    public FakeItem() {
        super("candy", "Candy", "Candy for Bart");
    }

    @Override 
    public void use(Player player){}

}
