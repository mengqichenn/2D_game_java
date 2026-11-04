package com.epitech.nightescape;

import com.badlogic.gdx.Game;
import com.epitech.nightescape.screens.GameScreen;



/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class EscapeGame extends Game {

    @Override
    public void create() {
        setScreen(new GameScreen()); 
    }
}
