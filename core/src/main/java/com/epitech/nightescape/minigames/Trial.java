package com.epitech.nightescape.minigames;

import java.util.List;

/** Une épreuve de la Final Defense : une question à choix multiples. */
public abstract class Trial {

    /** L'énoncé de l'épreuve. */
    protected String question;

    /** Les réponses proposées, dans l'ordre d'affichage. */
    protected List<String> choices;

    /** L'index de la bonne réponse dans `choices`. */
    protected int answer;

    /**
     * @param question l'énoncé
     * @param choices  les réponses proposées
     * @param answer   l'index de la bonne réponse
     */
    protected Trial(String question, List<String> choices, int answer) {
        this.question = question;
        this.choices = choices;
        this.answer = answer;
    }

    /**
     * Vérifie une réponse.
     *
     * @param choice l'index choisi par le joueur
     * @return vrai si c'est la bonne réponse
     */
    public boolean check(int choice) {
        return choice == answer;
    }

    /** @return l'énoncé de l'épreuve. */
    public String getQuestion() {
        return question;
    }

    /** @return les réponses proposées. */
    public List<String> getChoices() {
        return choices;
    }
}