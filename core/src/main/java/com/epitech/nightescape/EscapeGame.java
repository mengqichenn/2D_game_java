package com.epitech.nightescape;

import com.badlogic.gdx.Game;
import com.epitech.nightescape.game.Settings;
import com.epitech.nightescape.screens.MenuScreen;

/**
 * Point d'entrée du jeu, commun à toutes les plateformes.
 *
 * <p>libGDX appelle {@link #create()} une seule fois au lancement.
 * Le jeu affiche d'abord le menu ({@link MenuScreen}), qui lancera
 * ensuite l'écran de jeu. Les réglages ({@link Settings}) vivent ici pour être
 * partagés entre le menu, l'écran de réglages et la partie.</p>
 */
public class EscapeGame extends Game {

    /** Les réglages du jeu (volume, son coupé, plein écran), partagés par tous les écrans. */
    private final Settings settings = new Settings();

    /**
     * Donne les réglages du jeu.
     *
     * @return les réglages partagés
     */
    public Settings getSettings() {
        return settings;
    }

    /** Appelée au lancement : affiche le menu principal. */
    @Override
    public void create() {
        setScreen(new MenuScreen(this));
    }
}
