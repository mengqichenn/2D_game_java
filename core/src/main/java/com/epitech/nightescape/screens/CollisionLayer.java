package com.epitech.nightescape.screens;

import com.badlogic.gdx.math.Rectangle;
import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer; 

public class CollisionLayer {
    private final List<Rectangle> obstacles = new ArrayList<>();


    public void add(float x, float y, float width, float height) {
        obstacles.add(new Rectangle(x, y, width, height));

    }

    public boolean blocks(Rectangle zone) {
        for (Rectangle obstacle : obstacles) {
            if (obstacle.overlaps(zone)) {
                return true;
            }
        }
        return false;
    }

    public void drawDebug(ShapeRenderer shapes) {
        for (Rectangle obstacle : obstacles) {
            shapes.rect(obstacle.x, obstacle.y, obstacle.width, obstacle.height);
        }
    }
     
    
}
