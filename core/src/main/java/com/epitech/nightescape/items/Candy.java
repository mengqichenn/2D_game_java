package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

public class Candy extends Item{

    public Candy() {
        super(
            "candy",
            "Bonbon",
            "Les bonbons stockés dans le bureau d'Adrien."
        );
    }

    @Override
    public void use(Player player) {
        // Les bonbons s'échangent avec Bart lors de son interaction.
    }
    
}
