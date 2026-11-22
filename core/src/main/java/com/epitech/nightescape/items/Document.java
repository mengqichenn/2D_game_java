package com.epitech.nightescape.items;

/**
 * Un objet que le joueur peut lire : il porte un texte.
 * Classe mère de tous les documents du jeu (journaux, notes, fichiers).
 */
public abstract class Document extends Item{
    protected String content;

    /**
     * Crée un document que le joueur peut lire.
     *
     * @param id l'identifiant
     * @param name le nom
     * @param description la description
     * @param content le texte du document
     */
    public Document(String id, String name, String description, String content) {
        super(id, name, description);
        this.content = content;
    }

    /**
     * Donne le texte du document.
     *
     * @return le contenu du document
     */
    public String read() {
        return content;
    }
    
}
