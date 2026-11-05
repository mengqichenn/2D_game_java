package com.epitech.nightescape.entities;

/** Tout élément du jeu possédant nom et position. */
public abstract class Entity {

    protected String name;
    protected float x;
    protected float y;

    /** Renvoie le nom l'entité. */
    public String getName() {
        return name;
    }

        /** Position horizontale entities */
    public float getX() {
        return x;
    }

    /** Position verticale entities */
    public float getY() {
        return y;
    }

    /** MAJ de l'entité. */
    public abstract void update(float delta);
}