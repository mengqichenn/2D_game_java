package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * Un objet du jeu, avec un identifiant, un nom et une description.
 * Chaque objet décide ce qui se passe quand le joueur l'utilise (méthode {@code use}).
 */
public abstract class Item {
    protected String id;
    protected String name;
    protected String description;

    /**
     * Crée un objet avec son identifiant, son nom et sa description.
     *
     * @param id l'identifiant
     * @param name le nom
     * @param description la description
     */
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

    /**
     * Donne l'identifiant de l'objet.
     *
     * @return l'identifiant
     */
    public String getId() {
        return this.id;
    }


    /** @return le nom affiché de l'objet (ex. « Bonbon ») */
    public String getName() {
        return this.name;
    }
}
