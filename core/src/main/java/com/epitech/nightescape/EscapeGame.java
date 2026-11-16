package com.epitech.nightescape;

import com.badlogic.gdx.Game;
import com.epitech.nightescape.screens.MenuScreen;

/**
 * Point d'entrée du jeu, commun à toutes les plateformes.
 *
 * <p>libGDX appelle {@link #create()} une seule fois au lancement.
 * Le jeu affiche d'abord le menu ({@link MenuScreen}), qui lancera
 * ensuite l'écran de jeu.</p>
 */
public class EscapeGame extends Game {

    /** Appelée au lancement : affiche le menu principal. */
    @Override
    public void create() {
        setScreen(new MenuScreen(this));
    }
}
