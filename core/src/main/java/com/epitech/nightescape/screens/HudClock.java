package com.epitech.nightescape.screens;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture; 
import com.badlogic.gdx.Gdx;


public class HudClock {
    private BitmapFont font;
    private String time;
    private Texture frame;

public HudClock() {
    font = new BitmapFont(Gdx.files.internal("fonts/hud.fnt"));
    font.setColor(Color.WHITE);
    font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
    time = "19:00";
    frame = new Texture(Gdx.files.internal("ui/hud_frame.png"));
    frame.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
}

public void setTime(String newTime) {
    time = newTime;
}

public void render(SpriteBatch batch) { 
    batch.draw(frame, 40, 980, 200, 68);
    font.draw(batch, time, 80, 1030);
}

public void dispose() {
    font.dispose(); 
    frame.dispose();
}

    
}
