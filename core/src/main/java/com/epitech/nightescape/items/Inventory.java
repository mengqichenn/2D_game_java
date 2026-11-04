package com.epitech.nightescape.items;

import java.util.List;


public class Inventory {
    private List<Item> items;


    /**
     * ajout d'un objet à l'inventaire
     * @param item l'objet à ajouter
     */
    public void add(Item item) {
        // A implementer
    };


    /**
     * suppression d'un objet de l'inventaire
     * @param item l'objet à supprimer
     */
    public void remove(Item item) {
        // A implementer
    };



    /**
     * vérification si un objet est présent dans l'inventaire
     * @param itemId l'ID de l'objet à vérifier
     * @return true si l'objet est présent, false sinon
     */
    public boolean has(String itemId){
        return false;
        // A implementer
    };
    
}
