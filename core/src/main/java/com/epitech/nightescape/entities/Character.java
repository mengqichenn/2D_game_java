package com.epitech.nightescape.entities;

/** Tout personnage du jeu : un nom, une position, une vitesse. */
public abstract class Character {

    protected String name;
    protected float x;
    protected float y;
    protected float speed;

    /** Renvoie le nom du personnage. */
    public String getName() {
        return name;
    }

    /** Position horizontale. */
    public float getX() {
        return x;
    }

    /** Position verticale. */
    public float getY() {
        return y;
    }

    /** Vitesse de déplacement. */
    public float getSpeed() {
        return speed;
    }

    /** Mise à jour du personnage. */
    public abstract void update(float delta);
}