package com.epitech.nightescape.items;

public abstract class Item {
    protected String id;
    protected String name;
    protected String description;


    /*joueur utilise un objet 
    *@param player le joueur qui utilise l'objet
    */
    public abstract void use(Player player);

    
}
