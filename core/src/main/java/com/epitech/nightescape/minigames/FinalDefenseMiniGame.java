package com.epitech.nightescape.minigames;

import java.util.List;

/** L'épreuve finale face à Hugo : trois questions, aucune erreur permise. */
public class FinalDefenseMiniGame implements MiniGame {

    /** Les trois épreuves, dans l'ordre. */
    private final List<Trial> trials = List.of(
        new FunctionBugTrial(),
        new ClassRelationshipTrial(),
        new ErrorHandlingTrial()
    );

    /** L'épreuve en cours (0, 1 ou 2). */
    private int current;

    private boolean won;
    private boolean finished;

    /**
     * Démarre l'épreuve.
     */
    @Override
    public void start() {
        current = 0;
        won = false;
        finished = false;
    }

    /**
     * Donne le texte à montrer au joueur pour l'étape en cours.
     *
     * @return le texte à afficher
     */
    @Override
    public String getPrompt() {
        if (finished) {
            return won 
            ? "Le système accepte les corrections. Le verrouillage se désactive, la porte s'ouvre." 
            : "Le système rejette les corrections. Le verrouillage reste actif.";
        }

        Trial trial = trials.get(current);

        String text = trial.getQuestion() + "\n";

        List<String> choices = trial.getChoices();
        for (int i = 0; i < choices.size(); i++) {
            text = text + "\n" + (i + 1) + ". " + choices.get(i);
        }
        return text;
    }

    /**
     * Envoie la réponse du joueur et fait avancer l'épreuve.
     *
     * @param answer la réponse du joueur
     */
    @Override
    public void submit(String answer) {
        if (finished || answer == null) {
            return;
        }

        int choice;
        try {
            choice = Integer.parseInt(answer.trim());
        } catch (NumberFormatException e) {
            return;   // il a tapé autre chose qu'un nombre : on ignore
        }

        Trial trial = trials.get(current);

        if (!trial.check(choice - 1)) {
            finished = true;     // une erreur = GAME_OVER
            return;
        }

        current++;

        if (current == trials.size()) {
            won = true;
            finished = true;
        }
    }

    /**
     * Dit si l'épreuve est terminée.
     *
     * @return vrai quand l'épreuve est terminée
     */
    @Override
    public boolean isFinished() {
        return finished;
    }

    /**
     * Dit si le joueur a réussi l'épreuve.
     *
     * @return vrai si l'épreuve est réussie
     */
    @Override
    public boolean isWon() {
        return won;
    }
}