package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

public abstract class Item {
    protected String id;
    protected String name;
    protected String description;

    public Item(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }


    /**
     * joueur utilise un objet
     * @param player le joueur qui utilise l'objet
     */
    public abstract void use(Player player);

    public String getId() {
        return this.id;
    }


    /** @return le nom affiché de l'objet (ex. « Bonbon ») */
    public String getName() {
        return this.name;
    }
}
