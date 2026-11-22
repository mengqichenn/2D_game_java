package com.epitech.nightescape.items;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 * L'inventaire du joueur.
 * Ajoute, retire et cherche des objets par leur identifiant ;
 * la liste est donnée en lecture seule.
 */
public class Inventory {
    private List<Item> items;

    /**
     * Crée un inventaire vide.
     */
    public Inventory(){
        items = new ArrayList<>();
    }


    /**
     * ajout d'un objet à l'inventaire
     * @param item l'objet à ajouter
     */
    public void add(Item item) {
        if (item != null) {
            items.add(item);
        }
    };


    /**
     * suppression d'un objet de l'inventaire
     * @param item l'objet à supprimer
     */
    public void remove(Item item) {
        if (item != null) {
            items.remove(item);
        }
    };



    /**
     * vérification si un objet est présent dans l'inventaire
     * @param itemId l'ID de l'objet à vérifier
     * @return true si l'objet est présent, false sinon
     */
    public boolean has(String itemId){
        if (itemId != null) {
            for (Item item : items) {
                if (item.getId().equals(itemId)) {
                    return true;
                }
            }
        }
        return false;
    };


    /**
     * @return les objets du joueur, en lecture seule (la vue ne peut pas les modifier)
     */
    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }
    
}
