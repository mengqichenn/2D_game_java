package com.epitech.nightescape.quests;

/**
 * Un indice d'un niveau donné (vague, précis ou action), avec son texte.
 */
public class Hint {
    private HintLevel level;
    private String text;

    /**
     * Crée un indice d'un niveau donné.
     *
     * @param level le niveau de l'indice
     * @param text le texte de l'indice
     */
    public Hint(HintLevel level, String text) {
        this.level = level;
        this.text = text;
    }

    /**
     * Donne le niveau de l'indice.
     *
     * @return le niveau (vague, précis ou action)
     */
    public HintLevel getLevel() {
        return level;
    }

    /**
     * Donne le texte de l'indice.
     *
     * @return le texte
     */
    public String getText() {
        return text;
    }
    
}
