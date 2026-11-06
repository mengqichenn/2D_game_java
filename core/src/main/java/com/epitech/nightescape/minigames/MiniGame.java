package com.epitech.nightescape.minigames;

/** MiniGame texte */
public interface MiniGame {

    /** Démarre MiniGame */
    void start();

    /** Renvoie le texte à afficher au player */
    String getPrompt();

    /** Transmet la réponse du player */
    void submit(String answer);

    /** MiniGame fini */
    boolean isFinished();

    /** player gagne */
    boolean isWon();
}