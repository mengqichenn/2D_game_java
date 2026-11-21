package com.epitech.nightescape.minigames;

/** Mini-jeu du bug de Thomas et Kylian, au Meetup. */
public class CodeBugMiniGame implements MiniGame {

    /** Le programme buggé, affiché au joueur. */
    private static final String CODE =
        "1  int total = 0;\n" +
        "2  for (int i = 1; i <= bonbons.length; i++) {\n" +
        "3      total = total + bonbons[i];\n" +
        "4  }\n" +
        "5  return total;";

    /** 0 = trouver la ligne, 1 = la corriger. */
    private int step;

    private boolean won;
    private boolean finished;

    /**
     * Démarre l'épreuve.
     */
    @Override
    public void start() {
        step = 0;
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
        if (step == 0) {
        return CODE + "\n\nÀ quelle ligne se trouve le bug ?";
        }
        return CODE + "\n\nLa ligne 2 compare avec <=. Par quel opérateur le remplacer ?";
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

        String clean = answer.trim();

        if (step == 0) {
            if (clean.equals("2")) {
                step = 1;
            }
            return;
        }

        if (clean.equals("<")) {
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
