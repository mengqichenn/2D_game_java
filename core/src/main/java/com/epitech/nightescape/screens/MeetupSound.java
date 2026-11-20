package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

/**
 * Le « hihi » de Michael Jackson : un son joué en boucle tant que le joueur est dans le Meetup.
 * Si le fichier {@code audio/hihi.mp3} n'existe pas, la classe ne fait rien (le jeu ne plante pas).
 */
public class MeetupSound {

    /** Chemin du fichier son, dans le dossier assets. */
    private static final String PATH = "audio/hihi.mp3";

    /** Le son en boucle, ou null si le fichier est absent. */
    private final Music music;

    /** Charge le son s'il existe et le règle en boucle. */
    public MeetupSound() {
        if (Gdx.files.internal(PATH).exists()) {
            music = Gdx.audio.newMusic(Gdx.files.internal(PATH));
            music.setLooping(true);
        } else {
            music = null;
        }
    }

    /**
     * Lance le son en boucle si le joueur est dans le Meetup, l'arrête sinon.
     *
     * @param inMeetup vrai si le joueur est dans le Meetup
     * @param volume   le volume du son, entre 0 et 1
     */
    public void update(boolean inMeetup, float volume) {
        if (music == null) {
            return;
        }
        music.setVolume(volume);
        if (inMeetup && !music.isPlaying()) {
            music.play();
        } else if (!inMeetup && music.isPlaying()) {
            music.stop();
        }
    }

    /** Libère le son. */
    public void dispose() {
        if (music != null) {
            music.dispose();
        }
    }
}
