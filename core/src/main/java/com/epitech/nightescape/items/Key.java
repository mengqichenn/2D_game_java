package com.epitech.nightescape.items;

import com.epitech.nightescape.world.Door;
import com.epitech.nightescape.entities.Player;

import java.util.List;
import java.util.ArrayList;


/**
 * Une clé : elle sait quelles portes elle ouvre.
 * Classe mère de la clé maître et du badge de bénévole.
 */
public abstract class Key extends Item {
    protected List<String> doorIds;

    /**
     * Crée une clé avec son identifiant, son nom et sa description.
     *
     * @param id l'identifiant
     * @param name le nom
     * @param description la description
     */
    public Key(String id, String name, String description) {
        super(id, name, description);
        doorIds = new ArrayList<>();
    }


    /**
     * vérifier si la clé peut ouvrir une porte
     * @param door la porte à vérifier
     * @return true si la clé peut ouvrir la porte, false sinon
     */
    public abstract boolean opens(Door door);

    /**
     * Le joueur utilise cet objet.
     *
     * @param player le joueur
     */
    @Override 
    public void use(Player player) {
    // Par défaut, l'objet n'a pas d'action directe.
    }
}