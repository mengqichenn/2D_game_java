package com.epitech.nightescape.game;

/**
 * Réglages du jeu : volumes, son coupé, plein écran.
 * Classe de logique pure : l'affichage lit ces valeurs, il ne les calcule pas.
 */
public class Settings {

    /** Volume de la musique (0.0 à 1.0). */
    private float musicVolume;

    /** Volume des effets sonores (0.0 à 1.0). */
    private float effectsVolume;

    /** Vrai si le son est coupé. */
    private boolean muted;

    /** Vrai si le jeu est en plein écran. */
    private boolean fullscreen;

    /**
     * Règle le volume de la musique.
     *
     * @param volume le nouveau volume (0.0 à 1.0)
     */
    public void setMusicVolume(float volume) {
        // TODO : limiter volume entre 0 et 1, puis l'enregistrer
    }

    /**
     * Coupe le son s'il est actif, le remet sinon.
     */
    public void toggleMute() {
        // TODO : inverser muted
    }

    /**
     * Active le plein écran s'il est désactivé, le désactive sinon.
     */
    public void toggleFullscreen() {
        // TODO : inverser fullscreen
    }
}