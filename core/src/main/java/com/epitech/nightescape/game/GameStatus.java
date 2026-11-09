package com.epitech.nightescape.game;

/**
 * État général de la partie.
 */
public enum GameStatus {

    /** Le joueur est dans le menu principal. */
    MENU,
    /** La partie est en cours. */
    RUNNING,
    /** Le joueur a réussi la Final Defense : bonne fin. */
    VICTORY,
    /** Le temps est écoulé ou la Final Defense a échoué : mauvaise fin. */
    GAME_OVER
}