package com.epitech.nightescape.items;

public abstract class Key extends Item {
    protected List<String> doorIds;


    /*vérifier si la clé peut ouvrir une porte
    *@param door la porte à vérifier
    *@return true si la clé peut ouvrir la porte, false sinon
     */
    public abstract boolean opens(Door door);
}