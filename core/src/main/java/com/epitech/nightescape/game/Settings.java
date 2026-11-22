package com.epitech.nightescape.game;

/**
 * Réglages du jeu : volumes, son coupé, plein écran.
 * Classe de logique pure : l'affichage lit ces valeurs, il ne les calcule pas.
 */
public class Settings {
    // Les volumes sont toujours entre 0 (silence) et 1 (maximum)
    private static final float MIN_VOLUME = 0.0f;
    private static final float MAX_VOLUME = 1.0f;
    private static final float DEFAULT_VOLUME = 0.5f;

    /** Volume de la musique. */
    private float musicVolume = DEFAULT_VOLUME;

    /** Volume des effets sonores . */
    private float effectsVolume = DEFAULT_VOLUME;

    /** Vrai si le son est coupé. */
    private boolean muted = false;

    /** Vrai si le jeu est en plein écran. */
    private boolean fullscreen = false;

    /** Règle le volume de la musique.*/
    public void setMusicVolume(float volume) {
       if (Float.isNaN(volume)) {
            return;
       }
       musicVolume = Math.max(MIN_VOLUME, Math.min(MAX_VOLUME, volume));
    }

    /** Règle le volume des effets sonores.*/
    public void setEffectsVolume(float volume) {
        if (Float.isNaN(volume)) {
            return;
        }
        effectsVolume = Math.max(MIN_VOLUME, Math.min(MAX_VOLUME, volume));
    }

    /** Coupe le son s'il est actif, le remet sinon.*/
    public void toggleMute() {
        muted = !muted;
    }

    /**
     * Active le plein écran s'il est désactivé, le désactive sinon.
     */
    public void toggleFullscreen() {
        fullscreen = !fullscreen;
    }
    
    /**
     * Donne le volume de la musique.
     *
     * @return le volume, entre 0 et 1
     */
    public float getMusicVolume() {
        return musicVolume;
    }

    /**
     * Donne le volume des effets sonores.
     *
     * @return le volume, entre 0 et 1
     */
    public float getEffectsVolume() {
        return effectsVolume;
    }
    /**
     * Dit si le son est coupé.
     *
     * @return vrai si le son est coupé
     */
    public boolean isMuted() {
        return muted;
    }
    /**
     * Dit si le plein écran est activé.
     *
     * @return vrai si le plein écran est activé
     */
    public boolean isFullscreen() {
        return fullscreen;
    }
}